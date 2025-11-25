import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class BadItem here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class BadItem extends Actor
{
    public void act()
    {
        setLocation(getX(), getY() + 4);

        if (getY() > 399)
            getWorld().removeObject(this);
    }
}
