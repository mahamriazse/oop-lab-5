import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        double[][] hosp = new double[5][7];
        Scanner sc = new Scanner(System.in);

        //  Save into array
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print("Enter temp for Patient " + (i + 1)+"Day "+(j+1));
                double temp = sc.nextDouble();


                if (temp < 95) {
                    hosp[i][j] = 95;
                } else {
                    hosp[i][j] = temp;
                }
            }
        }

        double highestAvg = -1.0;
        int highestAvgPatient = 0;
        int exceedCount = 0;


        for (int i= 0; i < 5; i++) {
            double patientSum = 0; // Reset for each patient

            for (int j = 0; j < 7; j++) {
                patientSum += hosp[i][j];

                if (hosp[i][j] > 100) {
                    exceedCount++;
                }
            }

            double patientAvg = patientSum / 7.0;

            // Track the highest average
            if (patientAvg > highestAvg) {
                highestAvg = patientAvg;
                highestAvgPatient = i + 1;
            }
        }

        System.out.println("\nSUMMARY");
        System.out.println("Times temp exceeded 100: " + exceedCount);
        System.out.println("Patient " + highestAvgPatient + " had the highest average: " + highestAvg);
    }
}