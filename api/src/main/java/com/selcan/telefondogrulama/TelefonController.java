package com.selcan.telefondogrulama;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TelefonController {

    private final DogrulamaServisi servis;
    private final KullaniciRepository depo;

    public TelefonController(DogrulamaServisi servis, KullaniciRepository depo) {
        this.servis = servis;
        this.depo = depo;
    }

    @PostMapping("/phone/validate")
    public Map<String, Object> numaraKontrolEt(@RequestBody Map<String, String> istek) {
        String numara = istek.get("number");
        boolean gecerliMi = servis.numaraGecerliMi(numara);
        Map<String, Object> yanit = new HashMap<>();
        yanit.put("number", numara);
        yanit.put("isValid", gecerliMi);
        return yanit;
    }

    @PostMapping("/registration")
    public Map<String, Object> kayitOl(@RequestBody Map<String, String> istek) {
        String telefon = istek.get("phone");
        Map<String, Object> yanit = new HashMap<>();

        if (!servis.numaraGecerliMi(telefon)) {
            yanit.put("status", "denied");
            yanit.put("message", "Geçersiz numara.");
            return yanit;
        }

        if (depo.existsByPhone(telefon)) {
            yanit.put("status", "denied");
            yanit.put("message", "Zaten kayıtlı!");
            return yanit;
        }

        depo.save(new Kullanici(istek.get("name"), istek.get("email"), telefon));
        yanit.put("status", "accepted");
        yanit.put("message", "Kayıt başarılı!");
        return yanit;
    }

    @GetMapping("/phone/count")
    public Map<String, Object> kisiSayisi() {
        Map<String, Object> yanit = new HashMap<>();
        yanit.put("totalCount", depo.count());
        return yanit;
    }
    // 4. YENİ ÖZELLİK: Tüm Kullanıcıları Listele (Bonus Puan Kapısı 🌟)
    @GetMapping("/registrations")
    public List<Kullanici> tumKullanicilar() {
        // Veritabanındaki herkesi getirir (Repository'nin sihirli metodu)
        return depo.findAll();
    }
}