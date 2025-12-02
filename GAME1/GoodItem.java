import greenfoot.*;

public class GoodItem extends Item
{
    private int points = 1;
    private boolean doubleActive = false;

    public GoodItem()
    {
        baseSpeed = 2;
    }

    public void act()
    {
        fall();
        if (getY() > getWorld().getHeight() - 1)
            getWorld().removeObject(this);
    }

    public int getPoints() { return points; }

    public boolean isDoubleActive() { 
        // check if a DoubleEffectActor exists in world
        return getWorld().getObjects(DoubleEffectActor.class).size() > 0;
    }
}
