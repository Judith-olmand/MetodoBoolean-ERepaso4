import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;

        while(contador < 5){
            try {
                System.out.println("Escriba un número");
                int numero = sc.nextInt();
                sc.nextLine();
                if (numero > 1){
                    contador++;
                    boolean resultado = numeroPrimo(numero);
                    if(resultado == true){
                        System.out.println("El número " + numero + " es primo");
                    } else {
                        System.out.println("El número " + numero + " no es primo");
                    }
                }else {
                    System.out.println("Para comprobar si es primo ha de ser mayor que 1");
                }


            }catch (InputMismatchException ex){
                System.err.println("El valor introducido no es valido");
                sc.nextLine();
            }
        }


    }

    public static Boolean numeroPrimo(int numero){
        int divisores = 0;
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores++;
            }
        }
        if (divisores == 2){
            return true;
        }else {
            return false;
        }
    }
}