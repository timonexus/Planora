package de.timonexus.planora.desktop;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class FrontendInstaller {
    
    // attributes
    public static final String INDEX = "/frontend/index.html";
    public static final String FILE_LIST = "/frontend/files.txt";

    // several methods
    public static URL install() throws IOException{
        return install(FrontendInstaller.class.getResource(INDEX), Path.of(System.getProperty("user.home"), ".planora", "frontend"));
    }
    private static URL install(URL nIndex, Path nTargetDirectory) throws IOException{
        if(nIndex == null) throw new IOException("Frontend resource not found: " + INDEX);
        if("file".equals(nIndex.getProtocol())) return nIndex;

        List<String> files = readFileList();
        if(Files.exists(nTargetDirectory)){
            try (Stream<Path> walk = Files.walk(nTargetDirectory)){
                walk.sorted(Comparator.reverseOrder()).forEach(path -> path.toFile().delete());
            }
        }

        Files.createDirectories(nTargetDirectory);
        for(String file : files){
            Path target = nTargetDirectory.resolve(file).normalize();

            if(!target.startsWith(nTargetDirectory)) throw new IOException("Illegal frontend file: " + file);
            Files.createDirectories(target.getParent());

            try (InputStream inputStream = FrontendInstaller.class.getResourceAsStream("/frontend/" + file)){
                if(inputStream == null) throw new IOException("Frontend file not found: " + file);
                Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
            }
        }

        return nTargetDirectory.resolve("index.html").toUri().toURL();
    }

    private static List<String> readFileList() throws IOException{
        try (InputStream inputStream = FrontendInstaller.class.getResourceAsStream(FILE_LIST)){
            if(inputStream == null) throw new IOException("Frontend file list not found: " + FILE_LIST);

            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).lines().map(String::trim).filter(line -> !line.isEmpty() && !line.startsWith("#")).toList();
        }
    }
}
