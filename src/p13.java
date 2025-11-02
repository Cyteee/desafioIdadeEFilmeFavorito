import java.util.Locale;
import java.util.Scanner;

public class p13 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade: ");

        int idadeUs;
        idadeUs = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o nome do seu filme favorito: ");

        String filmeFav;
        filmeFav = sc.nextLine();

        System.out.printf("Idade %d, Filme: %s%n", idadeUs, filmeFav);
    }
}