package com.halil.ozel.dovizapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Comparator;
import java.util.Currency;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private LinearLayout ratesView;
    private TextView dateView;
    private View errorView;
    private View progressView;
    private View refreshButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });

        ratesView = findViewById(R.id.rates);
        dateView = findViewById(R.id.date);
        errorView = findViewById(R.id.error);
        progressView = findViewById(R.id.progress);
        refreshButton = findViewById(R.id.refresh);

        RatesViewModel viewModel = new ViewModelProvider(this).get(RatesViewModel.class);
        refreshButton.setOnClickListener(button -> viewModel.refresh());
        viewModel.getState().observe(this, this::show);
    }

    private void show(RatesViewModel.State state) {
        progressView.setVisibility(state.loading() ? View.VISIBLE : View.INVISIBLE);
        errorView.setVisibility(state.failed() ? View.VISIBLE : View.GONE);
        refreshButton.setEnabled(!state.loading());
        showRates(state.rates());
    }

    private void showRates(List<ExchangeRate> rates) {
        ratesView.removeAllViews();
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMinimumFractionDigits(4);
        format.setMaximumFractionDigits(4);
        for (ExchangeRate rate : rates) {
            View row = LayoutInflater.from(this).inflate(R.layout.item_rate, ratesView, false);
            ((TextView) row.findViewById(R.id.code)).setText(rate.currency());
            ((TextView) row.findViewById(R.id.name)).setText(Currency.getInstance(rate.currency()).getDisplayName());
            ((TextView) row.findViewById(R.id.value)).setText(format.format(rate.value()));
            ratesView.addView(row);
        }
        rates.stream().map(ExchangeRate::date).max(Comparator.naturalOrder()).ifPresent(this::showDate);
    }

    private void showDate(LocalDate date) {
        dateView.setText(getString(R.string.rates_date, date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG))));
    }
}
