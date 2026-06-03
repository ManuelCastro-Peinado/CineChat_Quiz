package es.studium.chatquiz;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.*;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.*;

import java.util.*;
public class SalasActivity extends AppCompatActivity {
    private RecyclerView rvSalas;
    private Button btnCreateSala;
    private Button btnLogout;
    private SalasAdapter adapter;
    private List<Sala> salasList;
    private RequestQueue requestQueue;
    private SharedPreferences sharedpreferences;
    private String token;
    private Handler handler = new Handler();
    private Runnable runnable;
    public static final String MyPREFERENCES = "CineChatCredentials";
    public static final String Token = "tokenKey";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salas);
        rvSalas = findViewById(R.id.rvSalas);
        btnCreateSala = findViewById(R.id.btnCreateSala);
        btnLogout = findViewById(R.id.btnLogout);
        sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        token = sharedpreferences.getString(Token, "");
        requestQueue = Volley.newRequestQueue(this);
        salasList = new ArrayList<>();
        adapter = new SalasAdapter(salasList, this);
        rvSalas.setLayoutManager(new LinearLayoutManager(this));
        rvSalas.setAdapter(adapter);
        loadSalas();
        startAutoRefresh();
        btnCreateSala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCreateSalaDialog();
            }
        });
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedpreferences.edit();
                editor.clear();
                editor.apply();
                stopService(new Intent(SalasActivity.this, MusicService.class));
                Intent i = new Intent(SalasActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
        startService(new Intent(this, MusicService.class));
    }
    private void startAutoRefresh() {
        runnable = new Runnable() {
            @Override
            public void run() {
                loadSalas();
                handler.postDelayed(this, 3000);
            }
        };
        handler.post(runnable);
    }
    private void loadSalas() {
        String url = "http://192.168.56.1/ApiRest/salas.php";
        StringRequest request = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray jsonArray = new JSONArray(response);
                            salasList.clear();
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject obj = jsonArray.getJSONObject(i);
                                salasList.add(new Sala(
                                        obj.getInt("idSala"),
                                        obj.getString("nombreSala"),
                                        obj.getString("descripcion"),
                                        obj.getInt("totalMiembros")
                                ));
                            }
                            adapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(SalasActivity.this,
                                "Error: " + error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> h = new HashMap<>();
                h.put("Authorization", token);
                return h;
            }   
        };
        requestQueue.add(request);
    }
    private void showCreateSalaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Crear sala");
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_create_sala, null);
        final EditText etNombre = view.findViewById(R.id.etNombreSala);
        final EditText etDescripcion = view.findViewById(R.id.etDescripcionSala);
        builder.setView(view);
        builder.setPositiveButton("Crear", null);
        builder.setNegativeButton("Cancelar", null);
        final AlertDialog dialog = builder.create();
        dialog.show();
        Button btn = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String nombre = etNombre.getText().toString().trim();
                final String descripcion = etDescripcion.getText().toString().trim();
                if (nombre.isEmpty()) {
                    etNombre.setError("Obligatorio");
                    return;
                }
                createSala(nombre, descripcion);
                dialog.dismiss();
            }
        });
    }
    private void createSala(final String nombre, final String descripcion) {
        String url = "http://192.168.56.1/ApiRest/salas.php";
        StringRequest request = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            if (obj.has("idSala")) {
                                Toast.makeText(SalasActivity.this, "Sala creada", Toast.LENGTH_SHORT).show();
                                loadSalas();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                        Toast.makeText(SalasActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("action", "crear");
                params.put("nombreSala", nombre);
                params.put("descripcion", descripcion);
                return params;
            }
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(request);
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        startAutoRefresh();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}