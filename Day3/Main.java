package Day3;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        
        // -- Gaining input --
        List<String> lines = Files.readAllLines(Path.of("Day3/map.txt"));
        char[][] map = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            map[i] = lines.get(i).toCharArray();
        }
        int squares = 0;

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++ ){
                int maxSize = Math.min(map.length - row, map[row].length - col);
                if(map[row][col] == '#'){
                    for (int i = 1; i < maxSize; i++){
                        if (map[row][col + i] == '#' && map[row + i][col + i] == '#' && map[row + i][col] == '#'){
                            squares++;
                        }
                    }
                }
            }
        }
        
        System.out.println(squares);
    }
}
