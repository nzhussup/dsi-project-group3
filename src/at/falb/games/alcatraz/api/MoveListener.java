package src.at.falb.games.alcatraz.api;

public interface MoveListener {
    public void moveDone(Player player, Prisoner prisoner, int rowOrCol, int row, int col);
    public void gameWon(Player player);
}

