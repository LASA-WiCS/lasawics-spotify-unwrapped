import csv

def load_csv(filename):
    with open(filename, mode="r", encoding="utf-8") as f:
        return list(csv.DictReader(f))

# FLAG 1: Filter valid streams (>= 30,000 ms) and convert to minutes
def calculate_total_minutes(streams):
    #hint int(s["ms_played"]) converts string from csv into integer
    total_ms = 0 #change this don't leave as 0!
    return total_ms // 60000

# FLAG 2: Dictionary aggregation + custom sort descending
# sum valid ms_played per artist in artist_time
# sort dictionary items descending by total time (hint sorted(...,key=lambda x: x[1], reverse=True))
# then return a list of the top 5 artist names
def get_top_5_artists(streams):
    artist_time = {}
    sorted_artists = []
    return [artist for artist, _ in sorted_artists[:5]]

# FLAG  3: Chronological sort + single-pass streak detection
# sort chronologically by timestamp by s["timestamp"]
# then walk through sorted list to find the longest consecutive streak
# return formatted string "Artist Name (X Streams)"
def find_longest_binge_streak(streams):
    sorted_streams = sorted(streams, key=lambda s: s["timestamp"])
    best_artist = ""
    max_streak = 0
    curr_artist = ""
    curr_streak = 0

    
    return f"{best_artist} ({max_streak} streams)"

# other helper funcs (do not modify)
def build_wrapped_html(minutes, top_artists, streak):
    with open("wrapped_card.html", "r", encoding="utf-8") as f:
        html = f.read()

    artists_li = "\n".join(f"<li>{artist}</li>" for artist in top_artists)
    final_html = (
        html.replace("{{ TOTAL_MINUTES }}", f"{minutes} mins")
            .replace("{{TOP_ARTISTS_HTML}}", artists_li)
            .replace("{{BINGE_STREAK}}", streak)
    )

    with open("wrapped.html", "w", encoding="utf-8") as f:
        f.write(final_html)
    print("Generated wrapped.html!")

if __name__ == "__main__":
    streams = load_csv("listening_history.csv")
    mins = calculate_total_minutes(streams)
    top5 = get_top_5_artists(streams)
    streak = find_longest_binge_streak(streams)
    build_wrapped_html(mins, top5, streak)

