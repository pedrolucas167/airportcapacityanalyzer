package pedromarques.example.airportcapacityanalyzer.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class PassengerRequest {
    @NotNull(message = "N cannot be null")
    @Min(value = 1, message = "N must be at least 1")
    @Max(value = 100, message = "N must be at most 100")
    private Integer n;

    @NotNull(message = "Entries list cannot be null")
    @Size(min = 1, max = 100, message = "Entries size must be between 1 and 100")
    private List<@Min(1) @Max(1000) Integer> entries;

    @NotNull(message = "Exits list cannot be null")
    @Size(min = 1, max = 100, message = "Exits size must be between 1 and 100")
    private List<@Min(1) @Max(1000) Integer> exits;


    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    public List<Integer> getEntries() { return entries; }
    public void setEntries(List<Integer> entries) { this.entries = entries; }
    public List<Integer> getExits() { return exits; }
    public void setExits(List<Integer> exits) { this.exits = exits; }
}