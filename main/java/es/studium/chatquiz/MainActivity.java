package es.studium.chatquiz;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;
public class MainActivity extends AppCompatActivity {
    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;
    private Button btnRegister;
    private RequestQueue requestQueue;
    public static final String MyPREFERENCES = "CineChatCredentials";
    public static final String Token = "tokenKey";
    public static final String IdUsuario = "idUsuarioKey";
    public static final String Usuario = "usuarioKey";
    private SharedPreferences sharedpreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        requestQueue = Volley.newRequestQueue(this);
        String tokenGuardado = sharedpreferences.getString(Token, "");
        if (!tokenGuardado.isEmpty()) {
            Intent i = new Intent(MainActivity.this, SalasActivity.class);
            startActivity(i);
            finish();
        }
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
    private void login() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.complete_fields, Toast.LENGTH_SHORT).show();
            return;
        }
        String url = "http://192.168.56.1/ApiRest/auth.php";
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            if (jsonObject.has("token")) {
                                String token = jsonObject.getString("token");
                                int idUsuario = jsonObject.getInt("idUsuario");
                                String username = jsonObject.getString("username");
                                SharedPreferences.Editor editor = sharedpreferences.edit();
                                editor.putString(Token, "Bearer " + token);
                                editor.putInt(IdUsuario, idUsuario);
                                editor.putString(Usuario, username);
                                editor.commit();
                                Toast.makeText(MainActivity.this, getString(R.string.welcome_user) + " " + username, Toast.LENGTH_SHORT).show();
                                Intent i = new Intent(MainActivity.this, SalasActivity.class);
                                startActivity(i);
                                finish();
                            } else if (jsonObject.has("error")) {
                                Toast.makeText(MainActivity.this, jsonObject.getString("error"), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, getString(R.string.error) + " " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("action", "login");
                params.put("email", email);
                params.put("password", password);
                return params;
            }
        };
        requestQueue.add(stringRequest);
    }
}