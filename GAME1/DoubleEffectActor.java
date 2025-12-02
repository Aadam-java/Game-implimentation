import greenfoot.*;

public class DoubleEffectActor extends Actor
{
    private int timer;

    public DoubleEffectActor(int duration)
    {
        timer = duration;
        setImage(new GreenfootImage(1,1)); // invisible helper
    }

    public void act()
    {
        timer--;
        if (timer <= 0) getWorld().removeObject(this);
    }
}