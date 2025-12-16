import java.util.Random;
public class senarioo3 {
    public static void main ( String [] args ){
        final int gunler = 1000000;
        char [] havaDurumu = new  char[100];
        int index = 0;
        for (int i = 0; i<40;i++){
            havaDurumu[index++]= 'S';
        }
        for (int i = 0; i<30;i++){
            havaDurumu[index++]= 'C';
        }
        for (int i = 0; i<20;i++){
            havaDurumu[index++]= 'R';
        }
        for (int i = 0; i<10;i++){
    }       havaDurumu[index++]= 'T';
        long sunny= 0 , cloudy=0 , rainy = 0, stormy = 0;
        Random rd= new Random();
        for ( int d = 0; d <gunler; d++){
            int pick = rd.nextInt(100);
            char a = havaDurumu[pick];
            if ( a == 'S')     {
                sunny++;
            } else if (a == 'C') {
                cloudy++                ;

            } else if (a== 'R') {
                rainy++;

            } else if (a == 'T') {
                stormy++;

            }

        }
        sonucYazdirma("Sunny" , sunny,gunler);
        sonucYazdirma("Cloudy " ,cloudy,gunler);
        sonucYazdirma("Rainy",rainy,gunler);
        sonucYazdirma("Stormy" , stormy,gunler);





}
           public static void sonucYazdirma(String name,long count,int total){
        double yuzdelik = (count *100.0) / total;
        System.out.printf("%s : %,d (%.2f%%) %n" , name,count,yuzdelik);

           }



}
