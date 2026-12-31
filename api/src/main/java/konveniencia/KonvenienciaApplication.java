package konveniencia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.TimeZone;

@SpringBootApplication
public class KonvenienciaApplication {

	public static void main(String[] args) {
		Locale.setDefault(Locale.of("pt", "BR"));
		TimeZone.setDefault(TimeZone.getTimeZone("America/Sao_Paulo"));
		SpringApplication.run(KonvenienciaApplication.class, args);
	}

}
