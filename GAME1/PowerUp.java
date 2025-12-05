import greenfoot.*;

public class PowerUp extends Actor
{
    private int fallSpeed;

    public PowerUp(int wave)
    {
        fallSpeed = 3 + wave;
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