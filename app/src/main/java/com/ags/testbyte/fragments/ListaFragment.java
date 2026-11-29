package com.ags.testbyte.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ags.testbyte.R;
import com.ags.testbyte.data.Transaccion;
import com.ags.testbyte.data.TransaccionAdapter;
import com.ags.testbyte.service.RespuestaApi;
import com.ags.testbyte.service.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ListaFragment extends Fragment {

    private RecyclerView recyclerView;
    private TransaccionAdapter adapter;

    private List<Transaccion> listaDatos = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_lista, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new TransaccionAdapter(listaDatos);
        recyclerView.setAdapter(adapter);
        cargarDatos();
    }

    private void cargarDatos() {
        RetrofitClient.getApi().obtenerDatos().enqueue(new Callback<RespuestaApi>() {
            @Override
            public void onResponse(@NonNull Call<RespuestaApi> call,
                                   @NonNull Response<RespuestaApi> response) {
                //if (!isAdded()) return;
                if (response.isSuccessful() && response.body() != null) {
                    listaDatos.clear();
                    listaDatos.addAll(response.body().getStatement());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(requireContext(),
                            "Error del servidor: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<RespuestaApi> call, @NonNull Throwable t) {
                Toast.makeText(requireContext(),
                        "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
