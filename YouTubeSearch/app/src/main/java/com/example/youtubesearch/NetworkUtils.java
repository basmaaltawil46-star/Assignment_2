package com.example.youtubesearch;
import android.net.Uri;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class NetworkUtils {

    static String getVideoInfo(String query) {

        String videoJSONString = "";

        try {

            Uri uri = Uri.parse("https://www.googleapis.com/youtube/v3/search")
                    .buildUpon()
                    .appendQueryParameter("part", "snippet")
                    .appendQueryParameter("type", "video")
                    .appendQueryParameter("q", query)
                    .appendQueryParameter("maxResults", "10")
                    .appendQueryParameter("key", "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY ")
                    .build();

            URL url = new URL(uri.toString());

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.connect();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            String line;

            while ((line = reader.readLine()) != null) {
                videoJSONString = videoJSONString + line;
            }

            reader.close();
            connection.disconnect();

        } catch (Exception e) {
            return null;
        }

        return videoJSONString;
    }
}
