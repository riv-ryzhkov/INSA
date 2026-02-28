
public class Ami_2 {
    public static void main(String[] args) {
        int i,unite,dizaine,centaine;
        
        for (i=1;i<=999;i++){
            
           centaine=(i/100);
           
           dizaine=((i%100)/10);
           
           unite= ((i%100)%10);

           if((Math.pow(centaine,3)+Math.pow(dizaine,3)+Math.pow(unite,3))==i){

           System.out.println(i);
           }
           
           }

    }
    
}
