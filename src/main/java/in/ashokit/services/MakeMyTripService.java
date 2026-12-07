package in.ashokit.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class MakeMyTripService {
    @Value("${irctc.endPont.getTicket}")
    private String IRCTC_GET;
public void getTicket(String ticketId){
    System.out.println("Async started");
    WebClient client = WebClient.create();
          client.get()
                  .uri(IRCTC_GET,ticketId)
                          .accept(MediaType.APPLICATION_JSON)
                                  .retrieve()
                                          .bodyToMono(String.class)
                                                  .subscribe(response ->
                                                          handleResponse(response));
    System.out.println("Async ended");
}
public void handleResponse(String response){
    System.out.println(response);
}
}
