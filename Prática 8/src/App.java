import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome da cidade");
        String cidade = scanner.nextLine();

        System.out.println(" Digite a distância desde a sua casa até a cidade");
        double distancia = scanner.nextDouble();

        System.out.println("Digite quantos km seu carro faz");
        double kmPorLitro = scanner.nextDouble();

        System.out.println("Digite o valor do litro da gasolina");
        double precoGasolina = scanner.nextDouble();

        double litrosNecessarios = distancia / kmPorLitro;
        double custoViagem = litrosNecessarios * precoGasolina;


        System.out.println("Cidade:" + cidade);
        System.out.println("Custo da viagem: R$" + String.format("%.2f", custoViagem));

        scanner.close();



    

    }
}
