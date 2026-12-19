package com.example.k8_demo_client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;

@RestController
public class ClientController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClientController.class);
    private final Environment environment;

    private final String myProperty;
    private final String yourProperty;
    private final String mySecret;
    private final Path storageDir;

    public ClientController(Environment environment, @Value("${my-property}") String myProperty,
                            @Value("${your-property}") String yourProperty, @Value("${my-secret}")String mySecret,
                            @Value("${file-path}") String file) {
        this.environment = environment;
        this.myProperty = myProperty;
        this.yourProperty = yourProperty;
        this.mySecret = mySecret;
        this.storageDir = Paths.get(file);;
        System.out.println("**********************************");
    }

    @GetMapping
    public String getHelloClient() {
        System.out.println("Client is called for Hello");
        return "Hello from Client pod - " + environment.getProperty("HOSTNAME");
    }

    @GetMapping("/properties")
    public Map<String, String> getHelloClientFromServer() {
        System.out.println("Client is calling SERVER for Hello");
        Map<String, String> properties = new HashMap<>();
        properties.put("myProperty", myProperty);
        properties.put("yourProperty", yourProperty);
        properties.put("mySecret", mySecret);
        System.out.println("Properties are: " + properties);
        return properties;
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
