package Day2;
import java.util.ArrayList;
import java.util.Comparator;
// -- Imports --
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MoveCounter {
    // -- Private vars --
    private LinkedHashMap<Character, Integer> _moveOrder;
    private List<Character> _path;

    // -- Constructor --
    public MoveCounter(List<Character> instructions){
        _path = new ArrayList<>(instructions);
        _path.add(0,'r');
        _moveOrder = new LinkedHashMap<>();
        _moveOrder.put('r', 0);
        _moveOrder.put('o', 1);
        _moveOrder.put('y', 2);
        _moveOrder.put('g', 3);
        _moveOrder.put('b', 4);
        _moveOrder.put('v', 5);
    }

    // -- Methods --
    public int distanceCount(int currentWP, int nextWP){
        int stepCount;
        if (nextWP == currentWP){
            stepCount = 6;
        } else if(nextWP > currentWP){
            stepCount = nextWP - currentWP;
        } else{
            stepCount = 6 + nextWP - currentWP;
        }
        
        System.out.println("+ " + stepCount);
        return stepCount;
    }

    public int runInstruction(){
        int distanceTraveled = 0;
        
        for(int i = 0; i < _path.size(); i++){
            if((i + 1) < _path.size()){
                distanceTraveled += distanceCount(_moveOrder.get(_path.get(i)), _moveOrder.get(_path.get(i + 1)));
            }           
        }

        return distanceTraveled;
    }

    public void RearrangeForMax(){
        int n = _moveOrder.size();
        _path.sort(Comparator.comparingInt(c -> (n - _moveOrder.get(c)) % n));
    }
}
