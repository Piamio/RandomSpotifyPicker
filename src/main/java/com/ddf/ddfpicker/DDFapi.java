package com.ddf.ddfpicker;

import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/ddf")
public class DDFapi {

  private final SpotifyHandling spotifyHandler;

  @Autowired
  public DDFapi(SpotifyHandling spotifyHandler) {
    this.spotifyHandler = spotifyHandler;
  }

  @GetMapping("/random")
  public Map<String, String> getRandom() throws IOException, InterruptedException {
    spotifyHandler.getAccessToken();
    if(!spotifyHandler.collectAlbums()){
      return Map.of("error", "Failed to collect albums");
    }
    String randomAlbum = spotifyHandler.getAlbumsInstance().getRandomAlbum();
    return Map.of("randomAlbum", randomAlbum);
  }
  
  @GetMapping("/newest")
  public Map<String, String> getNewest() throws IOException, InterruptedException {
    spotifyHandler.getAccessToken();
    if(!spotifyHandler.collectAlbums()){
      return Map.of("error", "Failed to collect albums");
    }
    String newestAlbum = spotifyHandler.getAlbumsInstance().getNewestAlbum();
    return Map.of("newestAlbum", newestAlbum);
  }
}

