package com.example.morago.service.notification.emailAdminNotification;

import com.example.morago.model.entity.base.User;

import java.math.BigDecimal;

public interface EmailAdminNotificationService {
    // Уведомление о новом пользователе
    void notifyRegistration(User user);
    // Уведомление о пополнение счета
    void notifyDeposit(User user, BigDecimal amount);
    // Уведомление о запросе на вывод средств
    void notifyWithdrawal(User user, BigDecimal amount);
}
