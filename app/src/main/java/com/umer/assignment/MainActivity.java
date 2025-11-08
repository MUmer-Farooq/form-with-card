package com.umer.assignment;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;
import android.view.View;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    EditText editName, editSubject, editRoll;
    Button btnSubmit, btnSelectImage;
    LinearLayout cardContainer;
    Uri imageUri;

    private static final int PICK_IMAGE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editSubject = findViewById(R.id.editSubject);
        editRoll = findViewById(R.id.editRoll);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        cardContainer = findViewById(R.id.cardContainer);

        btnSelectImage.setOnClickListener(v -> openImageChooser());

        btnSubmit.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String subject = editSubject.getText().toString().trim();
            String roll = editRoll.getText().toString().trim();

            if (name.isEmpty() || subject.isEmpty() || roll.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Inflate new card layout
            View cardView = getLayoutInflater().inflate(R.layout.card_item, null);

            TextView tvName = cardView.findViewById(R.id.tvName);
            TextView tvSubject = cardView.findViewById(R.id.tvSubject);
            TextView tvRoll = cardView.findViewById(R.id.tvRoll);
            ImageView imgProfile = cardView.findViewById(R.id.imgProfile);

            tvName.setText("Name: " + name);
            tvSubject.setText("Subject: " + subject);
            tvRoll.setText("Roll Number: " + roll);

            if (imageUri != null) {
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                    imgProfile.setImageBitmap(bitmap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            cardContainer.addView(cardView);

            editName.setText("");
            editSubject.setText("");
            editRoll.setText("");
            imageUri = null;
        });
    }

    private void openImageChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
        }
    }
}
