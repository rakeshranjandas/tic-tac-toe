package tictactoe.tictactoe;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tictactoe.tictactoe.tools.GameService;

import java.util.List;

@SpringBootApplication
public class TictactoeApplication {
	public static void main(String[] args) {
		SpringApplication.run(TictactoeApplication.class, args);
	}

	@Bean
	public List<ToolCallback> aiTools(GameService gameService) {
		return List.of(ToolCallbacks.from(gameService));
	}
}
