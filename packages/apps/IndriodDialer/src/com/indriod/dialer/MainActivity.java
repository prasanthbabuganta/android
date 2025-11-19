package com.indriod.dialer;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;

public class MainActivity extends Activity {
    private static final int REQUEST_PERMISSION = 100;
    private EditText phoneNumberField;
    private Button callButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneNumberField = findViewById(R.id.phone_number);
        callButton = findViewById(R.id.call_button);

        setupDialPad();

        callButton.setOnClickListener(v -> makeCall());
    }

    private void setupDialPad() {
        int[] buttonIds = {
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9,
            R.id.btn_star, R.id.btn_hash
        };

        String[] values = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "#"};

        for (int i = 0; i < buttonIds.length; i++) {
            final String value = values[i];
            findViewById(buttonIds[i]).setOnClickListener(v ->
                phoneNumberField.append(value)
            );
        }

        findViewById(R.id.btn_delete).setOnClickListener(v -> {
            String current = phoneNumberField.getText().toString();
            if (current.length() > 0) {
                phoneNumberField.setText(current.substring(0, current.length() - 1));
            }
        });
    }

    private void makeCall() {
        String phoneNumber = phoneNumberField.getText().toString().trim();
        if (phoneNumber.isEmpty()) {
            Toast.makeText(this, "Enter phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.CALL_PHONE}, REQUEST_PERMISSION);
            return;
        }

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == REQUEST_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                makeCall();
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
