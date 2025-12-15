package search;

import java.util.List;

public interface SearchStrategy {

    List<String> executeSearch(String query);
}