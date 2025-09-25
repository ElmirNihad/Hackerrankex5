package Exercise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exc {
    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3,3,3,3,4,5,5};
        int k = 2;
        List<Integer> list = new ArrayList<>();
        list = hesabla(nums, k);
        System.out.println(list);
    }

    public static List<Integer> hesabla(int[] nums , int k){
        Map<Integer,Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        List<Map.Entry<Integer,Integer>> list = new ArrayList<Map.Entry<Integer,Integer>>(map.entrySet());
        list.sort((a , b) -> b.getValue() - a.getValue());

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            result.add(list.get(i).getKey());
        }


        return result;
    }
}
