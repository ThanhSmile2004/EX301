package com.phamdangthanh.lab306.repository;

import com.phamdangthanh.lab306.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
