
public class task1 {
    public static void main(String[]args){

        int[] marks=new int[]{89,23,67,75,45,69,90,45,88,59,99,100};
int sum=0;
// gracemarks stds
        for(int i=0;i<marks.length;i++){
            if(marks[i]<40){
                marks[i]=40;// making all marks 40 when less than 40

            }
            sum+=marks[i];
        }

        double avg=0;

        avg=(int)sum/ marks.length;//avg generated

        int []stdcount=new int[3];
        int belowavgcount=0;

        //scholarship provision+counter
       for(int i=0;i<marks.length;i++){
           if (marks[i]<avg){
               belowavgcount++;
           }
           if(marks[i]>=85){
               System.out.println("marks : "+marks[i]+"full scholarship");
               stdcount[0]++;

           }
           else if(marks[i]>=70 && marks[i]<85){
               System.out.println("marks : "+marks[i]+"half scholarship");
               stdcount[1]++;
           }
           else{
               System.out.println("marks : "+marks[i]+"no scholarship");
               stdcount[2]++;
           }

       }


        System.out.println("\nSUMMARY\n");
        System.out.println("AVG :"+avg);
        System.out.println("Scholarships provided \n full"+stdcount[0]+"\nHALF:"+stdcount[1]+"\n NONE:"+stdcount[2]);
        System.out.println("bellow avg std"+belowavgcount);

    }
}
