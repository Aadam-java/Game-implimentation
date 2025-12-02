import greenfoot.*;

public class BadItem extends Item
{
    public BadItem()
    {
        baseSpeed = 3;
    }

    public void act()
    {
        fall();
        if (getY() > getWorld().getHeight() - 1)
            getWorld().removeObject(this);
    }
}
