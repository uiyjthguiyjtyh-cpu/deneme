package com.example.sadecebiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.util.concurrent.Executor;

public class GirisActivity extends AppCompatActivity {

    private Button buttonQrTarayici, buttonGiris;
    private ActivityResultLauncher<ScanOptions> barcodeLauncher;
    private boolean eslestiMi = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_giris);

        buttonQrTarayici = findViewById(R.id.button_qr_tarayici);
        buttonGiris = findViewById(R.id.button_giris);

        barcodeLauncher = registerForActivityResult(new ScanContract(), result -> {
            if (result.getContents() != null) {
                String qrVerisi = result.getContents();
                if (qrVerisi.equals("SIFRELE123")) {
                    Toast.makeText(this, "Eşleşme başarılı!", Toast.LENGTH_SHORT).show();
                    eslestiMi = true;
                } else {
                    Toast.makeText(this, "Geçersiz QR kodu!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonQrTarayici.setOnClickListener(v -> tarayiciAc());
        buttonGiris.setOnClickListener(v -> {
            if (eslestiMi) {
                biyometrikGiris();
            } else {
                Toast.makeText(this, "Önce eşleşmelisiniz!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void tarayiciAc() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("QR Kodu Okutun");
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);
        barcodeLauncher.launch(options);
    }

    private void biyometrikGiris() {
        Executor executor = ContextCompat.getMainExecutor(this);

        BiometricPrompt biometricPrompt = new BiometricPrompt(this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                startActivity(new Intent(GirisActivity.this, AnaActivity.class));
                finish();
            }

            @Override
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
                Toast.makeText(GirisActivity.this, "Giriş iptal edildi", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                Toast.makeText(GirisActivity.this, "Kimlik doğrulama başarısız", Toast.LENGTH_SHORT).show();
            }
        });

        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Aşk Kutusu")
                .setSubtitle("Güvenli giriş için parmak izinizi kullanın")
                .setNegativeButtonText("İptal")
                .build();

        biometricPrompt.authenticate(promptInfo);
    }
}
