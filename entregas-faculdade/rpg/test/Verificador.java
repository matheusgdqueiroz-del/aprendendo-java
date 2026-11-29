package rpg.test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

// Pequeno apoio para as classes de teste: imprime [OK] ou [FALHOU] para cada verificação
// e permite silenciar a saída do jogo durante os cenários de QA.
public class Verificador {

    public static int aprovados = 0;
    public static int reprovados = 0;

    private static PrintStream saidaOriginal;

    public static void verificar(String descricao, boolean condicao) {
        if (condicao) {
            aprovados++;
            System.out.println("[OK]     " + descricao);
        } else {
            reprovados++;
            System.out.println("[FALHOU] " + descricao);
        }
    }

    public static void resumo() {
        System.out.println();
        System.out.println("Resultado: " + aprovados + " aprovados, " + reprovados + " reprovados.");
    }

    public static ByteArrayOutputStream silenciar() {
        saidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, java.nio.charset.StandardCharsets.UTF_8));
        return buffer;
    }

    public static void restaurar() {
        if (saidaOriginal != null) {
            System.setOut(saidaOriginal);
        }
    }
}
