package com.example.kutira_kone.upload;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.example.kutira_kone.R;
import com.example.kutira_kone.models.FabricScrap;
import java.util.UUID;

public class UploadScrapActivity extends AppCompatActivity {

    Uri selectedImageUri = null;
    ImageView ivPreview;
    FirebaseFirestore db;
    FirebaseStorage storage;

    ActivityResultLauncher<String> imagePicker =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    ivPreview.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_scrap);

        db      = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        ivPreview              = findViewById(R.id.iv_preview);
        Button btnPickImage    = findViewById(R.id.btn_pick_image);
        EditText etDescription = findViewById(R.id.et_description);
        EditText etSize        = findViewById(R.id.et_size);
        EditText etColor       = findViewById(R.id.et_color);
        Spinner spMaterial     = findViewById(R.id.sp_material);
        Spinner spType         = findViewById(R.id.sp_listing_type);
        EditText etPrice       = findViewById(R.id.et_price);
        Button btnUpload       = findViewById(R.id.btn_upload);

        String[] materials = {"Silk", "Cotton", "Wool", "Synthetic", "Jute", "Linen"};
        String[] types     = {"Swap", "Sell", "Free"};
        spMaterial.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, materials));
        spType.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, types));

        btnPickImage.setOnClickListener(v -> imagePicker.launch("image/*"));

        btnUpload.setOnClickListener(v -> {
            if (selectedImageUri == null) {
                Toast.makeText(this, "Please select a photo", Toast.LENGTH_SHORT).show();
                return;
            }

            String desc     = etDescription.getText().toString().trim();
            String sizeStr  = etSize.getText().toString().trim();
            String color    = etColor.getText().toString().trim();
            String material = spMaterial.getSelectedItem().toString();
            String listType = spType.getSelectedItem().toString().toLowerCase();
            String priceStr = etPrice.getText().toString().trim();

            if (desc.isEmpty() || sizeStr.isEmpty() || color.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double size  = Double.parseDouble(sizeStr);
            double price = priceStr.isEmpty() ? 0 : Double.parseDouble(priceStr);
            String uid   = FirebaseAuth.getInstance().getCurrentUser().getUid();

            // Upload image to Firebase Storage
            String imageRef = "scraps/" + UUID.randomUUID().toString() + ".jpg";
            StorageReference ref = storage.getReference(imageRef);
            btnUpload.setEnabled(false);
            btnUpload.setText("Uploading...");

            ref.putFile(selectedImageUri)
                    .addOnSuccessListener(taskSnapshot ->
                            ref.getDownloadUrl().addOnSuccessListener(downloadUri -> {
                                FabricScrap scrap = new FabricScrap(
                                        uid, "My Shop", "My Shop", "My Village",
                                        material, color, size, desc,
                                        downloadUri.toString(), listType, price,
                                        0.0, 0.0  // location - can be fetched via GPS
                                );
                                db.collection("fabric_scraps").add(scrap)
                                        .addOnSuccessListener(docRef -> {
                                            Toast.makeText(this, "Scrap uploaded!", Toast.LENGTH_SHORT).show();
                                            finish();
                                        });
                            }))
                    .addOnFailureListener(e -> {
                        btnUpload.setEnabled(true);
                        btnUpload.setText("Upload");
                        Toast.makeText(this, "Upload failed: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    });
        });
    }
}
