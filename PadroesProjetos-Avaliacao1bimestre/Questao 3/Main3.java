// File: Assinante.java
public interface Assinante {
    void atualizar(String topico, Noticia noticia);
}

// File: Noticia.java
public class Noticia {
    private String titulo;
    private String conteudo;

    public Noticia(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }
}

// File: Topico.java
import java.util.*;

public class Topico {
    private String nome;
    private List<Assinante> assinantes = new ArrayList<>();

    public Topico(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void inscrever(Assinante assinante) {
        assinantes.add(assinante);
    }

    public void desinscrever(Assinante assinante) {
        assinantes.remove(assinante);
    }

    public void publicar(Noticia noticia) {
        System.out.println("Publicando no tópico '" + nome + "': " + noticia.getTitulo());
        for (Assinante a : new ArrayList<>(assinantes)) {
            a.atualizar(nome, noticia);
        }
    }
}

// File: Leitor.java
public class Leitor implements Assinante {
    private String nome;

    public Leitor(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String topico, Noticia noticia) {
        System.out.println("[" + nome + "] recebeu notícia em '" + topico + "': " + noticia.getTitulo());
    }
}

// File: PlataformaNoticias.java
import java.util.*;

public class PlataformaNoticias {
    private Map<String, Topico> topicos = new HashMap<>();

    public Topico obterOuCriarTopico(String nome) {
        return topicos.computeIfAbsent(nome, Topico::new);
    }
}

// File: Main3.java
public class Main3 {
    public static void main(String[] args) {
        PlataformaNoticias plataforma = new PlataformaNoticias();

        Topico politica = plataforma.obterOuCriarTopico("Política");
        Topico esportes = plataforma.obterOuCriarTopico("Esportes");
        Topico tecnologia = plataforma.obterOuCriarTopico("Tecnologia");

        Leitor alice = new Leitor("Alice");
        Leitor bruno = new Leitor("Bruno");
        Leitor carla = new Leitor("Carla");

        politica.inscrever(alice);
        politica.inscrever(bruno);
        esportes.inscrever(bruno);
        tecnologia.inscrever(carla);

        politica.publicar(new Noticia("Eleições 2026", "Resumo das últimas notícias..."));
        esportes.publicar(new Noticia("Final do Campeonato", "Time X venceu por 2x0."));
        tecnologia.publicar(new Noticia("Novo Smartphone", "Lançamento de novo modelo."));
    }
}

//Justificativa: Observer é ideal para manter listas de observadores (leitores) e notificar automaticamente quando um tópico publica uma nova notícia.