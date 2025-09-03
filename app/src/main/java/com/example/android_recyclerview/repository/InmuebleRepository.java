package com.example.android_recyclerview.repository;

import com.example.android_recyclerview.model.Inmueble;
import com.example.android_recyclerview.R;

import java.util.ArrayList;
import java.util.List;

public class InmuebleRepository {

    private static InmuebleRepository instance;
    private List<Inmueble> inmuebles = new ArrayList<>();

    private InmuebleRepository() {
        initializeInmuebles();
    }

    public static InmuebleRepository getInstance() {
        if (instance == null) {
            instance = new InmuebleRepository();
        }
        return instance;
    }

    private void initializeInmuebles() {
        // Crear 5 inmuebles de ejemplo
        // DEBES REEMPLAZAR R.drawable.casaX con los IDs de tus imágenes reales
        // Asumiendo que tienes imágenes llamadas: casa1.png, casa2.png, etc. en res/drawable
        inmuebles.add(new Inmueble("Calle Falsa 123, Springfield", 120.5, 250000.00, R.drawable.casa01));
        inmuebles.add(new Inmueble("Avenida Siempreviva 742, Shelbyville", 95.0, 180000.00, R.drawable.casa02));
        inmuebles.add(new Inmueble("Bulevar del Centro 45, Capital City", 200.75, 450000.00, R.drawable.casa03));
        inmuebles.add(new Inmueble("Pasaje Estrecho 8, Ogdenville", 80.0, 150000.00, R.drawable.casa01));
        inmuebles.add(new Inmueble("Ruta Lejana 99, North Haverbrook", 350.0, 600000.00, R.drawable.casa01));
    }

    public List<Inmueble> getInmuebles() {
        return inmuebles;
    }
}
