import greenfoot.*;

public class PowerUp extends Actor
{
    private enum Type { SLOW, DOUBLE }
    private Type type;

    public PowerUp()
    {
        // random type
        if (Greenfoot.getRandomNumber(2) == 0) type = Type.SLOW;
        else type = Type.DOUBLE;
        // slightly slower fall so player can catch
    }

    public void act()
    {
        setLocation(getX(), getY() + 2);
        if (getY() > getWorld().getHeight() - 1) getWorld().removeObject(this);
    }

    public void applyToPlayer(Player p)
    {
        if (type == Type.SLOW)
            p.applySlow(0.5f, 400); // slow by factor for duration (frames)
        else
            p.applyDoublePoints(400); // duration in frames
    }
}