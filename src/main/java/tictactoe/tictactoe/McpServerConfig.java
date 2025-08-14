package tictactoe.tictactoe;

import org.springframework.ai.mcp.server.autoconfigure.McpServerAutoConfiguration;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.context.annotation.Configuration;

@Configuration
@ImportAutoConfiguration(org.springframework.ai.mcp.server.autoconfigure.McpServerAutoConfiguration.class)
public class McpServerConfig {
}
