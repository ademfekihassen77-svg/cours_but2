package ex2_5;

import java.util.LinkedList;
import java.util.List;

public class Project {
    private List<Developer> toutLesDev = new LinkedList<>();

    public Project(){
        toutLesDev = new LinkedList<>();
        toutLesDev.add(new BackEndDeveloper());
        toutLesDev.add(new FrontEndDeveloper());
    }
    public void implement (){
        for (Developer dev : toutLesDev) {
            dev.develop();
        }
    }
}
