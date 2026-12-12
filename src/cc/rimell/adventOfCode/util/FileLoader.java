package cc.rimell.adventOfCode.util;

import java.io.*;
import java.util.*;

public class FileLoader {
        
    public static String[] readFile(File file) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader (file));
        String line = null;
        ArrayList<String> lines = new ArrayList<String>();
        try {
            while((line = reader.readLine()) != null) {
                lines.add(line);
            }

            return lines.toArray(new String[0]);
        } finally {
            reader.close();
        }
    }
}
