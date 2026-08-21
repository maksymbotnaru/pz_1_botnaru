package com.example.pz_1_botnaru.config;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;

@Configuration
public class GoogleSheetsConfig {

    @Value("${google.credentials.path:src/main/resources/google-credentials.json}")
    private String credentialsPath;

    @Bean
    public Sheets googleSheets() throws IOException, GeneralSecurityException {
        InputStream serviceAccountStream;

        if (credentialsPath.startsWith("classpath:")) {
            String path = credentialsPath.replace("classpath:", "");
            serviceAccountStream = new ClassPathResource(path).getInputStream();
        } else {
            try {
                serviceAccountStream = new ClassPathResource(credentialsPath).getInputStream();
            } catch (IOException e) {
                serviceAccountStream = new FileInputStream(credentialsPath);
            }
        }

        GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccountStream)
                .createScoped(Collections.singletonList(SheetsScopes.SPREADSHEETS_READONLY));

        return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
        )
                .setApplicationName("Student Absence Tracker")
                .build();
    }
}