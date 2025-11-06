/**
 * Classe principal (ponto de entrada) da aplicação.
 * Responsável por receber a string e orquestrar a verificação.
 */
public class Main {

    public static void main(String[] args) {

        // 1. Validar se o usuário forneceu uma string
        if (args.length == 0) {
            System.out.println("Erro: Nenhum string de entrada fornecida.");
            System.out.println("Uso: java -cp src Main \"(sua (string) aqui)\"");
            System.out.println("Nota: Use aspas para strings com espaços.");
            return; // Encerra o programa
        }

        // A string de entrada é o primeiro argumento
        String inputString = args[0];

        try {
            // 2. Instanciar a classe de lógica
            ParenthesisBalancer balancer = new ParenthesisBalancer();

            // 3. Chamar o método da lógica com a string de entrada
            String result = balancer.checkBalance(inputString);

            // 4. Exibir o resultado final
            System.out.println("Entrada: " + inputString);
            System.out.println("Saída: " + result);

        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
    }
}