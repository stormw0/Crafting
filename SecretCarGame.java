// Score System and Level System added to the game

public class SecretCarGame {
    private int score;
    private int level;

    public SecretCarGame() {
        score = 0;
        level = 1;
    }

    public void increaseScore(int points) {
        score += points;
        if (score >= 100) { // Example threshold for level up
            levelUp();
        }
    }

    private void levelUp() {
        level++;
        score = 0; // Reset score upon leveling up
        System.out.println("Level up! Now at level " + level);
    }

    // Other game methods...
}