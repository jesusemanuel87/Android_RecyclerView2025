package com.example.android_recyclerview;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.android_recyclerview.model.Inmueble;
import com.example.android_recyclerview.repository.InmuebleRepository; // Importación añadida
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
    // El LiveData que la Activity observará.
    // Lo hacemos privado y solo exponemos un LiveData inmutable.
    private MutableLiveData<List<Inmueble>> listaInmuebles = new MutableLiveData<>();
    // Instancia del repositorio
    private InmuebleRepository repository;

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
        repository = InmuebleRepository.getInstance();
        cargarListaDeInmuebles();
    }

    // Método público para que la Activity observe los datos
    public LiveData<List<Inmueble>> getListaInmuebles() {
        return listaInmuebles;
    }

    // Método para cargar/re-cargar los datos
    public void cargarListaDeInmuebles() {
        List<Inmueble> inmuebles = repository.getInmuebles();
        listaInmuebles.setValue(inmuebles);
    }
}
