
package com.example.notesbackupapp;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.Data;

import java.io.FileOutputStream;

public class BackupWorker extends Worker {

    public BackupWorker(
            @NonNull Context context,
            @NonNull WorkerParameters params) {

        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {

        String notes = getInputData()
                .getString("notes");

        try {
            FileOutputStream file =
                    getApplicationContext().openFileOutput(
                            "backup.txt",
                            Context.MODE_PRIVATE
                    );

            file.write(notes.getBytes());
            file.close();

            return Result.success();

        } catch (Exception e) {

            return Result.retry();
        }
    }
}