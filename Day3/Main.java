package Day3;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class Main {
    public static void main(String[] args) throws IOException {
        
        // -- Gaining input --
        List<String> lines = Files.readAllLines(Path.of("map.txt"));
        char[][] map = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            map[i] = lines.get(i).toCharArray();
        }
        for (char[] row : map) {
            System.out.println(row);
        }
       
       
       System.out.println(map);
    }
}
