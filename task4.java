import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class task4 {
    public static void main(String[]args){

        Scanner sc=new Scanner(System.in);

        List<String>name=new ArrayList<>();
        List<Double>gpa=new ArrayList<>();

        for(int i=0;i<5 ;i++){
            System.out.println("enter name for student "+(i+1));
            name.add(sc.next());
            System.out.println("enter gpa for this student");
            gpa.add(sc.nextDouble());
        }

        for(int i=0;i< gpa.size();i++){
            if(gpa.get(i)<2.0){
                gpa.remove(i);
                name.remove(i);
            }
        }

        double maxgpa=0;
        String topper = "";
        for (int i =0; i<gpa.size(); i++) {
            if (gpa.get(i) > maxgpa) {
                maxgpa = gpa.get(i);
                topper = name.get(i);
            }
        }
        double deancount = 0;
        for (double gp : gpa) {
            if (gp > 3.5) {
                deancount++;
            }
        }

        System.out.println("Top Student: " + topper);
        System.out.println("Deans List count: " + deancount);
    }
}
