package com.pg.actividad;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

// Importar librerías de video
import android.net.Uri;
import android.widget.MediaController;
import android.widget.VideoView;

//Importo librerías de Video web
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import android.view.View;
import android.media.MediaPlayer;




public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configuración del VideoView para reproducir un video local
        VideoView videoView = findViewById(R.id.videoView);
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.trailer;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);

        // Agregar controles de reproducción al VideoView
        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        videoView.start();


        // Configuración del WebView para cargar un video de YouTube
        WebView webView = findViewById(R.id.webView);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        String videoUrl = "https://www.youtube.com/watch?v=Y-U1calv6X8&list=RDY-U1calv6X8&start_radio=1";
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(videoUrl);

        //Configura el botón para reproducir un sonido cuando se presiona
        findViewById(R.id.reproducir).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MediaPlayer mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.sonido);
                mediaPlayer.start();

                // Listener para liberar los recursos del MediaPlayer cuando el sonido termina
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        mp.release();
                    }
                });
            }
        });


    }
}
