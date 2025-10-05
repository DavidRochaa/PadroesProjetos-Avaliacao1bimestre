// File: Transporte.java
public abstract class Transporte {
    protected String nome;

    public Transporte(String nome) {
        this.nome = nome;
    }

    // Método polimórfico — cada tipo de transporte implementa sua regra
    public abstract double calcularTarifa(Entrega entrega);

    public String getNome() {
        return nome;
    }
}

// File: Entrega.java
public class Entrega {
    private double distanciaKm;
    private double pesoKg;
    private double volumeM3;

    public Entrega(double distanciaKm, double pesoKg, double volumeM3) {
        this.distanciaKm = distanciaKm;
        this.pesoKg = pesoKg;
        this.volumeM3 = volumeM3;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getVolumeM3() {
        return volumeM3;
    }
}

// File: TransporteTerrestre.java
public class TransporteTerrestre extends Transporte {
    private double precoPorKm;
    private double taxaBase;

    public TransporteTerrestre(double precoPorKm, double taxaBase) {
        super("Transporte Terrestre");
        this.precoPorKm = precoPorKm;
        this.taxaBase = taxaBase;
    }

    @Override
    public double calcularTarifa(Entrega entrega) {
        // Exemplo: tarifa = taxaBase + (distância * preço por km)
        return taxaBase + entrega.getDistanciaKm() * precoPorKm;
    }
}

// File: TransporteAereo.java
public class TransporteAereo extends Transporte {
    private double precoPorKg;
    private double taxaFragilidade;

    public TransporteAereo(double precoPorKg, double taxaFragilidade) {
        super("Transporte Aéreo");
        this.precoPorKg = precoPorKg;
        this.taxaFragilidade = taxaFragilidade;
    }

    @Override
    public double calcularTarifa(Entrega entrega) {
        // Exemplo: tarifa = (peso * preço por kg) + taxa de fragilidade
        return entrega.getPesoKg() * precoPorKg + taxaFragilidade;
    }
}

// File: TransporteMaritimo.java
public class TransporteMaritimo extends Transporte {
    private double precoPorMetroCubico;
    private double taxaContainer;

    public TransporteMaritimo(double precoPorMetroCubico, double taxaContainer) {
        super("Transporte Marítimo");
        this.precoPorMetroCubico = precoPorMetroCubico;
        this.taxaContainer = taxaContainer;
    }

    @Override
    public double calcularTarifa(Entrega entrega) {
        // Exemplo: tarifa = (volume * preço por m³) + taxa de contêiner
        return entrega.getVolumeM3() * precoPorMetroCubico + taxaContainer;
    }
}

// File: ServicoDeTransporte.java
public class ServicoDeTransporte {
    public double calcular(Transporte transporte, Entrega entrega) {
        // polimorfismo em ação: o método certo é chamado conforme o tipo de transporte
        return transporte.calcularTarifa(entrega);
    }
}

// File: MainQ1.java
public class MainQ1 {
    public static void main(String[] args) {
        Entrega entrega1 = new Entrega(1200, 0, 0); // transporte terrestre
        Entrega entrega2 = new Entrega(0, 15, 0);   // transporte aéreo
        Entrega entrega3 = new Entrega(0, 0, 12.5); // transporte marítimo

        ServicoDeTransporte servico = new ServicoDeTransporte();

        Transporte terrestre = new TransporteTerrestre(1.5, 100);
        Transporte aereo = new TransporteAereo(25.0, 30.0);
        Transporte maritimo = new TransporteMaritimo(40.0, 150.0);

        System.out.println(terrestre.getNome() + ": R$ " + servico.calcular(terrestre, entrega1));
        System.out.println(aereo.getNome() + ": R$ " + servico.calcular(aereo, entrega2));
        System.out.println(maritimo.getNome() + ": R$ " + servico.calcular(maritimo, entrega3));
    }
}


//Justificativa: O polimorfismo foi aplicado para permitir que diferentes tipos de usuários do sistema (por exemplo, administrador, funcionário e cliente) compartilhem uma mesma interface ou classe base, mas comportem-se de maneiras distintas ao executar determinadas ações, como acessar o sistema, visualizar informações ou realizar operações específicas.