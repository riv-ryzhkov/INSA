public class Table_de_conversion_6 {
    public static void main(String[] args) {
        float i=0;
        
        System.out.println("=================================");
        System.out.println("! km/h\t\t! milles/h          !");
        System.out.println("=================================");

        //~ for (i = 0; i <= 250; i += 20)
            //~ System.out.println(i + "\t\t" + i / 1.609);

        while (i <= 250.0){
            System.out.println(i + "\t\t" + i / 1.609);
            i += 20;
        }

        System.out.println("=================================");
    }

}
