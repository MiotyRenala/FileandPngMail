package com.company.demo.service.event;

import com.company.demo.endpoint.event.model.CustomerImageUploadRequested;
import com.company.demo.mail.Email;
import com.company.demo.mail.Mailer;
import jakarta.mail.internet.InternetAddress;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Consumer;

@Service
@AllArgsConstructor
public class CustomerImageUploadRequestedService implements Consumer<CustomerImageUploadRequested> {

    private final Mailer mailer;


    @SneakyThrows
    @Override
    public void accept(CustomerImageUploadRequested event) {
        InternetAddress recipient = new InternetAddress(event.getEmail());
        String subject = "Lien d'upload pour votre image";
        String body = "Voici votre lien d'upload pour \"" + event.getFileName() + "\" : "
                + event.getUploadUrl() + "\nCe lien expire dans 15 minutes.";

        mailer.accept(new Email(recipient, List.of(), List.of(), subject, body, List.of()));
    }
}
