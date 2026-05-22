package com.example.kutira_kone.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.kutira_kone.MainActivity;
import com.example.kutira_kone.R;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        db    = FirebaseFirestore.getInstance();

        EditText etName     = findViewById(R.id.et_name);
        EditText etShop     = findViewById(R.id.et_shop);
        EditText etVillage  = findViewById(R.id.et_village);
        EditText etEmail    = findViewById(R.id.et_email);
        EditText etPassword = findViewById(R.id.et_password);
        Button   btnReg     = findViewById(R.id.btn_register);

        btnReg.setOnClickListener(v -> {
            String name    = etName.getText().toString().trim();
            String shop    = etShop.getText().toString().trim();
            String village = etVillage.getText().toString().trim();
            String email   = etEmail.getText().toString().trim();
            String pass    = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if(pass.length() < 6){
                Toast.makeText(this,
                        "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, pass)
                    .addOnSuccessListener(result -> {
                        String uid = result.getUser().getUid();
                        Map<String, Object> user = new HashMap<>();
                        user.put("name", name);
                        user.put("shopName", shop);
                        user.put("village", village);
                        user.put("email", email);
                        user.put("scrapsListed", 0);
                        user.put("swapsCompleted", 0);

                        db.collection("users").document(uid).set(user) .addOnSuccessListener(unused -> {
                                    startActivity(new Intent(this, MainActivity.class));
                                    finish();
                                });
                    })
                    .addOnFailureListener(e -> {

                        e.printStackTrace();

                        Toast.makeText(this,
                                "Registration Failed:\n" + e.getMessage(),
                                Toast.LENGTH_LONG).show();

                    });
        });
    }
}