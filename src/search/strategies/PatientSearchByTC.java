package search.strategies;

import search.SearchStrategy;
import java.util.Arrays;
import java.util.List;

public class PatientSearchByTC implements SearchStrategy {

    @Override
    public List<String> executeSearch(String tcNo) {
        System.out.println("[STRATEGY] -> Hasta, TC Kimlik No (" + tcNo + ") ile aranıyor...");

        if (tcNo.length() == 11 && tcNo.startsWith("1")) {
            return Arrays.asList("Hasta Bulundu: Veli Taş, TC: " + tcNo);
        } else {
            return Arrays.asList("Hata: Kayıt bulunamadı veya geçersiz format.");
        }
    }
}