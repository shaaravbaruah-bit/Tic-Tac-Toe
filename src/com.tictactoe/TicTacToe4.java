public class TicTacToe4 {

    public static void main(String[] args) {
        int slot = 7; // example input

        System.out.println("Row: " + getRowFromSlot(slot));
        System.out.println("Column: " + getColFromSlot(slot));
    }

    // Row nikalne ke liye
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    // Column nikalne ke liye
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }
}