package com.pro.battles.pubg.tournaments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputSide;
    private AppCompatButton btnCalculate, btnShare, btnCopy;
    private TextView textResultPlaceholder, textVolume, textSurfaceArea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputSide = findViewById(R.id.inputSide);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);
        textVolume = findViewById(R.id.textVolume);
        textSurfaceArea = findViewById(R.id.textSurfaceArea);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCube();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });
    }

    private void calculateCube() {
        String sideStr = inputSide.getText().toString().trim();
        if (TextUtils.isEmpty(sideStr)) {
            textVolume.setText("");
            textSurfaceArea.setText("");
            textResultPlaceholder.setText("Please enter side length");
            btnShare.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            return;
        }
        try {
            double side = Double.parseDouble(sideStr);
            if(side < 0){
                textVolume.setText("");
                textSurfaceArea.setText("");
                textResultPlaceholder.setText("Value must be positive");
                btnShare.setVisibility(View.GONE);
                btnCopy.setVisibility(View.GONE);
                return;
            }
            double volume = Math.pow(side, 3);
            double surfaceArea = 6 * Math.pow(side, 2);
            String volumeText = String.format("Volume = %.2f³ = %.2f", side, volume);
            String areaText = String.format("Surface Area = 6 × %.2f² = %.2f", side, surfaceArea);
            textVolume.setText(volumeText);
            textSurfaceArea.setText(areaText);
            textResultPlaceholder.setText("Result:");
            btnShare.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            textVolume.setText("");
            textSurfaceArea.setText("");
            textResultPlaceholder.setText("Invalid number");
            btnShare.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
        }
    }

    private void shareResult() {
        String volumeResult = textVolume.getText().toString();
        String areaResult = textSurfaceArea.getText().toString();
        if (!TextUtils.isEmpty(volumeResult) && !TextUtils.isEmpty(areaResult)) {
            String result = volumeResult + "\n" + areaResult;
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share Result"));
        }
    }

    private void copyResult() {
        String volumeResult = textVolume.getText().toString();
        String areaResult = textSurfaceArea.getText().toString();
        if (!TextUtils.isEmpty(volumeResult) && !TextUtils.isEmpty(areaResult)) {
            String result = volumeResult + "\n" + areaResult;
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Cube Calculation", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }
}