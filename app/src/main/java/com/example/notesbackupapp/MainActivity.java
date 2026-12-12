
package com.example.notesbackupapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;

public class MainActivity extends AppCompatActivity {

    EditText notesInput;
    Button backupButton;
    TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notesInput = findViewById(R.id.notesInput);
        backupButton = findViewById(R.id.backupButton);
        statusText = findViewById(R.id.statusText);

        backupButton.setOnClickListener(v -> {

            String notes = notesInput.getText().toString();

            Data inputData = new Data.Builder()
                    .putString("notes", notes)
                    .build();

            OneTimeWorkRequest backupRequest =
                    new OneTimeWorkRequest.Builder(
                            BackupWorker.class)
                            .setInputData(inputData)
                            .build();

            WorkManager workManager =
                    WorkManager.getInstance(this);

            workManager.enqueue(backupRequest);

            workManager.getWorkInfoByIdLiveData(
                    backupRequest.getId()
            ).observe(this, workInfo -> {

                if (workInfo != null) {

                    statusText.setText(
                            "Backup Status: " +
                                    workInfo.getState().name()
                    );
                }
            });
        });
    }
}