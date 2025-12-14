package com.selcan.telefondogrulama;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// 👇 BURAYA DİKKAT! "public class" DEĞİL "public interface" OLMALI
@Repository
public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
    boolean existsByPhone(String phone);
}