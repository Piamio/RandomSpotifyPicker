package com.ddf.ddfpicker.data;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spotify")
public record SpotifyProps(String clientId, String clientSecret) {}

