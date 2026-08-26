package com.example.profilesDemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev","default"})
public class DummyNotificationImp  implements  NotificationService{
    @Override
    public String send() {
        return "This is dummy Notification";
    }
}
