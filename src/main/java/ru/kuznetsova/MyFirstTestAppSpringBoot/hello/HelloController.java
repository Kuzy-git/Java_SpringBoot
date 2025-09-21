package ru.kuznetsova.MyFirstTestAppSpringBoot.hello;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final List<String> arrayList = new ArrayList<>();
    private final Map<Integer, String> hashMap = new HashMap<>();
    private int mapCounter = 0; // чтобы ключи в HashMap были уникальные

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) 
    {
        return String.format("Hello %s",name);
    }
    
    // 1. updateArrayList
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam("value") String s) {
        arrayList.add(s);
        return "Элемент \"" + s + "\" добавлен в ArrayList";
    }

    // 2. showArrayList
    @GetMapping("/show-array")
    public List<String> showArrayList() {
        return arrayList;
    }

    // 3. updateHashMap
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam("value") String s) {
        hashMap.put(mapCounter++, s);
        return "Элемент \"" + s + "\" добавлен в HashMap с ключом " + (mapCounter - 1);
    }

    // 4. showHashMap
    @GetMapping("/show-map")
    public Map<Integer, String> showHashMap() {
        return hashMap;
    }

    // 5. showAllLenght
    @GetMapping("/show-all-length")
    public String showAllLength() {
        return String.format("ArrayList содержит %d элемента, HashMap содержит %d элемента",
                arrayList.size(), hashMap.size());
    }
}
