package com.halil.ozel.dovizapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Loads the rates on a background thread and keeps them when the screen is rotated. */
public class RatesViewModel extends ViewModel {

    /** What the screen shows. After a failed refresh the last rates stay. */
    public record State(List<ExchangeRate> rates, boolean loading, boolean failed) {
    }

    private final RateService service = new RateService();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final MutableLiveData<State> state = new MutableLiveData<>(new State(List.of(), false, false));

    public RatesViewModel() {
        refresh();
    }

    public LiveData<State> getState() {
        return state;
    }

    /** Call it from the main thread. A tap while the rates are loading does nothing. */
    public void refresh() {
        State current = state.getValue();
        if (current == null || current.loading()) {
            return;
        }
        state.setValue(new State(current.rates(), true, false));
        executor.execute(() -> {
            try {
                state.postValue(new State(service.latest(), false, false));
            } catch (IOException e) {
                state.postValue(new State(current.rates(), false, true));
            }
        });
    }

    @Override
    protected void onCleared() {
        executor.shutdownNow();
    }
}
