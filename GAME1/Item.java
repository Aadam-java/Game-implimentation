import greenfoot.*;

public abstract class Item extends Actor
{
    protected int baseSpeed = 2;

    public void fall()
    {
        GameWorld gw = (GameWorld)getWorld();
        int mod = gw.getFallSpeedModifier();
        setLocation(getX(), getY() + baseSpeed + mod/5);
    }
}