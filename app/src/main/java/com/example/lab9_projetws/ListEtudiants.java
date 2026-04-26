package com.example.lab9_projetws;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.lab9_projetws.beans.Etudiant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListEtudiants extends AppCompatActivity {

    private ListView listView;
    private Button btnRefresh;
    private RequestQueue requestQueue;
    private List<String> etudiantsList = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    private static final String loadUrl = "http://10.0.2.2/projet/ws/loadEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_etudiants);

        listView = findViewById(R.id.listView);
        btnRefresh = findViewById(R.id.btnRefresh);

        requestQueue = Volley.newRequestQueue(this);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, etudiantsList);
        listView.setAdapter(adapter);

        chargerEtudiants();

        btnRefresh.setOnClickListener(v -> chargerEtudiants());
    }

    private void chargerEtudiants() {
        StringRequest request = new StringRequest(Request.Method.GET, loadUrl,
                response -> {
                    Log.d("RESPONSE", response);

                    Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                    Collection<Etudiant> etudiants = new Gson().fromJson(response, type);

                    etudiantsList.clear();
                    for (Etudiant e : etudiants) {
                        String ligne = e.getId() + " - " + e.getNom() + " " + e.getPrenom() +
                                " | " + e.getVille() + " (" + e.getSexe() + ")";
                        etudiantsList.add(ligne);
                    }

                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, etudiants.size() + " etudiants charges",
                            Toast.LENGTH_SHORT).show();
                },
                error -> {
                    Log.e("VOLLEY", "Erreur : " + error.toString());
                    Toast.makeText(this, "Erreur : " + error.getMessage(),
                            Toast.LENGTH_LONG).show();
                });

        requestQueue.add(request);
    }
}