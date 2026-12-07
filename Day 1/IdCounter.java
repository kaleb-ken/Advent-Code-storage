/*
* IdCounter class
* ------------------
* Runs through a list of IDs to find the 3 most common ones
*/

// -- Packages --
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class IdCounter {
    
    // -- Private variables --
    private Map<Integer, Integer> _idCount;
    private List<Integer> _idList;
    private int _currentId;

    // -- Consturctor --
    public IdCounter(List<Integer> inputIds){
        _idList = inputIds;
        _idCount = new HashMap<>();
    }

    // -- METHods --
    public void LinearSearch(){
        for(int i = 0; i < _idList.size(); i++){
            
            _currentId = _idList.get(i);

            _idCount.merge(_currentId, 1, Integer::sum);
        }

    }



    public void sortMap(){
        
        Map<Integer, Integer> TippityTop = new HashMap<>();
        
        for(int i = 0; i < 3; i++){
            Optional<Map.Entry<Integer, Integer>> highestCount = _idCount.entrySet().stream().max(Map.Entry.comparingByValue());
        
            if(highestCount.isPresent()){
                TippityTop.put(highestCount.get().getKey(), highestCount.get().getValue());
            }   
            
            _idCount.remove(highestCount.get().getKey());
        }

        for (Map.Entry<Integer, Integer> entry : TippityTop.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
    }
}
