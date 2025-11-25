import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GoodItem here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GoodItem extends Actor
{
    public void act()
    {
        setLocation(getX(), getY() + 3);

        if (getY() > 399)
            getWorld().removeObject(this);
    }
}
