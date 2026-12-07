package Day2;
import java.util.ArrayList;
import java.util.HashMap;
// -- Imports --
import java.util.Map;
import java.util.List;

public class MoveCounter {
    // -- Private vars --
    private Map<Character, Integer> _moveOrder;
    private List<Character> _path;

    // -- Constructor --
    public MoveCounter(List<Character> instructions){
        _path = new ArrayList<>(instructions);
        _path.add(0,'r');
        _moveOrder = new HashMap<>(Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5
        ));
    }

    // -- Methods --
    public int moveNext(int currentWP, int nextWP){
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
                distanceTraveled += moveNext(_moveOrder.get(_path.get(i)), _moveOrder.get(_path.get(i + 1)));
            }           
        }

        return distanceTraveled;
    }

    public void maxDistance(){
        
    }
}
