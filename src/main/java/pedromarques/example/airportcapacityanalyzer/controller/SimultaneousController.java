package pedromarques.example.airportcapacityanalyzer.controller;

import pedromarques.example.airportcapacityanalyzer.dto.MaxSimultaneousResponse;
import pedromarques.example.airportcapacityanalyzer.dto.PassengerRequest;
import pedromarques.example.airportcapacityanalyzer.service.WaitingRoomCapacityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SimultaneousController {

    private final WaitingRoomCapacityService service;

    public SimultaneousController(WaitingRoomCapacityService service) {
        this.service = service;
    }

    @PostMapping("/max-simultaneous")
    public ResponseEntity<MaxSimultaneousResponse> getMaxSimultaneous(@Valid @RequestBody PassengerRequest request) {
        if (request.getEntries().size() != request.getN() || request.getExits().size() != request.getN()) {
            throw new IllegalArgumentException("Entries and exits lists must have size equal to N");
        }
        int result = service.calculateMaxSimultaneous(request.getEntries(), request.getExits());
        return ResponseEntity.ok(new MaxSimultaneousResponse(result));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}