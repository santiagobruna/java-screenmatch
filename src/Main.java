import br.com.alura.screenmatch.modelos.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.modelos.calculos.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.modelos.Episodio;
import br.com.alura.screenmatch.modelos.modelos.Filme;
import br.com.alura.screenmatch.modelos.modelos.Pessoa;
import br.com.alura.screenmatch.modelos.modelos.Serie;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("---------------------------- SÉRIE ------------------------------");
        Serie lost = new Serie();
        lost.setNome("Lost");
        lost.setGenero("Teste");
        lost.setAnoDeLancamento(1989);
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        System.out.println("-----------------------------------------------------------------");
        Filme favorito = new Filme();
        favorito.setNome("The Matrix");
        favorito.setAnoDeLancamento(1999);
        favorito.setDuracaoEmMinutos(135);
        favorito.setIncluidoNoPlano(true);

        Filme outro = new Filme();
        outro.setNome("John Wick");
        outro.setAnoDeLancamento(2014);
        outro.setDuracaoEmMinutos(101);
        outro.setIncluidoNoPlano(true);

        Serie serie = new Serie();
        serie.setNome("La Casa de Papel");
        serie.setAnoDeLancamento(2017);
        serie.setIncluidoNoPlano(true);
        serie.setAtiva(true);
        serie.setTemporadas(5);
        serie.setEpisodiosPorTemporada(10);
        serie.setMinutosPorEpisodio(45);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(favorito);
        calculadora.inclui(outro);
        calculadora.inclui(serie);

        System.out.println("Tempo total: " +calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(outro);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVisualizacoes(300);
        filtro.filtra(episodio);

        System.out.println("-----------------------------------------------------------------");
        var filmeDaBruna = new Filme();
        filmeDaBruna.setNome("Bruna");
        filmeDaBruna.setDuracaoEmMinutos(200);
        filmeDaBruna.setAnoDeLancamento(2016);
        filmeDaBruna.avalia(10);

        ArrayList<Filme> listaDeFilmes = new ArrayList<>();
        listaDeFilmes.add(filmeDaBruna);
        listaDeFilmes.add(outro);
        listaDeFilmes.add(favorito);
        System.out.println("Tamanho da lista: " + listaDeFilmes.size());
        System.out.println("Primeiro Filme: " + listaDeFilmes.get(0).getNome());
        System.out.println(listaDeFilmes);

        System.out.println("-----------------------------------------------------------------");
        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Julia");
        pessoa1.setIdade(19);
        pessoa1.setProfissao("Desenvolvedora Fullstack");

        Pessoa pessoa2 = new Pessoa();
        pessoa2.setNome("Roberta Oliver");
        pessoa2.setIdade(22);
        pessoa2.setProfissao("Desenvolvedora Fullstack");

        Pessoa pessoa3 = new Pessoa();
        pessoa3.setNome("Robson");
        pessoa3.setIdade(30);
        pessoa3.setProfissao("Desenvolvedora Fullstack Senior");

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();
        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);
        System.out.println("Lista de pessoas completa: ");
        for (Pessoa pessoa: listaDePessoas){
            System.out.println(pessoa);
            System.out.println("--------------------");
        }

        System.out.println("Tamanho da lista de Pessoas: " + listaDePessoas.size());
        System.out.println("Primeiro Pessoa: " + listaDePessoas.get(0).getNome());
    }
}