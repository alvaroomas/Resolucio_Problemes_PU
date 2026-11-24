import exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary{

    private final Map<String, List<String>> dictionary;

    public DictionaryImpl() {
        this.dictionary = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition){
        this.dictionary.computeIfAbsent(word, k -> new ArrayList<>()).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        List<String> definitions = dictionary.get(word);

        if(definitions == null || definitions.isEmpty()){
            throw new NotDefinedException("Paraula " + word + " no definida");
        }

        return new ArrayList<>(definitions);
    }

    public void removeWord(String word) throws NotDefinedException {
        if (!dictionary.containsKey(word)) {
            throw new NotDefinedException("Paraula " + word + " no definida");
        }
        dictionary.remove(word);
    }

    @Override
    public int size(){
        return this.dictionary.size();
    }
}
