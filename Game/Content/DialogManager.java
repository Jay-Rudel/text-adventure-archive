import org.json.JSONObject;
import org.json.JSONArray;

import java.io.*;
import java.nio.file.*;

public class DialogManager {
    private JSONObject dialog;

    public DialogManager(String filePath) throws IOException {
        String content = Files.readString(Path.of(filePath));
        dialog = new JSONObject(content);
    }

    public void displayLine(String section, String lineKey) {
        JSONObject sectionObj = dialog.getJSONObject(section);
        JSONObject line = sectionObj.getJSONObject(lineKey);

        String speaker = line.optString("speaker", ""); // optional
        String text = line.getString("text");

        if (!speaker.isEmpty()) {
            System.out.println(speaker + ": " + text);
        } else {
            System.out.println(text);
        }

        if (line.has("choices")) {
            JSONArray choices = line.getJSONArray("choices");
            for (int i = 0; i < choices.length(); i++) {
                System.out.println("[" + (i + 1) + "] " + choices.getString(i));
            }
        }
    }

    public static void main(String[] args) throws IOException {
        DialogManager dm = new DialogManager("dialog.json");

        dm.displayLine("intro", "line1");
        System.out.println();
        dm.displayLine("intro", "line2");
    }
}
