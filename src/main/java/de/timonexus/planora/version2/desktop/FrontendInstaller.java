package de.timonexus.planora.version2.desktop;

import java.io.IOException;
import java.io.InputStream;
import java.net.IDN;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public final class FrontendInstaller {
    
    public static final String INDEX = "/frontend/index.html";
    public static final String FILE_LIST = "/frontend/files.txt";

    public static URL install() throws IOException{
        return install()
    }

    private static URL install(URL nIndex, Path nTargetDirectory) throws IOException{
        if(nIndex == null) throw new IOException("Frontend resource not found: " + INDEX);
        if("file".equals(nIndex.getProtocol())) return nIndex;

        List<String> files = readFileList();
    }

    private static List<String> readFileList() throws IOException {
        try(InputStream InputStream = FrontendInstaller.class.getResourceAsStream(FILE_LIST)){
            if(InputStream == null) throw new IOException("Frontend file list not found: " + FILE_LIST);

            return new String(InputStream.readAllBytes(), StandardCharsets.UTF_8).lines().map(String::trim).filter(line -> !line.isEmpty() && !line.startsWith("#")).toList();
        }
    }
}
