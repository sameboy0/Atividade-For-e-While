import java.util.Scanner;

//Ryan Dias de Souza

public class AT3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int num , sequencia = 1;


        num = entrada.nextInt();
        while (num >= sequencia) {
            System.out.println(sequencia);
            sequencia *= 2;

        }
    }
}