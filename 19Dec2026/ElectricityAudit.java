public class ElectricityAudit {
    public static void main(String[] args) {
        int[] units = {180, 220, 195, 310, 275, 200};
        int total = 0, peak = units[0], peakMonth = 1;

        for (int i = 0; i < units.length; i++) {
            total += units[i];
            if (units[i] > peak) {
                peak = units[i];
                peakMonth = i + 1;
            }
        }
        double avg = (double) total / units.length;

        int above = 0;
        for (int i = 0; i < units.length; i++) {
            if (units[i] > avg) above++;
        }

        System.out.printf("6-Month Average : %.2f units%n", avg);
        System.out.printf("Peak Month : Month %d (%d units)%n", peakMonth, peak);
        System.out.printf("Above-Average Mos : %d%n", above);
    }
}