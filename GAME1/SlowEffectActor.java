import greenfoot.*;

public class SlowEffectActor extends Actor
{
    private float factor;
    private int timer;

    public SlowEffectActor(float factor, int duration)
    {
        this.factor = factor;
        this.timer = duration;
        setImage(new GreenfootImage(1,1)); // invisible helper
    }

    public void act()
    {
        timer--;
        // reduce the world's fall modifier effect by temporarily decreasing it
        GameWorld gw = (GameWorld)getWorld();
        // We can't directly change gw's internal difficulty safely; instead reduce speed of items by adjusting their baseSpeed each frame
        for (Object o : getWorld().getObjects(Item.class))
        {
            Item it = (Item)o;
            it.baseSpeed = Math.max(1, (int)(it.baseSpeed * factor));
        }

        if (timer <= 0)
        {
            // restore default base speeds roughly by resetting baseSpeed values
            for (Object o : getWorld().getObjects(Item.class))
            {
                Item it = (Item)o;
                if (it instanceof GoodItem) it.baseSpeed = 2;
                if (it instanceof BadItem) it.baseSpeed = 3;
            }
            getWorld().removeObject(this);
        }
    }
}
