package com.halil.ozel.dovizapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;

public class RateServiceTest {
    private final MockWebServer server = new MockWebServer();
    private RateService service;

    @Before
    public void start() throws IOException {
        server.start();
        service = new RateService("http://localhost:" + server.getPort());
    }

    @After
    public void stop() {
        server.close();
    }

    private void answer(int code, String body) {
        server.enqueue(new MockResponse.Builder().code(code).body(body).build());
    }

    @Test
    public void readsTheRatesInTheOrderOfTheScreen() throws Exception {
        answer(200, """
                [{"date":"2024-01-15","base":"EUR","quote":"TRY","rate":32.9},
                 {"date":"2024-01-15","base":"EUR","quote":"EUR","rate":1},
                 {"date":"2024-01-14","base":"EUR","quote":"USD","rate":1.0945}]""");

        List<ExchangeRate> rates = service.latest();

        assertEquals(List.of(
                new ExchangeRate("USD", 1.0945, LocalDate.of(2024, 1, 14)),
                new ExchangeRate("TRY", 32.9, LocalDate.of(2024, 1, 15))), rates);
        assertEquals("/v2/rates?base=EUR&quotes=USD,GBP,CAD,KWD,TRY", server.takeRequest().getTarget());
    }

    @Test
    public void anErrorOfTheServerIsAnIOException() {
        answer(503, "[]");
        assertThrows(IOException.class, service::latest);
    }

    @Test
    public void anAnswerWithoutRatesIsAnIOException() {
        answer(200, "[]");
        assertThrows(IOException.class, service::latest);
        answer(200, "<html>Sign in to the Wi-Fi</html>");
        assertThrows(IOException.class, service::latest);
    }
}
