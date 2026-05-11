package com.example.androidportfolio.ui.Doodle;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androidportfolio.databinding.FragmentDoodleBinding;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.slider.Slider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;


public class DoodleFragment extends Fragment implements SensorEventListener {
    private FragmentDoodleBinding binding;

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private long lastShakeTime = 0;
    private static final int SHAKE_THRESHOLD = 20;
    private static final int SHAKE_TIME_THRESHOLD = 500;
    private String rStr = "0", gStr = "0", bStr = "0";
    private int rVal = 0, gVal = 0, bVal = 0;
    private Slider sRed, sBlue, sGreen;
    private Button btnErase, btnColor_Size, btnSave;
    private EditText etBrush_Size;
    private DrawingView dView;
    private View colorView;
    private TextView tvColorVal;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDoodleBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        sRed = binding.sRed; sBlue = binding.sBlue; sGreen = binding.sGreen;
        btnErase = binding.btnErase; btnColor_Size = binding.btnColorSize;
        etBrush_Size = binding.etBrushSize; dView = binding.drawView;
        colorView = binding.colorView; tvColorVal = binding.tvColorValue;
        btnSave = binding.btnSaveG;

        sensorManager = (SensorManager) getContext().getSystemService(Context.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        btnErase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dView.repaint(Color.parseColor("#FFFFFF"));
                if(!etBrush_Size.getText().toString().equals("")){dView.resize(Integer.parseInt(String.valueOf(etBrush_Size.getText())));}
            }
        });

        btnColor_Size.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int red = Math.round(sRed.getValue());
                int green = Math.round(sGreen.getValue());
                int blue = Math.round(sBlue.getValue());

                String hexCode = String.format("#%02X%02X%02X", red, green, blue);
                int color = Color.rgb(red, green, blue);
                dView.repaint(color); // Or dView.repaint(color);
                if(!etBrush_Size.getText().toString().equals("")){
                    dView.resize(Integer.parseInt(String.valueOf(etBrush_Size.getText())));
                }
            }
        });
        sRed.addOnChangeListener(new Slider.OnChangeListener() {
            @Override
            public void onValueChange(@NonNull Slider slider, float v, boolean b) {
                rStr = String.valueOf((int) v);
                rVal = (int) v;
            }
        });

        sGreen.addOnChangeListener(new Slider.OnChangeListener() {
            @Override
            public void onValueChange(@NonNull Slider slider, float v, boolean b) {
                gStr = String.valueOf((int) v);
                gVal = (int) v;
            }
        });

        sBlue.addOnChangeListener(new Slider.OnChangeListener() {
            @Override
            public void onValueChange(@NonNull Slider slider, float v, boolean b) {
                bStr = String.valueOf((int) v);
                bVal = (int) v;
            }
        });

        Slider.OnChangeListener listener = (slider, value, fromUser) -> updateColor();

        sRed.addOnChangeListener(listener);
        sGreen.addOnChangeListener(listener);
        sBlue.addOnChangeListener(listener);

        // Initial color update
        updateColor();

        btnSave.setOnClickListener(v -> saveDrawing());

        return root;
    }
    private void updateColor() {
        // Get current values from all sliders
        int red = (int) sRed.getValue();
        int green = (int) sGreen.getValue();
        int blue = (int) sBlue.getValue();

        // Create color using Color.rgb and set to view background
        int color = Color.rgb(red, green, blue);
        colorView.setBackgroundColor(color);
        tvColorVal.setText(String.format("RGB: %s %s %s ", red, green, blue));
    }
    ///////////////////////// Braeden Boyle's code ///////////////////////////////////////
    @Override
    public void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            double acceleration = Math.sqrt(x * x + y * y + z * z);
            long currentTime = System.currentTimeMillis();

            if (acceleration > SHAKE_THRESHOLD && (currentTime - lastShakeTime) > SHAKE_TIME_THRESHOLD) {
                lastShakeTime = currentTime;
                dView.clear();
                Toast.makeText(getContext(), "Canvas cleared!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    private void saveDrawing() {
        // For Android Q+, scoped storage doesn't require WRITE_EXTERNAL_STORAGE
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                return;
            }
        }

        // Get the bitmap from the drawing canvas
        Bitmap bitmap = dView.getBitmap();

        if (bitmap == null) {
            Toast.makeText(getContext(), "No drawing to save", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                saveToGalleryQ(bitmap);
            } else {
                saveToGalleryLegacy(bitmap);
            }
            Toast.makeText(getContext(), "Drawing saved!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error saving drawing: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.Q)
    private void saveToGalleryQ(Bitmap bitmap) throws Exception {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, "doodle_" + System.currentTimeMillis() + ".jpg");
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
        values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES);

        android.net.Uri imageUri = getContext().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (imageUri == null) {
            throw new Exception("Failed to create image URI in MediaStore");
        }

        OutputStream outputStream = getContext().getContentResolver().openOutputStream(imageUri);

        if (outputStream == null) {
            throw new Exception("Failed to open output stream for image");
        }

        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
        } finally {
            outputStream.close();
        }
    }

    private void saveToGalleryLegacy(Bitmap bitmap) throws Exception {
        File picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        File file = new File(picturesDir, "doodle_" + System.currentTimeMillis() + ".jpg");

        try (FileOutputStream fos = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
        }
    }
    //////////////////////////////// end /////////////////////////////////////////

}