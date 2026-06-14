package com.company;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestProgram {
    public static void main(String[] args) {
        Map<Long, String> map = new HashMap<>();
        Map<String, Long> outputMap = new HashMap<>();
        List<Long> idList = new ArrayList<>();

        idList.stream().forEach(id -> {
            if (map.get(id) != null) {
                System.out.println(map.get(id));
                outputMap.put(map.get(id), id);
            }
        });
    }
}
