package com.tsvetkov;

import com.boundaryml.baml_client.ApiClient;
import com.boundaryml.baml_client.ApiException;
import com.boundaryml.baml_client.Configuration;
import com.boundaryml.baml_client.api.DefaultApi;
import com.boundaryml.baml_client.model.ClassifyTicketRequest;
import com.boundaryml.baml_client.model.Ticket;

public class Main {

    private final static String userMessage = """
            Hi, I was charged twice for my monthly subscription this morning.
            Can you please refund the extra charge ASAP?
            I'm worried this might happen again.
        """;


    public static void main(String[] args) throws ApiException {
        ApiClient apiClient = Configuration.getDefaultApiClient();
        DefaultApi defaultApi = new DefaultApi(apiClient);
        ClassifyTicketRequest classifyTicketRequest = new ClassifyTicketRequest().message(userMessage);
        Ticket supportTicket = defaultApi.classifyTicket(classifyTicketRequest);

        System.out.println("Here the well-structured output from the LLM");
        System.out.println(supportTicket);
    }
}