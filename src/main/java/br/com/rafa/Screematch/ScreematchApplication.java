package br.com.rafa.Screematch;

import br.com.rafa.Screematch.model.DadosEpisodio;
import br.com.rafa.Screematch.model.DadosSerie;
import br.com.rafa.Screematch.model.DadosTemporada;
import br.com.rafa.Screematch.service.ConsumoAPI;
import br.com.rafa.Screematch.service.ConverterDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreematchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreematchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		var consumoApi = new ConsumoAPI();

		var json = consumoApi.ObterDados("https://www.omdbapi.com/?t=arrested+development&apikey=d75c6785");

		System.out.println(json);

		ConverterDados conversor = new ConverterDados();

		DadosSerie dadosSerie = conversor.obterDados(json, DadosSerie.class);

		System.out.println(dadosSerie);

		json = consumoApi.ObterDados("https://www.omdbapi.com/?t=arrested+development&season=2&episode=1&apikey=d75c6785");

		DadosEpisodio dadosEpisodio = conversor.obterDados(json,DadosEpisodio.class);

		System.out.println(dadosEpisodio);

		List<DadosTemporada> temporadas = new ArrayList<>();

		for (int i = 1; i <= dadosSerie.totaTemporadas(); i++) {

			json = consumoApi.ObterDados("https://www.omdbapi.com/?t=arrested+development&season=%d&apikey=d75c6785".formatted(i));
			DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
			temporadas.add(dadosTemporada);
		}

		temporadas.forEach(System.out::println);


	}
}
