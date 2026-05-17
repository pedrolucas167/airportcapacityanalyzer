package pedromarques.example.airportcapacityanalyzer.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WaitingRoomCapacityService {

    public int calculateMaxSimultaneous(List<Integer> entries, List<Integer> exits) {
        List<Integer> sortedEntries = entries.stream().sorted().toList();
        List<Integer> sortedExits = exits.stream().sorted().toList();

        int i = 0, j = 0;
        int current = 0, max = 0;
        int n = sortedEntries.size();

        while (i < n && j < n) {
            if (sortedEntries.get(i) < sortedExits.get(j)) {
                current++;
                if (current > max) max = current;
                i++;
            } else {
                current--;
                j++;
            }
        }


        while (i < n) {
            current++;
            if (current > max) max = current;
            i++;
        }

        while (j < n) { current--; j++; }

        return max;
    }
}
