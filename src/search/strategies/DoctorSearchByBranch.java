package search.strategies;

import search.SearchStrategy;
import java.util.Arrays;
import java.util.List;

public class DoctorSearchByBranch implements SearchStrategy {

    @Override
    public List<String> executeSearch(String branchName) {
        System.out.println("[STRATEGY] -> Doktor, Branş (" + branchName + ") ile aranıyor...");

        // Simülasyon
        if (branchName.equalsIgnoreCase("Dahiliye")) {
            return Arrays.asList("Dr. Ayşe Gün (Dahiliye)", "Dr. Can Mert (Dahiliye)");
        } else if (branchName.equalsIgnoreCase("Kardiyoloji")) {
            return Arrays.asList("Dr. Ahmet Öztürk (Kardiyoloji)");
        } else {
            return Arrays.asList("Bu branşta doktor bulunamadı: " + branchName);
        }
    }
}