package com.ddf.ddfpicker;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.ddf.ddfpicker.data.SpotifyProps;

@EnableConfigurationProperties(SpotifyProps.class)
@SpringBootApplication
public class DdfpickerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DdfpickerApplication.class, args);
	}

}
