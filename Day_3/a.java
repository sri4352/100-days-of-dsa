package Day_3;

import java.util.HashMap;
import java.util.Map;

// count common words with one occurrence(leetcode 2085)
public class a {
    public int countWords(String[] words1, String[] words2) {
        int count =0;
        HashMap<String,Integer> map1 =new HashMap<>();
        for (String s:words1)
        {
            map1.put(s, map1.getOrDefault(s,0)+1);
        }
        for (String s:words2)
        {
            if (map1.containsKey(s))
            {
                if (map1.get(s)>1)continue;
                else map1.put(s, map1.get(s)-1);
            }
        }
        for(Map.Entry<String,Integer>entry:map1.entrySet())
        {
            if (entry.getValue()==0)count++;
        }
        return count;
    }
}

