package com.example.myapplication_prueba;

import android.content.Intent;
import android.os.Bundle;

import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class GarageActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Auto> autos;
    int cantidadDeAutos = 6; // Aquí colocas la cantidad dinámica si la obtienes desde DB

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_garage);

        recyclerView = findViewById(R.id.recyclerViewAutos);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // 2 columnas

        autos = new ArrayList<>();

        // Aquí puedes simular los autos guardados
        autos.add(new Auto("Toyota Tacoma", "980-950", R.drawable.toyota_tacoma));
        autos.add(new Auto("Honda Accord", "JAW-330", R.drawable.honda_accord));
        autos.add(new Auto("Audi R8", "TRU-777", R.drawable.audi_r8));
        autos.add(new Auto("Toyota Camry", "HIJ-360", R.drawable.toyota_camry));
        autos.add(new Auto("Honda Civic", "ULT-CPO", R.drawable.honda_civic));
        autos.add(new Auto("Toyota Tacoma", "980-950", R.drawable.toyota_tacoma));
        autos.add(new Auto("Honda Accord", "JAW-330", R.drawable.honda_accord));
        autos.add(new Auto("Audi R8", "TRU-777", R.drawable.audi_r8));
        autos.add(new Auto("Toyota Camry", "HIJ-360", R.drawable.toyota_camry));
        autos.add(new Auto("Honda Civic", "ULT-CPO", R.drawable.honda_civic));
        autos.add(new Auto("Toyota Tacoma", "980-950", R.drawable.toyota_tacoma));
        autos.add(new Auto("Honda Accord", "JAW-330", R.drawable.honda_accord));
        autos.add(new Auto("Audi R8", "TRU-777", R.drawable.audi_r8));
        autos.add(new Auto("Toyota Camry", "HIJ-360", R.drawable.toyota_camry));
        autos.add(new Auto("Honda Civic", "ULT-CPO", R.drawable.honda_civic));

        // Si tuvieras una variable tipo int como “cantidadDeAutos”,
        // podrías cargar esa cantidad de objetos desde BD o lista.

        AutoAdapter adapter = new AutoAdapter(autos);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(new AutoAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Auto auto) {
                Intent intent = new Intent(GarageActivity.this, DetalleAuto.class);
                intent.putExtra("nombre", auto.getNombre());
                intent.putExtra("tablilla", auto.getTablilla());
                intent.putExtra("imagen", auto.getImagenResId());
                startActivity(intent);
            }
        });
    }

    public void handleCrearAuto(View v) {
        Intent i= new Intent(this, AddCar.class);
        startActivity(i);
    }



}
