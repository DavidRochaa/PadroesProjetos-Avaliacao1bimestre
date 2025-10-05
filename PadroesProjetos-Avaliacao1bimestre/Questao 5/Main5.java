// File: ModeloDocumento.java
public abstract class ModeloDocumento implements Cloneable {
    protected String titulo;
    protected String esquemaCores;
    protected String fonte;
    protected String caminhoLogo;

    public ModeloDocumento(String titulo, String esquemaCores, String fonte, String caminhoLogo) {
        this.titulo = titulo;
        this.esquemaCores = esquemaCores;
        this.fonte = fonte;
        this.caminhoLogo = caminhoLogo;
    }

    public void setEsquemaCores(String esquemaCores) {
        this.esquemaCores = esquemaCores;
    }

    public void setFonte(String fonte) {
        this.fonte = fonte;
    }

    public void setCaminhoLogo(String caminhoLogo) {
        this.caminhoLogo = caminhoLogo;
    }

    public abstract ModeloDocumento clonarModelo();

    @Override
    public String toString() {
        return "Modelo: " + titulo + " [cores=" + esquemaCores + ", fonte=" + fonte + ", logo=" + caminhoLogo + "]";
    }
}

// File: ModeloCurriculo.java
public class ModeloCurriculo extends ModeloDocumento {
    private String layout;

    public ModeloCurriculo(String titulo, String esquemaCores, String fonte, String caminhoLogo, String layout) {
        super(titulo, esquemaCores, fonte, caminhoLogo);
        this.layout = layout;
    }

    public void setLayout(String layout) {
        this.layout = layout;
    }

    @Override
    public ModeloDocumento clonarModelo() {
        try {
            return (ModeloCurriculo) this.clone();
        } catch (CloneNotSupportedException e) {
            return new ModeloCurriculo(titulo, esquemaCores, fonte, caminhoLogo, layout);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " layout=" + layout;
    }
}

// File: ModeloProposta.java
public class ModeloProposta extends ModeloDocumento {
    private String ordemSecoes;

    public ModeloProposta(String titulo, String esquemaCores, String fonte, String caminhoLogo, String ordemSecoes) {
        super(titulo, esquemaCores, fonte, caminhoLogo);
        this.ordemSecoes = ordemSecoes;
    }

    public void setOrdemSecoes(String ordemSecoes) {
        this.ordemSecoes = ordemSecoes;
    }

    @Override
    public ModeloDocumento clonarModelo() {
        try {
            return (ModeloProposta) this.clone();
        } catch (CloneNotSupportedException e) {
            return new ModeloProposta(titulo, esquemaCores, fonte, caminhoLogo, ordemSecoes);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " seções=" + ordemSecoes;
    }
}

// File: Main5.java
public class Main5 {
    public static void main(String[] args) {
        ModeloCurriculo curriculoBase = new ModeloCurriculo(
            "Currículo Padrão", "Azul", "Arial", "/logos/padrao.png", "Layout A"
        );
        System.out.println("Modelo Base: " + curriculoBase);

        ModeloCurriculo curriculoCliente = (ModeloCurriculo) curriculoBase.clonarModelo();
        curriculoCliente.setEsquemaCores("Verde");
        curriculoCliente.setFonte("Times New Roman");
        curriculoCliente.setCaminhoLogo("/logos/clienteX.png");
        curriculoCliente.setLayout("Layout B");
        System.out.println("Cópia Personalizada: " + curriculoCliente);

        ModeloProposta propostaBase = new ModeloProposta(
            "Proposta Comercial", "Cinza", "Calibri", "/logos/padrao.png", "Introdução|Valores|Assinatura"
        );
        ModeloProposta propostaCliente = (ModeloProposta) propostaBase.clonarModelo();
        propostaCliente.setEsquemaCores("Vermelho");
        propostaCliente.setCaminhoLogo("/logos/clienteY.png");
        System.out.println("Proposta Personalizada: " + propostaCliente);
    }
}


//Justificativa: Prototype (clonagem) é a escolha natural: clona-se um modelo e aplica-se personalizações, evitando reconstrução custosa.