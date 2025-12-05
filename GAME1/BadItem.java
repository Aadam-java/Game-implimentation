import greenfoot.*;

public class BadItem extends Actor
{
    private int fallSpeed;

    public BadItem(int wave)
    {
        fallSpeed = 3 + wave; // always faster than GoodItem
    }

    public void act()
    {
        setLocation(getX(), getY() + fallSpeed);

        // Remove when the bottom of the image touches the bottom of the world
        if (getY() >= getWorld().getHeight() - getImage().getHeight() / 2)
        {
            getWorld().removeObject(this);
            return;
        }
    }
}