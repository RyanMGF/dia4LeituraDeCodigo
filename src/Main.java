import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int cachorroQuente, XSalada, Xbacon, TorradaSimples, refrigerante, valor;
        double total, preco;

        cachorroQuente = 1;
        XSalada = 2;
        Xbacon = 3;
        TorradaSimples = 4;
        refrigerante = 5;

        System.out.println("Digite o código do alimento: ");
        valor = sc.nextInt();
        valor = sc.nextInt();
        preco = valor + valor;
        switch (valor){
            case 1 :
                preco += 4.00;
                break;
            case 2 :
                preco += 4.50;
                break;
            case 3 :
                preco += 5.00;
                break;
            case 4 :
                preco += 2.00;
                break;
            case 5 :
                preco += 1.50;
                break;
            default:
                System.out.println("Valor inválido");
                break;
        }

        System.out.printf("Seu total deu: %.2f%n ", preco);





    }


}