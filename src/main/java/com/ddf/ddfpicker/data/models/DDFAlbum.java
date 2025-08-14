package com.ddf.ddfpicker.data.models;

public class DDFAlbum {
    private String id;
    private String name;
    private String releaseDate;
    private String uri;
    private boolean unwanted;
    private String unwantedRegex = ".*liest... .*";

    public DDFAlbum(String id, String name, String releaseDate, String uri) {
        this.id = id;
        this.name = name;
        this.releaseDate = releaseDate;
        this.uri = uri;
        this.unwanted = this.name.matches(this.unwantedRegex);
    }

    public boolean isUnwanted() {
        return unwanted;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public String getUri() {
        return uri;
    }

}
