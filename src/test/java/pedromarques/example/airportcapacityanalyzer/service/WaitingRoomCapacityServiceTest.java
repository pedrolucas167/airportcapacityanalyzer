package pedromarques.example.airportcapacityanalyzer.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WaitingRoomCapacityServiceTest {

    private final WaitingRoomCapacityService service = new WaitingRoomCapacityService();

    @Test
    void shouldReturnThreeForFirstExampleFromStatement() {
        int result = service.calculateMaxSimultaneous(
                List.of(1, 5, 7),
                List.of(9, 13, 12)
        );

        assertEquals(3, result);
    }

    @Test
    void shouldReturnOneForSecondExampleFromStatement() {
        int result = service.calculateMaxSimultaneous(
                List.of(1, 4, 8, 10),
                List.of(3, 8, 10, 17)
        );

        assertEquals(1, result);
    }

    @Test
    void shouldCountExitBeforeEntryWhenTimesAreEqual() {
        int result = service.calculateMaxSimultaneous(
                List.of(1, 5),
                List.of(5, 10)
        );

        assertEquals(1, result);
    }

    @Test
    void shouldReturnTotalPassengersWhenAllIntervalsOverlap() {
        int result = service.calculateMaxSimultaneous(
                List.of(1, 2, 3),
                List.of(10, 10, 10)
        );

        assertEquals(3, result);
    }

    @Test
    void shouldReturnOneWhenPassengersNeverOverlap() {
        int result = service.calculateMaxSimultaneous(
                List.of(1, 4, 8),
                List.of(2, 5, 9)
        );

        assertEquals(1, result);
    }

    @Test
    void shouldWorkWithUnsortedInputLists() {
        int result = service.calculateMaxSimultaneous(
                List.of(7, 1, 5),
                List.of(12, 9, 13)
        );

        assertEquals(3, result);
    }
}

