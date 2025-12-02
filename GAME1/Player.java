import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import greenfoot.*;

public class Player extends Actor
{
    private int speed = 5;
    private int widthPadding = 30;

    public void act()
    {
        if (Greenfoot.isKeyDown("left")) setLocation(Math.max(widthPadding, getX() - speed), getY());
        if (Greenfoot.isKeyDown("right")) setLocation(Math.min(getWorld().getWidth() - widthPadding, getX() + speed), getY());

        if (Greenfoot.isKeyDown("p")) 
        {
            ((GameWorld)getWorld()).togglePause();
            Greenfoot.delay(10); // simple de-bounce
        }

        if (Greenfoot.isKeyDown("r"))
        {
            ((GameWorld)getWorld()).restart();
            Greenfoot.delay(10);
        }

        checkCatchGood();
        checkHitBad();
        checkPickPowerUp();
    }

    private void checkCatchGood()
    {
        GoodItem good = (GoodItem) getOneIntersectingObject(GoodItem.class);
        if (good != null)
        {
            GameWorld gw = (GameWorld)getWorld();
            int points = good.getPoints();
            if (good.isDoubleActive()) points *= 2;
            gw.addScore(points);
            gw.removeObject(good);
        }
    }

    private void checkHitBad()
    {
        BadItem bad = (BadItem) getOneIntersectingObject(BadItem.class);
        if (bad != null)
        {
            GameWorld gw = (GameWorld)getWorld();
            gw.loseHealth(1);
            gw.removeObject(bad);
        }
    }

    private void checkPickPowerUp()
    {
        PowerUp p = (PowerUp) getOneIntersectingObject(PowerUp.class);
        if (p != null)
        {
            p.applyToPlayer(this);
            getWorld().removeObject(p);
        }
    }

    // helpers for power-ups
    public void applySlow(float factor, int duration)
    {
        // set fall speed modifier on world temporarily via an actor that handles timing
        getWorld().addObject(new SlowEffectActor(factor, duration), getX(), getY());
    }

    public void applyDoublePoints(int duration)
    {
        getWorld().addObject(new DoubleEffectActor(duration), getX(), getY());
    }
}
