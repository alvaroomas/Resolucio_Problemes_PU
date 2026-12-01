import java.util.List;
import java.util.ArrayList;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2)
            throws IllegalArgumentException{

        if(list1 == null || list2 == null){
            throw new IllegalArgumentException("Les llistes no poden ser nul·les");
        }

        validateIncreasingAndNoRepetition(list1);
        validateIncreasingAndNoRepetition(list2);

        List<Integer> merged = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {
            int val1 = list1.get(i);
            int val2 = list2.get(j);

            if (val1 < val2) {
                merged.add(val1);
                i++;
            } else if (val2 < val1) {
                merged.add(val2);
                j++;
            } else {
                // Elemento común a ambas listas: se añade una sola vez
                merged.add(val1);
                i++;
                j++;
            }
        }

        while (i < list1.size()) {
            merged.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            merged.add(list2.get(j));
            j++;
        }


        return merged;
    }

    private void validateIncreasingAndNoRepetition(List<Integer> list){
        for(int i=1; i<list.size(); i++){
            Integer prev = list.get(i - 1);
            Integer curr = list.get(i);
            if(prev == null || curr == null || prev >= curr){
                throw new IllegalArgumentException("Llista no creixent o amb repeticions");
            }
        }
    }
}
