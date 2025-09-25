package com.newfaucet.btc;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputWord;
    private TextView textResult;
    private AppCompatButton btnFind, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputWord = findViewById(R.id.inputWord);
        textResult = findViewById(R.id.textResult);
        btnFind = findViewById(R.id.btnFind);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String word = inputWord.getText().toString().trim().toLowerCase();
                if (TextUtils.isEmpty(word)) {
                    Toast.makeText(MainActivity.this, "Please enter a word", Toast.LENGTH_SHORT).show();
                    return;
                }
                List<String> rhymes = getRhymes(word);
                if (rhymes.isEmpty()) {
                    textResult.setText("No rhymes found!");
                } else {
                    // Show up to 8 rhymes only, NO "...and more!"
                    StringBuilder sb = new StringBuilder();
                    int limit = Math.min(8, rhymes.size());
                    for (int i = 0; i < limit; i++) {
                        sb.append(rhymes.get(i)).append("\n");
                    }
                    textResult.setText(sb.toString().trim());
                }
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        // You can add share and copy functionality here
    }

    // Simple rhyme database for demonstration
    private List<String> getRhymes(String word) {
        HashMap<String, List<String>> rhymeMap = new HashMap<>();
        rhymeMap.put("time", Arrays.asList("rhyme", "climb", "chime", "prime", "slime", "crime", "dime", "mime", "sublime", "thyme", "grime", "lifetime", "meantime"));
        rhymeMap.put("day", Arrays.asList("say", "play", "may", "way", "bay", "clay", "ray", "stay", "gray", "hay", "pay", "relay", "array"));
        rhymeMap.put("light", Arrays.asList("night", "bright", "fight", "flight", "height", "right", "site", "white", "kite", "might", "sight", "tight"));
        rhymeMap.put("love", Arrays.asList("dove", "glove", "shove", "of", "above"));
        rhymeMap.put("blue", Arrays.asList("true", "new", "flew", "grew", "cue", "due", "few", "hue", "through", "chew"));
        rhymeMap.put("star", Arrays.asList("car", "bar", "far", "jar", "par", "tar", "guitar", "avatar"));
        rhymeMap.put("rain", Arrays.asList("brain", "chain", "gain", "pain", "plain", "train", "vein", "main", "stain", "remain"));
        rhymeMap.put("fire", Arrays.asList("dire", "higher", "liar", "tire", "wire", "choir", "squire"));
        rhymeMap.put("night", Arrays.asList("light", "bright", "fight", "flight", "right", "site", "white", "kite", "might", "sight", "tight"));
        rhymeMap.put("see", Arrays.asList("be", "bee", "flee", "free", "glee", "he", "knee", "key", "me", "pea", "sea", "she", "thee", "tree", "we"));

        // Return the rhyme list or empty if not found
        List<String> result = rhymeMap.getOrDefault(word, new ArrayList<String>());

        // If not a known word, try partial rhyme match (last 2-3 letters)
        if (result.isEmpty() && word.length() > 2) {
            String ending = word.substring(word.length() - 2);
            for (String key : rhymeMap.keySet()) {
                if (key.endsWith(ending)) {
                    result = rhymeMap.get(key);
                    break;
                }
            }
        }
        return result;
    }
}