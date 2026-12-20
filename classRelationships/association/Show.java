class Show {
    private final String showId;
    private final String movie;
    private final String startTime;

    public Show(String showId, String movie, String startTime) {
        this.showId = showId;
        this.movie = movie;
        this.startTime = startTime;
    }

    public String getMovie() {
        return movie;
    }

    public String getStartTime() {
        return startTime;
    }
}