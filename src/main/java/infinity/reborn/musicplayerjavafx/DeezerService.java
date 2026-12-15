package infinity.reborn.musicplayerjavafx;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class DeezerService {
    // The RapidAPI key is read from the RAPIDAPI_KEY environment variable, never stored in the code
    private static final String API_KEY = System.getenv("RAPIDAPI_KEY");
    private final OkHttpClient client = new OkHttpClient();

    private static void requireApiKey() throws IOException {
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IOException("RAPIDAPI_KEY environment variable is not set");
        }
    }

    public String getDeezerInfo() throws IOException {
        requireApiKey();
        Request request = new Request.Builder()
                .url("https://deezerdevs-deezer.p.rapidapi.com/infos")
                .get()
                .addHeader("X-RapidAPI-Key", API_KEY)
                .addHeader("X-RapidAPI-Host", "deezerdevs-deezer.p.rapidapi.com")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            return response.body().string();
        }
    }

    public String searchTracks(String query) throws IOException {
        requireApiKey();
        Request request = new Request.Builder()
                .url("https://deezerdevs-deezer.p.rapidapi.com/search?q=" + URLEncoder.encode(query, StandardCharsets.UTF_8))
                .get()
                .addHeader("X-RapidAPI-Key", API_KEY)
                .addHeader("X-RapidAPI-Host", "deezerdevs-deezer.p.rapidapi.com")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            return response.body().string();
        }
    }
}
