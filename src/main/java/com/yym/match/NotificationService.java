package com.yym.match;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Transactional
    public void push(Member receiver, Notification.Type type, String message, String link) {
        notificationRepository.save(new Notification(receiver, type, message, link));
    }
}