package pessoa;

public class Main {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa();

        // Definindo valores (usando setters)
        pessoa.setNome("Maria");   // Válido
        pessoa.setIdade(25);       // Válido

        // Tentativas inválidas
        pessoa.setNome("");        // Erro: Nome não pode ser vazio!
        pessoa.setIdade(150);      // Erro: Idade deve ser entre 0 e 120!

        // Lendo valores (usando getters)
        System.out.println("Nome: " + pessoa.getNome());   // Maria
        System.out.println("Idade: " + pessoa.getIdade()); // 25
    }

}