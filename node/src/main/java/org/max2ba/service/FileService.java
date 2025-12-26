package org.max2ba.service;

import org.max2ba.entity.AppDocument;
import org.max2ba.entity.AppPhoto;
import org.max2ba.service.enums.LinkType;
import org.telegram.telegrambots.meta.api.objects.Message;

public interface FileService {
    AppDocument processDoc(Message telegramMessage);
    AppPhoto processPhoto(Message telegramMessage);
    String generateLink(Long docId, LinkType linkType);
}
