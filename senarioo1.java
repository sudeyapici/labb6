public class senarioo1 {
    public static int[] genisletilmisMevcut(int[] eskiMevcut, int yeniUzunluk) {
        int[] yeniMevcut = new int[yeniUzunluk];
        for (int i = 0; i < eskiMevcut.length; i++) {
            yeniMevcut[i] = eskiMevcut[i];
        }
        return yeniMevcut;
    }

    public static void main(String[] args) {
        int[] eskiMevcut = new int[20];
        for (int i = 0; i < eskiMevcut.length; i++) {
            eskiMevcut[i] = 1000 + i;
        }

        int[] yeniMevcut = genisletilmisMevcut(eskiMevcut, 42);

        System.out.print("eski mevcut = [");
        for (int i = 0; i < eskiMevcut.length; i++) {
            System.out.print(eskiMevcut[i]);
            if (i < eskiMevcut.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        System.out.print("yeni mevcut = [");
        for (int i = 0; i < yeniMevcut.length; i++) {
            System.out.print(yeniMevcut[i]);
            if (i < yeniMevcut.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
