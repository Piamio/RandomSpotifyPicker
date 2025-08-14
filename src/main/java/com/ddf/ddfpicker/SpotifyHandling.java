package com.ddf.ddfpicker;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

import com.ddf.ddfpicker.data.SpotifyProps;
import com.ddf.ddfpicker.data.models.DDFAlbums;

import java.net.URI;
import java.net.http.HttpClient;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

@Component
public class SpotifyHandling {
    private String accessToken;
    private final SpotifyProps spotifyProps;
    private HttpClient client;
    private long lastTimeRequested;
    private long retrieveBlockInterval= 3600000;
    private DDFAlbums ddfAlbums;

    private static String artistId = "3meJIgRw7YleJrmbpbJK6S";

    private String formData;

    @Autowired
    public SpotifyHandling(SpotifyProps spotifyProps) {
        this.spotifyProps = spotifyProps;
        this.client = HttpClient.newHttpClient();
        this.ddfAlbums = new DDFAlbums();
        this.formData = "grant_type=client_credentials" +
                        "&client_id=" + spotifyProps.clientId() +
                        "&client_secret=" + spotifyProps.clientSecret();
    }

    public void getAccessToken() throws IOException, InterruptedException{
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://accounts.spotify.com/api/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(formData))
                .build();
        
        HttpResponse<String> response = this.client.send(request, HttpResponse.BodyHandlers.ofString());
        if(response.statusCode() == 200){
            JSONObject obj = new JSONObject(response.body());
            this.accessToken = obj.getString("access_token");
        } else {
            System.out.println("Failed to retrieve access token");
        }
    }

    public boolean collectAlbums() throws IOException, InterruptedException {
        if (lastTimeRequested + retrieveBlockInterval > System.currentTimeMillis() && this.ddfAlbums.hasAlbums()) {
            return true;
        }

        String next = "https://api.spotify.com/v1/artists/" + SpotifyHandling.artistId + "/albums?include_groups=album&market=DE&limit=50";

        if (this.accessToken == null) {
            getAccessToken();
        }

        while(next != null){
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(next))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        HttpResponse<String> response = this.client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            JSONObject obj = new JSONObject(response.body());
            ddfAlbums.addAlbumBatch(obj.getJSONArray("items"));

            next = obj.isNull("next") ? null : obj.getString("next");
        } else {
            System.out.println("Failed to retrieve albums");
        }
        }
        ddfAlbums.sanitizeAlbums();
        lastTimeRequested = System.currentTimeMillis();
        return true;
    }

    public String getAccessTokenValue() {
        return accessToken;
    }

    public DDFAlbums getAlbumsInstance(){
        return ddfAlbums;
    }

}
