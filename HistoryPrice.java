import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HistoryPrice {
    public static void main(String[] args) {

        List<Float> precos = new ArrayList<>();
        Scanner scan = new Scanner(System.in);

        System.out.println("Quantidade de preços para inserir?");
        Integer quantidadeDePrecos = scan.nextInt();

        for(int i =0; i < quantidadeDePrecos; i++){
            System.out.println("Informe o valor para o preço " +  (i+1));
            precos.add(scan.nextFloat());
        }


    }
}