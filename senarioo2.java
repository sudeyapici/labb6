import java.util.Random;

public class senarioo2 {
    public static int[] saga1kezDondurme(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }

        int sonDeger = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = sonDeger;
        return arr;
    }

    public static void DiziYazdirma(int[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) {
        Random rd = new Random();
        int uzunluk = rd.nextInt(11) + 10;
        int[] orijinal = new int[uzunluk];

        for (int i = 0; i < uzunluk; i++) {
            orijinal[i] = rd.nextInt(100);
        }

        System.out.print("Orijinal dizi = ");
        DiziYazdirma(orijinal);

        int[] dondurulmus = saga1kezDondurme(orijinal);

        System.out.print("Döndürülmüş dizi = ");
        DiziYazdirma(dondurulmus);
    }
}
