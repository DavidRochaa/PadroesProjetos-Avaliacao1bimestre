// File: ProcessadorPagamento.java
public interface ProcessadorPagamento {
    boolean processar(RequisicaoPagamento requisicao);
}

// File: RequisicaoPagamento.java
public class RequisicaoPagamento {
    private double valor;
    private String referencia;

    public RequisicaoPagamento(double valor, String referencia) {
        this.valor = valor;
        this.referencia = referencia;
    }

    public double getValor() {
        return valor;
    }

    public String getReferencia() {
        return referencia;
    }
}

// --- Processadores concretos ---

// File: ProcessadorCartaoCredito.java
public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    private String idEstabelecimento;

    public ProcessadorCartaoCredito(String idEstabelecimento) {
        this.idEstabelecimento = idEstabelecimento;
    }

    @Override
    public boolean processar(RequisicaoPagamento requisicao) {
        System.out.println("Processando pagamento via Cartão de Crédito: estabelecimento = "
            + idEstabelecimento + ", valor = R$ " + requisicao.getValor());
        return true;
    }
}

// File: ProcessadorBoleto.java
public class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public boolean processar(RequisicaoPagamento requisicao) {
        System.out.println("Gerando boleto no valor de R$ " + requisicao.getValor()
            + " para referência: " + requisicao.getReferencia());
        return true;
    }
}

// File: ProcessadorPix.java
public class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public boolean processar(RequisicaoPagamento requisicao) {
        System.out.println("Enviando PIX de R$ " + requisicao.getValor()
            + " (ref: " + requisicao.getReferencia() + ")");
        return true;
    }
}

// --- Fábricas ---

// File: FabricaPagamento.java
public abstract class FabricaPagamento {
    public abstract ProcessadorPagamento criarProcessador();
}

// File: FabricaCartaoCredito.java
public class FabricaCartaoCredito extends FabricaPagamento {
    private String idEstabelecimento;

    public FabricaCartaoCredito(String idEstabelecimento) {
        this.idEstabelecimento = idEstabelecimento;
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorCartaoCredito(idEstabelecimento);
    }
}

// File: FabricaBoleto.java
public class FabricaBoleto extends FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorBoleto();
    }
}

// File: FabricaPix.java
public class FabricaPix extends FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPix();
    }
}

// File: ServicoPagamento.java
public class ServicoPagamento {
    private FabricaPagamento fabrica;

    public ServicoPagamento(FabricaPagamento fabrica) {
        this.fabrica = fabrica;
    }

    public boolean pagar(RequisicaoPagamento requisicao) {
        ProcessadorPagamento processador = fabrica.criarProcessador();
        return processador.processar(requisicao);
    }
}

// File: Main2.java
public class Main2 {
    public static void main(String[] args) {
        ServicoPagamento servicoCartao = new ServicoPagamento(new FabricaCartaoCredito("EMPRESA-123"));
        servicoCartao.pagar(new RequisicaoPagamento(250.0, "PEDIDO-001"));

        ServicoPagamento servicoBoleto = new ServicoPagamento(new FabricaBoleto());
        servicoBoleto.pagar(new RequisicaoPagamento(120.0, "PEDIDO-002"));

        ServicoPagamento servicoPix = new ServicoPagamento(new FabricaPix());
        servicoPix.pagar(new RequisicaoPagamento(55.5, "PEDIDO-003"));
    }
}
//Justificativa: Factory Method permite delegar criação às subclasses/factories; 
//o código cliente pede um PaymentProcessor de uma PaymentFactory sem conhecer implementações concretas.