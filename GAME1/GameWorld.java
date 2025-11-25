import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorld extends World
{
    private int spawnTimer = 0;

    public GameWorld()
    {    
        super(600, 400, 1);
        addObject(new Player(), 300, 350);
    }

    public void act()
    {
        spawnTimer++;

        if (spawnTimer % 40 == 0)
            addObject(new GoodItem(), Greenfoot.getRandomNumber(600), 0);

        if (spawnTimer % 60 == 0)
            addObject(new BadItem(), Greenfoot.getRandomNumber(600), 0);
    }
}
