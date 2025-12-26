package org.max2ba.service;

import org.max2ba.dto.MailParams;

public interface MailSenderService {
    void send(MailParams mailParams);
}
