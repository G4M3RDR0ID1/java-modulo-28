import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        String caminho = "C:\\Users\\gamer\\OneDrive\\Área de Trabalho\\modulo28\\pessoas.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(caminho))){

            String linha;

            while ((linha = reader.readLine()) != null){

                //separa os dados
                String[] partes = linha.split(";");

                String nome = partes[0];
                int idade = Integer.parseInt(partes[1]);
                String profissao = partes[2];

                //Criar objeto
                Pessoa pessoa = new Pessoa(nome, idade, profissao);

                //exibir em xml

                System.out.println(pessoa.toXML());

            }

        } catch (IOException e){
            e.printStackTrace();
        }

    }

}