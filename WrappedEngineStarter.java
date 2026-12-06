import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class WrappedEngineStarter{
    record Stream(String timestamp, String trackName, String artist, String genre, long msPlayed){}
        public static void main(String[] args)  throws IOException {
            List<Stream> streams = loadCsv("listening_history.csv");
            System.out.println("Loaded " + streams.size() + " streams.");

            long totalMins = calculateTotalMinutes(streams);
            List<String> top5Artists = getTop5Artists(streams);
            String longestStreak = findLongestListeningStreak(streams);

            generateWrappedHtml(totalMins, top5Artists, longestStreak);
            System.out.println("Generated wrapped.html with the results.");
        }

        //FLAG 1 find all streams longer than 30 seconds and convert to minutes
        private static long calculateTotalMinutes(List<Stream> streams) {
            long totalMs = 0;
            /*
            - first off don't leave totalMs as 0!
            - spotify only counts a stream if msPlayed >= 30,000 ms, or 30 seconds
            - sum all valid msPlayed values and convert milliseconds to minutes
             */

            return totalMs/60000;
        }

        //FLAG 2 HashMap + custom sort in descending order
        public static List<String> getTop5Artists(List<Stream> streams) {
            Map<String, Long> artistTime = new HashMap<>();
            //TODO: populate artistTime with total msPlayed for each artist, only counting streams >= 30 seconds
            //TODO: sort in descending order
            //TODO: return top 5 artist names as a List<String>

            List<Map.Entry<String, Long>> sortedArtists = new ArrayList<>(artistTime.entrySet());
            //sort here

            List<String> top5Artists = new ArrayList<>();
            //return top 5 artists by filling this list with their names from sortedArtists
            return top5Artists;
        }

        // FLAG 3 Chron sort + single pass sliding window to find streak
        public static String findLongestListeningStreak(List<Stream> streams) {
            if (streams.isEmpty()) return "No streams available.";

            //todo: sort streams by timestamp and track the longest consecutive artist streak

            String bestArtist = "";
            int maxStreak = 0;
            String currentArtist = "";
            long currentStreak = 0;

            return bestArtist + " (" + maxStreak + " streams)";
        }

        //other methods

        private static List<Stream> loadCsv(String filename) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(filename));
        List<Stream> streams = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
            if (parts.length >= 5) {
                streams.add(new Stream(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim(),
                    Long.parseLong(parts[4].trim())
                ));
            }
        }
        return streams;
        }

        private static void generateWrappedHtml(long minutes, List<String> topArtists, String streak) throws IOException{
            String template = Files.readString(Path.of("wrapped_card.html"));
            StringBuilder listHtml = new StringBuilder();

            for (String artist : topArtists){
                listHtml.append("<li>").append(artist).append("</li>\n");

            }
            String output = template
                .replace("{{ TOTAL_MINUTES }}", minutes + " mins")
                .replace("{{TOP_ARTISTS_HTML}}", listHtml.toString())
                .replace("{{BINGE_STREAK}}", streak);
            Files.writeString(Path.of("wrapped.html"), output);
        }
}
