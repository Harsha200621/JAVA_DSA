package DAY1;

public class notes {
    public static void main(String[] args) {
        int change = 985;
        int[] notes = { 100, 50, 20, 10, 5, 2, 1 };
        for (int note : notes) {
            if (change >= note) {
                int count = change / note;
                change = change % note;
                if (count > 0) {
                    System.out.println(note + "x" + count);
                }
            }
        }
    }
}
