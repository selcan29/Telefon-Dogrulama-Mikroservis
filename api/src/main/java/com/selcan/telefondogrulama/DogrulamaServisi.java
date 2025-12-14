package com.selcan.telefondogrulama;

import org.springframework.stereotype.Service;

@Service
public class DogrulamaServisi {

    public boolean numaraGecerliMi(String numara) {
        if (numara == null || numara.length() != 6) return false;
        if (!numara.matches("[0-9]+")) return false;

        int[] rakamlar = new int[6];
        boolean sifirdanFarkliVar = false;

        for (int i = 0; i < 6; i++) {
            rakamlar[i] = Character.getNumericValue(numara.charAt(i));
            if (rakamlar[i] != 0) sifirdanFarkliVar = true;
        }

        if (!sifirdanFarkliVar) return false;

        int ilkUc = rakamlar[0] + rakamlar[1] + rakamlar[2];
        int sonUc = rakamlar[3] + rakamlar[4] + rakamlar[5];
        if (ilkUc != sonUc) return false;

        int tek = rakamlar[0] + rakamlar[2] + rakamlar[4];
        int cift = rakamlar[1] + rakamlar[3] + rakamlar[5];
        return tek == cift;
    }
}