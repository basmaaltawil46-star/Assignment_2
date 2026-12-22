package com.example.youtubesearch;
import android.os.AsyncTask;
import android.view.View;

import com.example.youtubesearch.databinding.ActivityMainBinding;

import org.json.JSONObject;
import org.json.JSONArray;
import java.util.ArrayList;
import android.widget.Toast;
public class FetchVideo extends AsyncTask<String, Void, String> {
    ArrayList<Video> videos = new ArrayList<>();
    ActivityMainBinding mainBinding;
    public FetchVideo(ActivityMainBinding mainBinding) {
        this.mainBinding = mainBinding;
    }
    @Override
    protected void onPreExecute() {
        super.onPreExecute();

        mainBinding.progressBar.setVisibility(View.VISIBLE);
    }
    @Override
    protected String doInBackground(String... strings) {

        return NetworkUtils.getVideoInfo(strings[0]);

    }

    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);
        mainBinding.progressBar.setVisibility(View.GONE);
        if (s == null) {
            Toast.makeText(mainBinding.getRoot().getContext(),
                    " API Key error",
                    Toast.LENGTH_SHORT).show();

            return;
        }
        try {

            JSONObject jsonObject = new JSONObject(s);


            JSONArray items = jsonObject.getJSONArray("items");
            if (items.length() == 0) {
                Toast.makeText(mainBinding.getRoot().getContext(),
                        "No videos found",
                        Toast.LENGTH_SHORT).show();
            }

            for (int i = 0; i < items.length(); i++) {

                JSONObject item = items.getJSONObject(i);

                JSONObject snippet = item.getJSONObject("snippet");

                Video video = new Video();

                video.title = snippet.getString("title");
                video.description = snippet.getString("description");
                video.publishTime = snippet.getString("publishedAt");
                video.channelTitle = snippet.getString("channelTitle");

                video.thumbnail = snippet.getJSONObject("thumbnails")
                        .getJSONObject("medium")
                        .getString("url");

                videos.add(video);
            }
            VideoAdapter adapter = new VideoAdapter(videos);
            mainBinding.recyclerView.setAdapter(adapter);
        } catch (Exception e) {
            Toast.makeText(mainBinding.getRoot().getContext(),
                    "Error loading videos",
                    Toast.LENGTH_SHORT).show();
        }
    }
}