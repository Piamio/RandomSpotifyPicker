package com.ddf.ddfpicker.data.models;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;


public class DDFAlbums {
    private ArrayList<DDFAlbum> albums;
    private ArrayList<DDFAlbum> sanitizedAlbums;

    public DDFAlbums() {
        albums = new ArrayList<>();
        sanitizedAlbums = new ArrayList<>();
    }

    public void addAlbum(DDFAlbum album) {
        albums.add(album);
    }

    public ArrayList<DDFAlbum> getAlbums() {
        return albums;
    }

    public void sanitizeAlbums(){
        sanitizedAlbums = new ArrayList<>();
        for (DDFAlbum album : albums) {
            if (!album.isUnwanted()) {
                sanitizedAlbums.add(album);
            }
        }
    }

    public ArrayList<DDFAlbum> getSanitizedAlbums(){
        return sanitizedAlbums;
    }

    public void addAlbumBatch(JSONArray albumBatch){
        for(int i = 0; i < albumBatch.length(); i++){
            JSONObject albumJson = albumBatch.getJSONObject(i); 
            this.addAlbum(new DDFAlbum(albumJson.getString("id"), 
                                        albumJson.getString("name"), 
                                        albumJson.getString("release_date"), 
                                        albumJson.getString("uri"))); 
        }
    
    }

    public void clearAlbums(){
        albums.clear();
        sanitizedAlbums.clear();
    }

    public boolean hasAlbums() {
        return !albums.isEmpty();
    }

    public String getRandomAlbum(){
        if (sanitizedAlbums.isEmpty()) {
            return "No Albums Available";
        }
        int randomIndex = (int) (Math.random() * sanitizedAlbums.size());
        return sanitizedAlbums.get(randomIndex).getUri();
    }

    public String getNewestAlbum(){
        return sanitizedAlbums.get(0).getUri();
    }
}
