package com.indriod.files;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends Activity {
    private static final int REQUEST_PERMISSION = 100;
    private RecyclerView recyclerView;
    private FileAdapter adapter;
    private TextView pathTextView;
    private File currentDirectory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.file_list);
        pathTextView = findViewById(R.id.current_path);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        if (checkPermissions()) {
            initializeFileManager();
        } else {
            requestPermissions();
        }
    }

    private boolean checkPermissions() {
        return ActivityCompat.checkSelfPermission(this,
            Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermissions() {
        ActivityCompat.requestPermissions(this,
            new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE},
            REQUEST_PERMISSION);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == REQUEST_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                initializeFileManager();
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }

    private void initializeFileManager() {
        currentDirectory = Environment.getExternalStorageDirectory();
        loadFiles(currentDirectory);
    }

    private void loadFiles(File directory) {
        currentDirectory = directory;
        pathTextView.setText(directory.getAbsolutePath());

        List<File> files = new ArrayList<>();
        File[] fileArray = directory.listFiles();

        if (fileArray != null) {
            Arrays.sort(fileArray, (f1, f2) -> {
                if (f1.isDirectory() && !f2.isDirectory()) return -1;
                if (!f1.isDirectory() && f2.isDirectory()) return 1;
                return f1.getName().compareToIgnoreCase(f2.getName());
            });
            files.addAll(Arrays.asList(fileArray));
        }

        adapter = new FileAdapter(this, files, this::onFileClick);
        recyclerView.setAdapter(adapter);
    }

    private void onFileClick(File file) {
        if (file.isDirectory()) {
            loadFiles(file);
        } else {
            Toast.makeText(this, "File: " + file.getName(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        if (currentDirectory != null && currentDirectory.getParentFile() != null) {
            loadFiles(currentDirectory.getParentFile());
        } else {
            super.onBackPressed();
        }
    }
}
