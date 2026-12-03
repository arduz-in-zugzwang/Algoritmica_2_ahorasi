package com.bo.upb.algoritmica.graph.ui;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * FileUtilsMy
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class FileUtilsMy {
    static final File CARPETA_GRAFOS = new File("C:\\Users\\Sofia\\IdeaProjects\\javeSE03\\src\\main\\java\\com\\bo\\upb\\algoritmica\\docs");

    public static List<String> readContentFile(String pathFile) throws IOException {
        List<String> result = new ArrayList<>();

        LineIterator it = FileUtils.lineIterator(new File(pathFile), StandardCharsets.UTF_8.name());
        while (it.hasNext()) {
            String line = it.nextLine();
            if (line == null || line.trim().length() == 0)
                continue;

            result.add(line);
        }
        return result;
    }

    public static void writeContentFile(String pathFile, String text){
        try {
            FileUtils.write(new File(pathFile), text, "UTF-8");
            System.out.println("replaceContentFile Successful!!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        String pathFile;

        // READ CONTENT FILE
        pathFile = new File(CARPETA_GRAFOS, "grafo-datos.txt").getPath();
        List<String> lines = readContentFile(pathFile);
        for (String line : lines) {
            System.out.println(line);
        }

        // SAVE CONTENT FILE
        //guardar notificacion nueva
        //se imrpime el vertice con sus coordenadas en x y en y
        pathFile = new File(CARPETA_GRAFOS, "grafo-datos2.txt").getPath();
        lines.add("linea x");
        String content = String.join("\n", lines);
        writeContentFile(pathFile, content);
    }
}
