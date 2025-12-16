
    import java.util.Random;

    public class senarioo4 {
        public static void main(String[] args) {
            Random rand = new Random();
            int[] arr = new int[30];


            for (int i = 0; i < arr.length; i++) {
                arr[i] = rand.nextInt(100) + 1;
            }


            System.out.print("Dizi: [ ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i < arr.length - 1) System.out.print(", ");
            }
            System.out.println(" ]");


            int tepeSayisi = 0;
            int enYuksekTepe = Integer.MIN_VALUE;

            System.out.print("Tepeler: [ ");
            for (int i = 1; i < arr.length - 1; i++) {
                if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                    System.out.print(arr[i] + " ");
                    tepeSayisi++;
                    if (arr[i] > enYuksekTepe) {
                        enYuksekTepe = arr[i];
                    }
                }
            }
            System.out.println("]");


            System.out.println("Toplam tepe sayısı: " + tepeSayisi);
            if (tepeSayisi > 0) {
                System.out.println("En yüksek tepe değeri: " + enYuksekTepe);
            } else {
                System.out.println("Tepe bulunamadı.");
            }
        }
    }


