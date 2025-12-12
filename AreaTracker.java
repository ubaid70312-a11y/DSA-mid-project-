import java.util.HashMap;
import java.util.Map;

public class AreaTracker {
    private HashMap<String, Integer> areaCount = new HashMap<>();

    public void logArea(String area) {
        areaCount.put(area, areaCount.getOrDefault(area, 0) + 1);
    }

    public void removeArea(String area) {
        if(areaCount.containsKey(area)) {
            int count = areaCount.get(area);
            if(count <= 1) areaCount.remove(area);
            else areaCount.put(area, count - 1);
        }
    }

    public int getCount(String area) {
        return areaCount.getOrDefault(area, 0);
    }

    public Map<String, Integer> getAllAreas() {
        return areaCount;
    }
}
