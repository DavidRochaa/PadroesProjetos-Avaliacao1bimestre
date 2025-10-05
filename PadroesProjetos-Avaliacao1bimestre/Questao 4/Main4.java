// File: Relatorio.java
public interface Relatorio {
    String gerar();
}

// File: RelatorioBasico.java
import java.util.*;

public class RelatorioBasico implements Relatorio {
    private List<String> pedidos;

    public RelatorioBasico(List<String> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String gerar() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Relatório Básico de Pedidos ===\n");
        for (String pedido : pedidos) {
            sb.append("- ").append(pedido).append("\n");
        }
        return sb.toString();
    }
}

// File: DecoradorRelatorio.java
public abstract class DecoradorRelatorio implements Relatorio {
    protected Relatorio relatorioInterno;

    public DecoradorRelatorio(Relatorio relatorioInterno) {
        this.relatorioInterno = relatorioInterno;
    }

    @Override
    public String gerar() {
        return relatorioInterno.gerar();
    }
}

// File: DecoradorEstatisticas.java
public class DecoradorEstatisticas extends DecoradorRelatorio {
    public DecoradorEstatisticas(Relatorio relatorioInterno) {
        super(relatorioInterno);
    }

    @Override
    public String gerar() {
        String base = super.gerar();
        int total = base.split("\n- ").length - 1;
        return base + "\n--- Estatísticas ---\nTotal de pedidos: " + total + "\n";
    }
}

// File: DecoradorGrafico.java
public class DecoradorGrafico extends DecoradorRelatorio {
    public DecoradorGrafico(Relatorio relatorioInterno) {
        super(relatorioInterno);
    }

    @Override
    public String gerar() {
        String base = super.gerar();
        String graficoSimulado = "\n[Gráfico de Faturamento (simulado)]\n|***\n|** \n|*  \n";
        return base + graficoSimulado;
    }
}

// File: DecoradorExportarPDF.java
public class DecoradorExportarPDF extends DecoradorRelatorio {
    public DecoradorExportarPDF(Relatorio relatorioInterno) {
        super(relatorioInterno);
    }

    @Override
    public String gerar() {
        String base = super.gerar();
        return base + "\n[Exportado em PDF: relatorio-gerado.pdf]";
    }
}

// File: Main4.java
import java.util.*;

public class Main4 {
    public static void main(String[] args) {
        List<String> pedidos = Arrays.asList("Pedido-001", "Pedido-002", "Pedido-003");
        Relatorio basico = new RelatorioBasico(pedidos);

        System.out.println("--- Relatório Básico ---");
        System.out.println(basico.gerar());

        System.out.println("--- Relatório com Estatísticas e Gráfico ---");
        Relatorio comExtras = new DecoradorGrafico(new DecoradorEstatisticas(basico));
        System.out.println(comExtras.gerar());

        System.out.println("--- Relatório Completo com PDF ---");
        Relatorio completo = new DecoradorExportarPDF(new DecoradorGrafico(new DecoradorEstatisticas(basico)));
        System.out.println(completo.gerar());
    }
}


//Justificativa: Permite adicionar recursos extras ao relatório básico (estatísticas, gráficos, exportação em PDF) de forma flexível, sem alterar o código base.
