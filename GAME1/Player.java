import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    public void act()
    {
        movePlayer();
        checkCatch();
        checkHit();
    }

    private void movePlayer()
    {
        if (Greenfoot.isKeyDown("left"))
            setLocation(getX() - 4, getY());

        if (Greenfoot.isKeyDown("right"))
            setLocation(getX() + 4, getY());
    }

    private void checkCatch()
    {
        GoodItem good = (GoodItem) getOneIntersectingObject(GoodItem.class);
        if (good != null)
        {
            getWorld().removeObject(good);
            // add score later
        }
    }

    private void checkHit()
    {
        BadItem bad = (BadItem) getOneIntersectingObject(BadItem.class);
        if (bad != null)
        {
            getWorld().removeObject(bad);
            // lose health later
        }
    }
}
