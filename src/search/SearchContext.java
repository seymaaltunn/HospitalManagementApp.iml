package search;

import java.util.List;

public class SearchContext {

    private SearchStrategy strategy;

    public SearchContext() {
    }

    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    public List<String> performSearch(String query) {
        if (this.strategy == null) {
            System.err.println("Hata: Lütfen bir arama stratejisi belirleyin.");
            return List.of();
        }
        return this.strategy.executeSearch(query);
    }
}