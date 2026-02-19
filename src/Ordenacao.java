import java.util.*;


public class Ordenacao {

    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();

        nomes.add("Nome 3");
        nomes.add("Nome 1");
        nomes.add("Nome 4");
        nomes.add("Nome 2");

        Collections.sort(nomes); // ordena a lista

        // for para mostrar os elementos ordenados
        for (String nome : nomes) {
            System.out.println(nome);

            }
        }
    }
