package com.kd.etl.designer.service;

import io.modelcontextprotocol.client.McpAsyncClient;
import io.modelcontextprotocol.spec.McpSchema;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.util.List;
import java.util.Map;


@Slf4j
@Service
public class JobAnalysisServiceImpl implements JobAnalysisService{

    private final ChatClient chatClient;
    private final McpAsyncClient mcpAsyncClient;
    public JobAnalysisServiceImpl(
            ChatClient.Builder chatClientBuilder,
            List<McpAsyncClient> mcpAsyncClients
    ) {
        this.chatClient = chatClientBuilder.build();
        this.mcpAsyncClient = mcpAsyncClients.get(0);
    }
    @Override
    public Flux<String> analyseEtlJob(String jobId) {

        McpSchema.CallToolRequest request = new McpSchema.CallToolRequest(
                "get_compact_spark_diagnostics",
                Map.of("app_id", jobId)
        );


        return mcpAsyncClient.callTool(request)
                .flatMapMany(result -> {
                    if (Boolean.TRUE.equals(result.isError())) {
                        return Flux.error(new IllegalStateException(
                                "MCP tool 'greet' returned an error: " + result.content()
                        ));
                    }
                    return Flux.fromIterable(result.content())
                            .filter(McpSchema.TextContent.class::isInstance)
                            .map(McpSchema.TextContent.class::cast)
                            .map(McpSchema.TextContent::text);
                })
                        .collectList()
                .map(chunks -> String.join("\n", chunks))
                .flatMapMany(diagnostics -> chatClient.prompt()
                        .system("""
                            You are a Spark performance engineer.
                            Analyze the provided Spark diagnostics and highlight slow stages, shuffles, spills, and bottlenecks.
                            Suggest solutions to mitigate the issues at certain stages and configurations to use.
                            """)
                        .user(u -> u.text("""
                            Spark application ID: {app_id}

                            Diagnostics:
                            {diagnostics}
                            """)
                                .param("app_id", jobId)
                                .param("diagnostics", diagnostics))
                        .stream()
                        .content());

    }
}
