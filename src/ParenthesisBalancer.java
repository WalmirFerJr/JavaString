import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Classe de lógica de negócios responsável por verificar
 * o balanceamento de parênteses em uma string.
 */
public class ParenthesisBalancer {

    /**
     * Verifica se os parênteses em uma string estão corretamente balanceados.
     *
     * @param str A string de entrada.
     * @return "1" se balanceado ou sem parênteses, "0" caso contrário.
     */
    public String checkBalance(String str) {
        // Se a string for nula, consideramos como "sem parênteses" -> 1
        if (str == null) {
            return "1";
        }

        // Usamos uma Deque (pilha) para rastrear os parênteses de abertura
        Deque<Character> stack = new ArrayDeque<>();

        // Itera por cada caractere da string
        for (char c : str.toCharArray()) {

            if (c == '(') {
                // Se for um '(', empilha
                stack.push(c);
            } else if (c == ')') {
                // Se for um ')', tenta desempilhar

                // Erro 1: Tentou fechar parênteses, mas a pilha está vazia
                // (ex: ")hello(" ou "(()) )")
                if (stack.isEmpty()) {
                    return "0";
                }

                // Se a pilha não está vazia, remove um '('
                stack.pop();
            }
            // Outros caracteres (ex: 'h', 'e', 'l', 'o', ' ') são ignorados
        }

        // Ao final da string:
        // - Se a pilha estiver vazIA, todos os '(' foram fechados. -> "1"
        // - Se a pilha NÃO estiver vazia, sobraram '('. -> "0" (ex: "(hello(")
        return stack.isEmpty() ? "1" : "0";
    }
}