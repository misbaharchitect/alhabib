package com.example.docker_demo_client.httpconfig;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@RestController
public class ClientController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClientController.class);
    private final RestClient restClient;
    private final Environment environment;
    private final Path storageDir;

    public ClientController(RestClient.Builder builder, @Value("${server.url}") String serverUrl,
                            Environment environment, @Value("${file.path}") String file) {
        this.environment = environment;
        this.storageDir = Paths.get(file);
        LOGGER.info("**********************************");
        LOGGER.info("serverUrl: {}", serverUrl);
        this.restClient = builder.baseUrl(serverUrl).build();
    }

    @GetMapping
    public String getHelloClient() {
        LOGGER.info("Client is called for Hello");
        return "Hello from Client machine - " + environment.getProperty("HOSTNAME");
    }

    @GetMapping("/server")
    public String getHelloClientFromServer() {
        LOGGER.info("Client is calling SERVER for Hello");
        String response = restClient.get().retrieve().body(String.class);
        LOGGER.info("Response received from SERVER as: {}", response);
        return response;
    }

    @GetMapping("/server/{userName}")
    public String getHelloClientUserFromServer(@PathVariable String userName) {
        LOGGER.info("Client is calling User-SERVER for Hello");
        String response = restClient.get().uri(userName).retrieve().body(String.class);
        LOGGER.info("Response received from User-SERVER as: {}", response);
        return response;
    }

    @PostMapping("/write/{fileName}")
    public String writeToFile(@PathVariable String fileName, @RequestBody String data) throws IOException {
        LOGGER.info("Writing to a file");
        saveToFile(fileName, data);
        LOGGER.info("Data written to file {} successfully.", fileName);
        return "Data written to file successfully.";
    }

    public void saveToFile(String filename, String content) throws IOException {
        // Ensure the directory exists
        Files.createDirectories(this.storageDir);

        Path targetFile = this.storageDir.resolve(filename);

        // Writes the string (creates the file if missing, overwrites if it exists)
        Files.writeString(
                targetFile,
                content + "\n",
                StandardOpenOption.CREATE,
                // Note: To append text to the end of an existing file instead of overwriting it,
                // replace StandardOpenOption.TRUNCATE_EXISTING with StandardOpenOption.APPEND.
                StandardOpenOption.APPEND
//                StandardOpenOption.TRUNCATE_EXISTING
        );
    }
}
