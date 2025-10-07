package Comparing;

import java.util.*;

public class GsQuestion {
    public static void main(String[] args){
        List<List<Integer>> list = new ArrayList<>();
        list.add(Arrays.asList(1,120));
        list.add(Arrays.asList(2,90));
        list.add(Arrays.asList(1,80));
        list.add(Arrays.asList(4,40));
        list.add(Arrays.asList(6,200));

        Collections.sort(list, new Comparator<List<Integer>>() {
            @Override
            public int compare(List<Integer> o1, List<Integer> o2) {
                if(o1.get(0) != o2.get(0)){
                    return Integer.compare(o1.get(0), o2.get(0));
                }
                return Integer.compare(o1.get(1), o2.get(1));
            }
        });

        System.out.println(list);
    }
}
