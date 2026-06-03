package es.studium.chatquiz;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ChatActivity extends AppCompatActivity {
    private TextView tvSalaName;
    private RecyclerView rvMensajes;
    private EditText etMensaje;
    private Button btnEnviar;
    private MensajesAdapter adapter;
    private List<Mensaje> mensajesList;
    private RequestQueue requestQueue;
    private SharedPreferences sharedpreferences;
    private String token;
    private int idSala;
    private String nombreSala;
    private boolean isRunning = true;
    public static final String MyPREFERENCES = "CineChatCredentials";
    public static final String Token = "tokenKey";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        tvSalaName = findViewById(R.id.tvSalaName);
        rvMensajes = findViewById(R.id.rvMensajes);
        etMensaje = findViewById(R.id.etMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        token = sharedpreferences.getString(Token, "");
        requestQueue = Volley.newRequestQueue(this);
        idSala = getIntent().getIntExtra("idSala", 0);
        nombreSala = getIntent().getStringExtra("nombreSala");
        tvSalaName.setText(nombreSala);
        mensajesList = new ArrayList<>();
        adapter = new MensajesAdapter(mensajesList);
        rvMensajes.setLayoutManager(new LinearLayoutManager(this));
        rvMensajes.setAdapter(adapter);
        loadMensajes();
        unirseASala();
        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mensaje = etMensaje.getText().toString().trim();
                if (mensaje.equals("/quiz")) {
                    etMensaje.setText("");
                    loadQuiz();
                } else {
                    sendMensaje();
                }
            }
        });
        startAutoRefresh();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_chat, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_miembros) {
            loadMiembros();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private void loadMensajes() {
        String url = "http://192.168.56.1/ApiRest/mensajes.php?idSala=" + idSala;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray jsonArray = new JSONArray(response);
                            mensajesList.clear();
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject obj = jsonArray.getJSONObject(i);
                                Mensaje m = new Mensaje(
                                        obj.getInt("idMensaje"),
                                        obj.getString("username"),
                                        obj.getString("contenido"),
                                        obj.getString("fechaCreacion")
                                );
                                mensajesList.add(m);
                            }
                            adapter.notifyDataSetChanged();
                            if (mensajesList.size() > 0) {
                                rvMensajes.scrollToPosition(mensajesList.size() - 1);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this,
                                "Error: " + error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void sendMensaje() {
        final String contenido = etMensaje.getText().toString().trim();
        if (contenido.isEmpty()) return;
        String url = "http://192.168.56.1/ApiRest/mensajes.php";
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            if (obj.has("idMensaje")) {
                                etMensaje.setText("");
                                loadMensajes();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idSala", String.valueOf(idSala));
                params.put("contenido", contenido);
                return params;
            }
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void loadQuiz() {
        String url = "http://192.168.56.1/ApiRest/quiz.php";
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            Quiz quiz = new Quiz(
                                    obj.getInt("idPregunta"),
                                    obj.getString("titulo_pelicula"),
                                    obj.getString("pregunta"),
                                    obj.getString("respuesta_correcta"),
                                    obj.getString("opcion_a"),
                                    obj.getString("opcion_b"),
                                    obj.getString("opcion_c"),
                                    obj.getString("opcion_d"),
                                    obj.getString("url_trailer")
                            );
                            showQuizDialog(quiz);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(ChatActivity.this,
                                    "Error quiz",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this,
                                "Error: " + error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void showQuizDialog(final Quiz quiz) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(quiz.getTituloPelicula());
        builder.setCancelable(false);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_quiz, null);
        final TextView tvPregunta = view.findViewById(R.id.tvPregunta);
        final Button btnA = view.findViewById(R.id.btnOpcionA);
        final Button btnB = view.findViewById(R.id.btnOpcionB);
        final Button btnC = view.findViewById(R.id.btnOpcionC);
        final Button btnD = view.findViewById(R.id.btnOpcionD);
        tvPregunta.setText(quiz.getPregunta());
        btnA.setText("A) " + quiz.getOpcionA());
        btnB.setText("B) " + quiz.getOpcionB());
        btnC.setText("C) " + quiz.getOpcionC());
        btnD.setText("D) " + quiz.getOpcionD());
        builder.setView(view);
        final AlertDialog dialog = builder.create();
        dialog.show();
        btnA.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { verificarRespuesta(quiz, "A", dialog); }
        });
        btnB.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { verificarRespuesta(quiz, "B", dialog); }
        });
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { verificarRespuesta(quiz, "C", dialog); }
        });
        btnD.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { verificarRespuesta(quiz, "D", dialog); }
        });
    }
    private void verificarRespuesta(final Quiz quiz, final String respuesta, final AlertDialog dialog) {
        String url = "http://192.168.56.1/ApiRest/quiz.php";
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            boolean correcto = obj.getBoolean("correcto");
                            String urlTrailer = obj.getString("url_trailer");
                            dialog.dismiss();
                            if (correcto) {
                                showTrailerDialog(urlTrailer, quiz.getTituloPelicula());
                            } else {
                                Toast.makeText(ChatActivity.this, "Incorrecto", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idPregunta", String.valueOf(quiz.getIdPregunta()));
                params.put("respuesta", respuesta);
                return params;
            }
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void showTrailerDialog(String urlTrailer, String titulo) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Correcto");
        builder.setMessage("¡Felicidades! " + titulo);
        builder.setPositiveButton("Ver tráiler", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(urlTrailer));
                startActivity(intent);
            }
        });
        builder.setNegativeButton("Cerrar", null);
        builder.show();
    }
    private void loadMiembros() {
        String url = "http://192.168.56.1/ApiRest/salas.php?idSala=" + idSala;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            JSONArray miembros = obj.getJSONArray("miembros");
                            String lista = "";
                            for (int i = 0; i < miembros.length(); i++) {
                                JSONObject m = miembros.getJSONObject(i);
                                lista += "• " + m.getString("username") + "\n";
                            }
                            AlertDialog.Builder builder = new AlertDialog.Builder(ChatActivity.this);
                            builder.setTitle("Miembros");
                            builder.setMessage(lista.isEmpty() ? "No hay miembros" : lista);
                            builder.setPositiveButton("Cerrar", null);
                            builder.show();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this,
                                "Error: " + error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void unirseASala() {
        String url = "http://192.168.56.1/ApiRest/salas.php";
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(ChatActivity.this,
                                "Error: " + error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("action", "unirse");
                params.put("idSala", String.valueOf(idSala));
                return params;
            }
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", token);
                return headers;
            }
        };
        requestQueue.add(stringRequest);
    }
    private void startAutoRefresh() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (isRunning) {
                    try {
                        Thread.sleep(2000);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                loadMensajes();
                            }
                        });
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }
    @Override
    protected void onResume() {
        super.onResume();
        isRunning = true;
        startAutoRefresh();
    }
    @Override
    protected void onPause() {
        super.onPause();
        isRunning = false;
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        isRunning = false;
    }
}