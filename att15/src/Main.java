import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


interface Observer {
    void atualizar(String titulo, String genero);
}


class Usuario implements Observer {
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void atualizar(String titulo, String genero) {
        System.out.println("[" + nome + "] Notificação: O " + genero + " '" + titulo + "' acabou de chegar na plataforma!");
    }
}


interface Subject {
    void inscrever(String genero, Observer observer);
    void desinscrever(String genero, Observer observer);
    void notificarObservers(String titulo, String genero);
}


class StreamingVideo implements Subject {
   
    private Map<String, List<Observer>> observadoresPorGenero;

    public StreamingVideo() {
        observadoresPorGenero = new HashMap<>();
        observadoresPorGenero.put("Ação", new ArrayList<>());
        observadoresPorGenero.put("Comédia", new ArrayList<>());
        observadoresPorGenero.put("Terror", new ArrayList<>());
        observadoresPorGenero.put("Anime", new ArrayList<>());
        observadoresPorGenero.put("Ficção Científica", new ArrayList<>());
    }

    @Override
    public void inscrever(String genero, Observer observer) {
        if (observadoresPorGenero.containsKey(genero)) {
            observadoresPorGenero.get(genero).add(observer);
        } else {
            System.out.println("Gênero " + genero + " não é suportado pela plataforma.");
        }
    }

    @Override
    public void desinscrever(String genero, Observer observer) {
        if (observadoresPorGenero.containsKey(genero)) {
            observadoresPorGenero.get(genero).remove(observer);
        }
    }

    @Override
    public void notificarObservers(String titulo, String genero) {
        if (observadoresPorGenero.containsKey(genero)) {
            List<Observer> inscritos = observadoresPorGenero.get(genero);
            for (Observer ob : inscritos) {
                ob.atualizar(titulo, genero);
            }
        }
    }

    public void cadastrarNovoConteudo(String titulo, String genero) {
        System.out.println("\n>>> NOVIDADE NA PLATAFORMA: '" + titulo + "' [" + genero + "] <<<");
        notificarObservers(titulo, genero);
    }
}


public class Main {
    public static void main(String[] args) {
    
        StreamingVideo netflixFake = new StreamingVideo();

   
        Usuario u1 = new Usuario("Luis");
        Usuario u2 = new Usuario("Beatriz");
        Usuario u3 = new Usuario("Carlos");
        Usuario u4 = new Usuario("Daniela");
        Usuario u5 = new Usuario("Eduardo");

        
        netflixFake.inscrever("Ação", u1);
        netflixFake.inscrever("Anime", u1);

        netflixFake.inscrever("Comédia", u2);
        netflixFake.inscrever("Ficção Científica", u2);

        netflixFake.inscrever("Terror", u3);
        netflixFake.inscrever("Ação", u3);

        netflixFake.inscrever("Anime", u4);
        netflixFake.inscrever("Comédia", u4);

        netflixFake.inscrever("Ficção Científica", u5);
        netflixFake.inscrever("Terror", u5);

        // Simulando os lançamentos de filmes e séries
        netflixFake.cadastrarNovoConteudo("Demon Slayer: Castelo Infinito", "Anime");
        netflixFake.cadastrarNovoConteudo("Mad Max: Furiosa", "Ação");
        netflixFake.cadastrarNovoConteudo("Interestelar 2", "Ficção Científica");
        netflixFake.cadastrarNovoConteudo("Invocação do Mal 4", "Terror");
        netflixFake.cadastrarNovoConteudo("Gente Grande 3", "Comédia");

     
        System.out.println("\n--- Mudança de preferências: Daniela cancelou as notificações de Comédia. ---");
        netflixFake.desinscrever("Comédia", u4);

      
        netflixFake.cadastrarNovoConteudo("Se Beber, Não Case! Parte 4", "Comédia");
    }
}