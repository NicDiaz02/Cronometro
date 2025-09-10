package co.edu.unipiloto.cronometro;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private int seconds = 0;
    private boolean running;
    private Handler handler = new Handler();

    private ArrayList<Integer> lapTimes = new ArrayList<>();
    private int lastLapTime = 0;

    private TextView timeView;
    private TextView lapResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timeView = findViewById(R.id.time_view);
        lapResults = findViewById(R.id.lap_results);

        Button startButton = findViewById(R.id.start_button);
        Button stopButton = findViewById(R.id.stop_button);
        Button lapButton = findViewById(R.id.lap_button);
        Button resetButton = findViewById(R.id.reset_button);

        startButton.setOnClickListener(v -> running = true);
        stopButton.setOnClickListener(v -> running = false);
        lapButton.setOnClickListener(v -> marcarVuelta());
        resetButton.setOnClickListener(v -> resetCronometro());

        runTimer();
    }

    private void runTimer() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                int minutes = seconds / 60;
                int secs = seconds % 60;
                String time = String.format("%02d:%02d", minutes, secs);
                timeView.setText(time);

                if (running) {
                    seconds++;
                }

                handler.postDelayed(this, 1000);
            }
        });
    }

    private void marcarVuelta() {
        if (lapTimes.size() < 5 && running) {
            int lapTime = seconds - lastLapTime;
            lapTimes.add(lapTime);
            lastLapTime = seconds;

            StringBuilder result = new StringBuilder("Vueltas:\n");
            for (int i = 0; i < lapTimes.size(); i++) {
                int lap = lapTimes.get(i);
                int min = lap / 60;
                int sec = lap % 60;
                result.append("Vuelta ").append(i + 1)
                        .append(": ")
                        .append(String.format("%02d:%02d", min, sec))
                        .append("\n");
            }
            lapResults.setText(result.toString());

            if (lapTimes.size() == 5) {
                running = false; // detener cronómetro al completar 5 vueltas
            }
        }
    }

    private void resetCronometro() {
        running = false;
        seconds = 0;
        lastLapTime = 0;
        lapTimes.clear();

        timeView.setText("00:00");
        lapResults.setText("Vueltas:");
    }
}
