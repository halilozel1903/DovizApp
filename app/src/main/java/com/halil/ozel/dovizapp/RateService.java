package com.halil.ozel.dovizapp;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Reads the rates from Frankfurter, a free service that needs no key. Blocks, so call it from a background thread. */
public class RateService {
    static final String FRANKFURTER = "https://api.frankfurter.dev";
    static final List<String> CURRENCIES = List.of("USD", "GBP", "CAD", "KWD", "TRY");
    private static final int TIMEOUT_MS = 10_000;

    private final String baseUrl;

    public RateService() {
        this(FRANKFURTER);
    }

    RateService(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public List<ExchangeRate> latest() throws IOException {
        URL url = new URL(baseUrl + "/v2/rates?base=EUR&quotes=" + String.join(",", CURRENCIES));
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(TIMEOUT_MS);
        connection.setReadTimeout(TIMEOUT_MS);
        try {
            if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new IOException("The server answered " + connection.getResponseCode());
            }
            try (InputStream stream = connection.getInputStream()) {
                return parse(readText(stream));
            }
        } catch (JSONException e) {
            throw new IOException("The answer is not a list of rates", e);
        } finally {
            connection.disconnect();
        }
    }

    /** Returns the rates in the order of {@link #CURRENCIES}, whatever the order of the answer. */
    static List<ExchangeRate> parse(String json) throws JSONException {
        JSONArray array = new JSONArray(json);
        List<ExchangeRate> rates = new ArrayList<>();
        for (String currency : CURRENCIES) {
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.getJSONObject(i);
                if (currency.equals(item.getString("quote"))) {
                    rates.add(new ExchangeRate(currency, item.getDouble("rate"), LocalDate.parse(item.getString("date"))));
                }
            }
        }
        if (rates.isEmpty()) {
            throw new JSONException("No rates in the answer");
        }
        return rates;
    }

    private static String readText(InputStream stream) throws IOException {
        ByteArrayOutputStream text = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int count;
        while ((count = stream.read(buffer)) != -1) {
            text.write(buffer, 0, count);
        }
        return new String(text.toByteArray(), StandardCharsets.UTF_8);
    }
}
