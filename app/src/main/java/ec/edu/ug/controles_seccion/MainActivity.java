package ec.edu.ug.controles_seccion;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerPaises;
    private ListView listViewCiudades;
    private GridView gridViewProductos;

    // Datos: País → Ciudades
    private Map<String, String[]> ciudadesPorPais;
    private String[] paises = {"Ecuador", "Perú", "Colombia"};

    // Productos fijos
    private List<Producto> productos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerPaises = findViewById(R.id.spinnerPaises);
        listViewCiudades = findViewById(R.id.listViewCiudades);
        gridViewProductos = findViewById(R.id.gridViewProductos);

        inicializarDatos();
        configurarSpinner();
        configurarGridView();
    }

    private void inicializarDatos() {
        // Ciudades por país
        ciudadesPorPais = new HashMap<>();
        ciudadesPorPais.put("Ecuador", new String[]{"Guayaquil", "Quito", "Cuenca"});
        ciudadesPorPais.put("Perú", new String[]{"Lima", "Arequipa", "Trujillo"});
        ciudadesPorPais.put("Colombia", new String[]{"Bogotá", "Medellín", "Cali"});

        // Productos con íconos nativos
        productos = new ArrayList<>();
        productos.add(new Producto("Laptop", android.R.drawable.ic_menu_manage));
        productos.add(new Producto("Teléfono", android.R.drawable.ic_menu_call));
        productos.add(new Producto("Cámara", android.R.drawable.ic_menu_camera));
        productos.add(new Producto("Auriculares", android.R.drawable.ic_lock_silent_mode_off));
    }

    private void configurarSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, paises);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPaises.setAdapter(adapter);

        spinnerPaises.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                String pais = paises[position];
                actualizarCiudades(pais);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void actualizarCiudades(String pais) {
        String[] ciudades = ciudadesPorPais.get(pais);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, ciudades);
        listViewCiudades.setAdapter(adapter);

        listViewCiudades.setOnItemClickListener((parent, view, position, id) -> {
            String ciudad = ciudades[position];
            Toast.makeText(this, "Ciudad: " + ciudad, Toast.LENGTH_SHORT).show();
        });
    }

    private void configurarGridView() {
        ProductoAdapter adapter = new ProductoAdapter(this, productos);
        gridViewProductos.setAdapter(adapter);

        gridViewProductos.setOnItemClickListener((parent, view, position, id) -> {
            String nombre = productos.get(position).getNombre();
            Snackbar.make(view, "Producto: " + nombre, Snackbar.LENGTH_LONG).show();
        });
    }
}