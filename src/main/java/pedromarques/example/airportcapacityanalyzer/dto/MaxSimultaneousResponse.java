package pedromarques.example.airportcapacityanalyzer.dto;

public class MaxSimultaneousResponse {
    private int maxSimultaneous;

    public MaxSimultaneousResponse(int maxSimultaneous) {
        this.maxSimultaneous = maxSimultaneous;
    }

    public int getMaxSimultaneous() { return maxSimultaneous; }
    public void setMaxSimultaneous(int maxSimultaneous) { this.maxSimultaneous = maxSimultaneous; }
}