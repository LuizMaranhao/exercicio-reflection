import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe para demonstrar o uso de Java Reflection.
 * Objetivo: Instanciar, manipular e iterar uma lista dinamicamente.
 */
public class ExemploReflection {

    public static void main(String[] args) {
        try {
            // 1. Instanciar a lista via Reflection
            // Estamos pegando a classe ArrayList e criando uma nova instância
            Class<?> classeLista = ArrayList.class;
            List<String> minhaLista = (List<String>) classeLista.getDeclaredConstructor().newInstance();

            // 2. Obter o método "add" da interface List via Reflection
            // O método 'add' recebe um Object como parâmetro
            Method metodoAdd = classeLista.getMethod("add", Object.class);

            // 3. Colocar objetos na lista utilizando o método 'invoke'
            metodoAdd.invoke(minhaLista, "Java Reflection é Incrível!");
            metodoAdd.invoke(minhaLista, "Aprendendo na EBAC");
            metodoAdd.invoke(minhaLista, "Manipulação de alto nível");

            System.out.println("--- Itens adicionados com sucesso via Reflection ---\n");

            // 4. Iterar a lista exibindo os valores no console via Reflection
            // Vamos obter o método 'size' e o método 'get' para percorrer a lista
            Method metodoSize = classeLista.getMethod("size");
            Method metodoGet = classeLista.getMethod("get", int.class);

            int tamanho = (int) metodoSize.invoke(minhaLista);

            for (int i = 0; i < tamanho; i++) {
                Object valor = metodoGet.invoke(minhaLista, i);
                System.out.println("Item no índice " + i + ": " + valor);
            }

        } catch (Exception e) {
            // Tratamento de exceções (essencial ao usar Reflection)
            System.err.println("Erro ao manipular Reflection: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("\nProcesso de Reflection finalizado.");
        }
    }
}
