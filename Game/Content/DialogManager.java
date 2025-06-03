package Game.Content;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author Texas 
 */
public class DialogManager{
    private final String FILE_PATH = "Game/Content/Lines.json";
    private String categoryPath; // This will be in something like KingLines.Greetings.Favors
    private List<String> totalLines;
    

    public DialogManager(String Category) throws IOException{
        categoryPath = Category;
        String json = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
        totalLines = extractAllLines(json, categoryPath);
    }

    private List<String> extractAllLines(String file, String location){
        List<String> results = new ArrayList<>();
        String[] categories = location.split("\\.");
        
        int index = 0;

        for (String cat : categories) {
            index = file.indexOf("\"" + cat + "\"", index);
            if (index == -1){
                return results;
            }
        }

        int linesIndex = file.indexOf("\"lines\"", index);
        if (linesIndex == -1){
            return results;
        }

        int openBrace = file.indexOf("{", linesIndex);
        int closeBrace = findMatchingBrace(file, openBrace);

        if(openBrace == -1  || closeBrace == -1){
            return results;
        }

        String textBlock = file.substring(openBrace + 1, closeBrace);

        int searchIndex = 0;
        
        while((searchIndex = textBlock.indexOf("\"text\"", searchIndex)) != -1){
            int startQuote = textBlock.indexOf("\"", searchIndex + 7);
            int endQuote = textBlock.indexOf("\"", startQuote + 1);

            if(startQuote != -1 && endQuote != -1){
                results.add(textBlock.substring(startQuote + 1, endQuote));
                searchIndex = endQuote + 1;
            }
            else{
                break;
            }
        }

        return results;
    }

    public String getRandomLine(){
        if(totalLines == null || totalLines.isEmpty()){
            return "No lines available for: " + categoryPath;
        }

        Random rand = new Random();
        return totalLines.get(rand.nextInt(totalLines.size()));
    }

    private int findMatchingBrace(String json, int start) {
        int depth = 0;

        for(int i = start; i < json.length(); i++){
            if(json.charAt(i) == '{'){
                depth++;
            }

            else if(json.charAt(i) == '}'){
                depth--;
            }

            if(depth == 0){
                 return i;
            }
        }
        return -1;
    }
}