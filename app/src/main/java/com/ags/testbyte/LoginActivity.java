package com.ags.testbyte;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ags.testbyte.exception.ValidacionLoginException;

/**
 * Activity de login de la aplicación
 * @author Alex Godínez
 */
public class LoginActivity extends AppCompatActivity {

    private EditText edtxUsuario;
    private EditText edtxPass;
    private Button btnLogin;
    private TextView msjLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        edtxUsuario = findViewById(R.id.usuario);
        edtxPass = findViewById(R.id.contrasena);
        btnLogin = findViewById(R.id.login_btn);
        msjLogin = findViewById(R.id.msj_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (edtxUsuario.getText().toString().isEmpty() && edtxPass.getText().toString().isEmpty())
                        throw new ValidacionLoginException("Tiene que ingresar usuario y password");
                    if (edtxUsuario.getText().toString().isEmpty())
                        throw new ValidacionLoginException("El usuario no puede estar en blanco");
                    if (edtxPass.getText().toString().isEmpty())
                        throw new ValidacionLoginException("El password no puede estar en blanco");
                    if (edtxUsuario.getText().toString().length()<8)
                        throw new ValidacionLoginException("El usuario no debe ser menor a 8 caracteres");
                    if (edtxPass.getText().toString().length()<6)
                        throw new ValidacionLoginException("El password no debe ser menor a 6 caracteres");

                    msjLogin.setText("");
                    Intent intent = new Intent(getApplicationContext(), StatementActivity.class);
                    intent.putExtra("usuario", edtxUsuario.getText().toString());
                    startActivity(intent);
                } catch (ValidacionLoginException e) {
                    msjLogin.setText(e.getMessage());
                }
            }
        });
    }
}