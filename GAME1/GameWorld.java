import greenfoot.*;

public class GameWorld extends World
{
    private int score = 0;
    private int health = 3;
    
    private GreenfootSound winSound = new GreenfootSound("win.mp3");
    private GreenfootSound waveSound = new GreenfootSound("wave.mp3");
    private GreenfootSound startSound = new GreenfootSound("start.mp3");
    
    private int wave = 1;           // current wave (1–4)
    private int completedWaves = 0; // full waves survived

    private int itemsToSpawn = 0;
    private int itemsSpawned = 0;
    private int spawnTimer = 0;

    private boolean showingWaveText = false;
    private int waveTextTimer = 0;

    private boolean started = false;   // false = splash screen
    private boolean gameOver = false;

    private boolean doublePoints = false;
    private int doubleTimer = 0;

    public GameWorld()
    {    
        super(800, 600, 1);
        setBackgroundImage();

        showSplash();
        updateUI();
    }

    private void setBackgroundImage()
    {
        GreenfootImage bg = new GreenfootImage("background.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
    }

    private void showSplash()
    {
        showText("Catch & Dodge", getWidth() / 2, getHeight() / 2 - 40);
        showText("Press SPACE to start", getWidth() / 2, getHeight() / 2);
        showText("", getWidth() / 2, getHeight() / 2 + 40);
    }

    private void clearCenterText()
    {
        showText("", getWidth() / 2, getHeight() / 2 - 40);
        showText("", getWidth() / 2, getHeight() / 2);
        showText("", getWidth() / 2, getHeight() / 2 + 40);
    }

    public void act()
    {
        String key = Greenfoot.getKey();   // read key once each frame

        // handle restart after game is over
        if (gameOver)
        {
            if ("r".equals(key))
            {
                Greenfoot.setWorld(new GameWorld());
            }
            return;
        }

        // handle double points timer
        if (doublePoints)
        {
            doubleTimer--;
            if (doubleTimer <= 0)
            {
                doublePoints = false;
                showText("", getWidth() / 2, 80);
            }
        }

        // SPLASH SCREEN STATE
        if (!started)
        {
            if ("space".equals(key))
            {
                started = true;
                clearCenterText();
                startSound.play();
                // add player only once when game actually starts
                addObject(new Player(), getWidth() / 2, getHeight() - 70);

                startWave(1);
            }
            return;
        }

        // showing "Wave X" text before the wave actually starts
        if (showingWaveText)
        {
            waveTextTimer--;
            if (waveTextTimer <= 0)
            {
                showingWaveText = false;
                clearCenterText();
            }
            return;
        }

        // ACTUAL GAMEPLAY DURING WAVE
        spawnTimer++;
        spawnItemsForCurrentWave();
        updateUI();
        checkWaveFinished();
    }

    private void startWave(int waveNumber)
    {
        waveSound.play();
        wave = waveNumber;
        itemsSpawned = 0;
        spawnTimer = 0;

        if (wave == 1) itemsToSpawn = 20;
        if (wave == 2) itemsToSpawn = 30;
        if (wave == 3) itemsToSpawn = 40;
        if (wave == 4) itemsToSpawn = 50;

        showingWaveText = true;
        waveTextTimer = 90; // about 1.5 seconds
        showText("Wave " + wave, getWidth() / 2, getHeight() / 2);
    }

    private void spawnItemsForCurrentWave()
    {
        if (itemsSpawned >= itemsToSpawn) return;

        int spawnDelay;
        switch (wave)
        {
            case 1:  spawnDelay = 50; break;
            case 2:  spawnDelay = 35; break;
            case 3:  spawnDelay = 25; break;
            case 4:  spawnDelay = 18; break;
            default: spawnDelay = 50; break;
        }

        if (spawnTimer >= spawnDelay)
        {
            spawnTimer = 0;
            int x = Greenfoot.getRandomNumber(getWidth());

            int chanceBad = 20 + (wave - 1) * 15; // 20, 35, 50, 65

            if (Greenfoot.getRandomNumber(100) < chanceBad)
            {
                addObject(new BadItem(wave), x, 0);
            }
            else
            {
                addObject(new GoodItem(wave), x, 0);
            }

            itemsSpawned++;
        }

        // small chance to spawn a power-up (star)
        if (Greenfoot.getRandomNumber(1000) < 8)
        {
            addObject(new PowerUp(wave), Greenfoot.getRandomNumber(getWidth()), 0);
        }
    }

    private void checkWaveFinished()
    {
        if (itemsSpawned >= itemsToSpawn &&
            getObjects(GoodItem.class).isEmpty() &&
            getObjects(BadItem.class).isEmpty() &&
            getObjects(PowerUp.class).isEmpty())
        {
            completedWaves = wave;

            if (wave >= 4)
            {
                winGame();
            }
            else
            {
                startWave(wave + 1);
            }
        }
    }

    private void updateUI()
    {
        showText("Score: " + score, 70, 30);
        showText("Health: " + health, getWidth() - 70, 30);
    }

    public void addScore(int amount)
    {
        score += amount;
    }

    public void loseHealth(int amount)
    {
        if (gameOver) return;

        health -= amount;
        if (health <= 0)
        {
            health = 0;
            updateUI();
            loseGame();
        }
    }

    private void loseGame()
    {
        gameOver = true;
        clearCenterText();

        showText("Game Over", getWidth() / 2, getHeight() / 2 - 20);
        showText("You survived " + completedWaves + " wave(s)",
                 getWidth() / 2, getHeight() / 2 + 5);
        showText("Press R to restart", getWidth() / 2, getHeight() / 2 + 30);
    }

    private void winGame()
    {
        gameOver = true;
        clearCenterText();
        winSound.play();
        showText("YOU WIN!", getWidth() / 2, getHeight() / 2 - 20);
        showText("You survived all 4 waves",
                 getWidth() / 2, getHeight() / 2 + 5);
        showText("Press R to play again", getWidth() / 2, getHeight() / 2 + 30);
    }

    // ===== DOUBLE POINTS SUPPORT =====
    public boolean isDoublePoints()
    {
        return doublePoints;
    }

    public void activateDoublePoints()
    {
        doublePoints = true;
        doubleTimer = 300; // lasts ~5 seconds
        showText("DOUBLE POINTS!", getWidth() / 2, 80);
    }
}
