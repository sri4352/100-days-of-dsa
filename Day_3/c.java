package Day_3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// find common character(leet code 1002)
public class c {
    public List<String> commonChars(String[] words) {
        int [] main_hash =new int[26];
        for(char i:words[0].toCharArray())
        {
            main_hash[i-'a']++;
        }
        for (int i =1;i< words.length;i++)
        {
            char [] arr =words[i].toCharArray();
            int [] temp_hash =new int[26];
            for (char ch:arr)
            {
                temp_hash[ch-'a']++;
            }
            for (int j =0;j<26;j++)
            {
                main_hash[j] = Math.min(main_hash[j],temp_hash[j]);
            }
        }
        List<String> ans =new ArrayList<>();
        for (int i =0;i<26;i++)
        {
            for(int j =0;j<main_hash[i];j++)
            {
                ans.add(String.valueOf((char)(i+'a')));
            }
        }
        return ans;

    }
}

