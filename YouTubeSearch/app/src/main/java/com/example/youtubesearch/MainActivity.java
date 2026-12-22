package com.example.youtubesearch;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.youtubesearch.databinding.ActivityMainBinding;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.content.Context;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        mainBinding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        mainBinding.btnSearch.setOnClickListener(v -> {

            String query = mainBinding.etSearch.getText().toString();

            ConnectivityManager connMgr = (ConnectivityManager)
                    getSystemService(Context.CONNECTIVITY_SERVICE);

            NetworkInfo networkInfo = connMgr.getActiveNetworkInfo();

            if (query.isEmpty()) {
                Toast.makeText(this, "Enter video name",
                        Toast.LENGTH_SHORT).show();
            } else if (networkInfo != null && networkInfo.isConnected()) {

                new FetchVideo(mainBinding).execute(query);

            } else {

                Toast.makeText(this, "No internet connection",
                        Toast.LENGTH_SHORT).show();
            }

        });
    }
}