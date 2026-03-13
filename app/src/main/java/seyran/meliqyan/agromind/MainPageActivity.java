package seyran.meliqyan.agromind;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.elevation.ElevationOverlayProvider;

public class MainPageActivity extends AppCompatActivity {

    Button btnMap, btnPlantAnalysis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_page);

        // EdgeToEdge padding (optional)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnMap = findViewById(R.id.btnMap);
        btnPlantAnalysis = findViewById(R.id.btnPlantAnalysis);

        btnMap.setOnClickListener(v -> {
            startActivity(new Intent(MainPageActivity.this, MapActivity.class));
        });

        btnPlantAnalysis.setOnClickListener(v -> {
            startActivity(new Intent(MainPageActivity.this, PlantAnalysisActivity.class));
        });
    }
}