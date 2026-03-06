import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.*;

public class WeatherApp extends JFrame {

    DefaultTableModel tableModel;
    JLabel seqTimeLabel, parTimeLabel;

    String[][] cities = {
            {"Kathmandu", "27.7172", "85.3240"},
            {"Pokhara", "28.2096", "83.9856"},
            {"Biratnagar", "26.4525", "87.2718"},
            {"Nepalgunj", "28.0500", "81.6167"},
            {"Dharan", "26.8140", "87.2790"}
    };

    public WeatherApp() {
        setTitle("Multithreaded Weather Data Collector");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton fetchBtn = new JButton("Fetch Weather");
        fetchBtn.addActionListener(e -> fetchWeather());

        tableModel = new DefaultTableModel(
                new String[]{"City", "Temperature (°C)", "Wind Speed (km/h)"}, 0);

        JTable table = new JTable(tableModel);

        seqTimeLabel = new JLabel("Sequential Time: ");
        parTimeLabel = new JLabel("Parallel Time: ");

        JPanel topPanel = new JPanel();
        topPanel.add(fetchBtn);

        JPanel bottomPanel = new JPanel(new GridLayout(2,1));
        bottomPanel.add(seqTimeLabel);
        bottomPanel.add(parTimeLabel);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void fetchWeather() {
        tableModel.setRowCount(0);

        // Sequential Fetch
        long startSeq = System.currentTimeMillis();
        for (String[] city : cities) {
            String result = getWeather(city[1], city[2]);
            tableModel.addRow(new String[]{city[0], result.split(",")[0], result.split(",")[1]});
        }
        long endSeq = System.currentTimeMillis();
        seqTimeLabel.setText("Sequential Time: " + (endSeq - startSeq) + " ms");

        tableModel.setRowCount(0);

        // Parallel Fetch
        ExecutorService executor = Executors.newFixedThreadPool(5);
        long startPar = System.currentTimeMillis();

        for (String[] city : cities) {
            executor.submit(() -> {
                String result = getWeather(city[1], city[2]);
                SwingUtilities.invokeLater(() -> {
                    tableModel.addRow(new String[]{city[0], result.split(",")[0], result.split(",")[1]});
                });
            });
        }

        executor.shutdown();
        new Thread(() -> {
            try {
                executor.awaitTermination(10, TimeUnit.SECONDS);
                long endPar = System.currentTimeMillis();
                SwingUtilities.invokeLater(() ->
                        parTimeLabel.setText("Parallel Time: " + (endPar - startPar) + " ms"));
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private String getWeather(String lat, String lon) {
        try {
            String urlStr = "https://api.open-meteo.com/v1/forecast?latitude=" + lat +
                    "&longitude=" + lon + "&current_weather=true";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();

            String json = content.toString();

            String temp = json.split("\"temperature\":")[1].split(",")[0];
            String wind = json.split("\"windspeed\":")[1].split(",")[0];

            return temp + "," + wind;

        } catch (Exception e) {
            return "Error,Error";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WeatherApp().setVisible(true));
    }
}
