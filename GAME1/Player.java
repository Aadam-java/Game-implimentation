import greenfoot.*;

public class Player extends Actor
{
    private int speed = 6;

    public void act()
    {
        movePlayer();
        checkCatch();
        checkHit();
        checkPowerUp();
    }

    private void movePlayer()
    {
        int x = getX();
        int y = getY();

        if (Greenfoot.isKeyDown("left"))
        {
            x -= speed;
        }
        if (Greenfoot.isKeyDown("right"))
        {
            x += speed;
        }

        // keep inside the world
        World world = getWorld();
        if (world != null)
        {
            int minX = 40;
            int maxX = world.getWidth() - 40;
            if (x < minX) x = minX;
            if (x > maxX) x = maxX;
        }

        setLocation(x, y);
    }

    private void checkCatch()
    {
    GoodItem good = (GoodItem) getOneIntersectingObject(GoodItem.class);
    if (good != null)
    {
        GameWorld gw = (GameWorld) getWorld();

        // DOUBLE POINTS logic
        if (gw.isDoublePoints())
            gw.addScore(20);   // double score
        else
            gw.addScore(10);   // normal score

        gw.removeObject(good);
    }
    }

    private void checkHit()
    {
        BadItem bad = (BadItem) getOneIntersectingObject(BadItem.class);
        if (bad != null)
        {
            Greenfoot.playSound("bomb.mp3");
            GameWorld gw = (GameWorld) getWorld();
            gw.loseHealth(1);
            gw.removeObject(bad);
        }
    }
    
    private void checkPowerUp()
    {
    PowerUp p = (PowerUp) getOneIntersectingObject(PowerUp.class);
    if (p != null)
    {
        Greenfoot.playSound("powerup.wav");
        GameWorld gw = (GameWorld) getWorld();
        gw.activateDoublePoints();
        getWorld().removeObject(p);
    }
    }
}
