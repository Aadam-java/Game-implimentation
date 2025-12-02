import greenfoot.*;
import java.util.*;

public class GameWorld extends World
{
    private int spawnTimer = 0;
    private int score = 0;
    private int health = 3;
    private int difficultyTimer = 0;
    private int fallSpeedModifier = 0; // increases difficulty
    private boolean paused = false;

    public GameWorld()
    {    
        super(600, 400, 1);
        addObject(new Player(), 300, 350);
        showText("Score: 0", 60, 20);
        showText("Health: 3", 540, 20);
    }

    public void act()
    {
        if (paused) return;

        spawnTimer++;
        difficultyTimer++;

        // spawn good and bad items
        if (spawnTimer % Math.max(20, 40 - fallSpeedModifier) == 0)
            addObject(new GoodItem(), Greenfoot.getRandomNumber(getWidth()), 0);

        if (spawnTimer % Math.max(30, 60 - fallSpeedModifier) == 0)
            addObject(new BadItem(), Greenfoot.getRandomNumber(getWidth()), 0);

        // occasional power-up
        if (spawnTimer % 600 == 0)
        {
            addObject(new PowerUp(), Greenfoot.getRandomNumber(getWidth()), 0);
        }

        // slowly increase difficulty over time
        if (difficultyTimer % 300 == 0)
        {
            fallSpeedModifier = Math.min(25, fallSpeedModifier + 1);
        }

        updateUI();

        if (health <= 0)
        {
            showText("GAME OVER - Press R to restart", getWidth() / 2, getHeight() / 2);
            Greenfoot.stop();
        }
    }

    public int getFallSpeedModifier()
    {
        return fallSpeedModifier;
    }

    public void addScore(int amount)
    {
        score += amount;
    }

    public void loseHealth(int amount)
    {
        health -= amount;
    }

    private void updateUI()
    {
        showText("Score: " + score, 60, 20);
        showText("Health: " + health, getWidth() - 60, 20);
        // if any power-up actor shows text itself (see PowerUp effect), otherwise you can display active effects here
    }

    public void togglePause()
    {
        paused = !paused;
        if (!paused)
            showText("", getWidth()/2, getHeight()/2 - 40);
        else
            showText("PAUSED", getWidth()/2, getHeight()/2 - 40);
    }

    public void restart()
    {
        Greenfoot.setWorld(new GameWorld());
    }
}
