package com.library_management_system.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.library_management_system.entity.Notification;

public interface NotificationRepository extends JpaRepository <Notification,Long>{

}
