package pedromarques.example.airportcapacityanalyzer.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pedromarques.example.airportcapacityanalyzer.service.WaitingRoomCapacityService;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SimultaneousController.class)
class SimultaneousControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WaitingRoomCapacityService service;

    @Test
    void shouldReturnBadRequestWhenListSizesDoNotMatchN() throws Exception {
        String body = """
                {
                  "n": 3,
                  "entries": [1, 5],
                  "exits": [9, 13]
                }
                """;

        mockMvc.perform(post("/api/max-simultaneous")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Entries and exits lists must have size equal to N"));
    }

    @Test
    void shouldReturnOkWhenRequestIsValid() throws Exception {
        String body = """
                {
                  "n": 3,
                  "entries": [1, 5, 7],
                  "exits": [9, 13, 12]
                }
                """;

        given(service.calculateMaxSimultaneous(anyList(), anyList())).willReturn(3);

        mockMvc.perform(post("/api/max-simultaneous")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"maxSimultaneous\":3}"));
    }
}

