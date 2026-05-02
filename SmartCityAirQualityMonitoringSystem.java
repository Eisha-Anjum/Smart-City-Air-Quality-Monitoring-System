import java.util.Scanner;
public class SmartCityAirQualityMonitoringSystem{
       public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Program stared....");
        System.out.print("Enter number of AQI readings: ");
        int n=sc.nextInt();
        float[] data=loadAQIdata(n);
        System.out.println("Processing data....");
        System.out.println("Detection pollution surges....");
        int[] surges=detectSurges(data);
        System.out.println("Generating report....");
        displayReport(data,surges);
        System.out.println("Total surges detected: "+surges.length);
        System.out.println("Program Ended Successfully.");
     }
       public static float[] loadAQIdata(int n){
          Scanner sc=new Scanner(System.in);
          float[] arr=new float[n];
          System.out.print("Enter AQI values: ");
             for(int i=0; i<n ;i++){
               arr[i]=sc.nextFloat();
             }
             return arr;
       }
        public static int[] detectSurges(float[] data){
         int count=0;
             for(int i=1; i<data.length-1 ;i++){
                if(data[i] > data[i-1]  && data[i] > data[i+1]  
                && (data[i] - data[i-1]) > 15 && (data[i] - data[i+1]) > 15 ){
                 System.out.println("Surges found at index: "+ i);
                 count++;
             }
          }
                if(count==0){
                  System.out.println("No polluion surges detected.");
                  return new int[0];
                }
                int[] surges=new int[count];
                int k=0;
               for(int i=1; i<data.length-1 ;i++){
                if(data[i] > data[i-1]  && data[i] > data[i+1]  
                && (data[i] - data[i-1]) > 15 && (data[i] - data[i+1]) > 15 ){
                 surges[k]=i;
                 k++;
             }
          }
               return surges;
        }
           public static String classifyAQI(float val){
             if(val<=50){
                return "Good";
             }
             else if(val<=100){
                return "Moderate";
             }
             else if(val<=150){
                return "Unhealthy";
             }
             else{
                return "Hazardous";
             }
        }
           public static String generateAlert(float val){
            String cat=classifyAQI(val);
             if(cat.equals("Good")){
                return "Safe to go outside.";
             }
             else if(cat.equals("Moderate")){
                return "Wear mask";
             }
             else if(cat.equals("Unhealthy")){
                return "Avoid outdoor activities";
             }
             else{
                return "Emergency: Stay indoors";
             }
        }
           public static void displayReport(float[] data, int[] surges){
             if(surges.length==0){
                  System.out.println("No surge data available to display.");
                  return;
                }
               for(int i=0; i<surges.length ;i++){
                  int index=surges[i];
                  float val=data[index];
                  System.out.println("------------------------------------------------");
                  System.out.println("Index: "+index+ " | AQI: " + val + " | Category: " + 
                  classifyAQI(val) + " | Alert: " + generateAlert(val));
            }

             System.out.println("------------------------------------------------");
        }
}