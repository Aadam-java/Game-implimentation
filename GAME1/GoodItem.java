import greenfoot.*;

public class GoodItem extends Actor
{
    private int fallSpeed;

    public GoodItem(int wave)
    {
        fallSpeed = 2 + wave; // increases each wave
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
