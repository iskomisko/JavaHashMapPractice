//Akhmatkulov Islam ID:150104026 17.02.26
package hashmappractice;

import java.util.*;

public class HashMapPractice {
    public static void main(String[] args) {

        // 1 Create & Put
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        System.out.println(students);
        System.out.println(students.size());

        // 2 Get & ContainsKey
        System.out.println(students.containsKey("Aida") ? students.get("Aida") : "Not found");
        System.out.println(students.containsKey("Mira") ? students.get("Mira") : "Not found");

        // 3 Update Existing Value
        System.out.println(students.put("Dana", 80));
        System.out.println(students);
        // 4 Remove by Key
        System.out.println(students.remove("Azat") != null);
        System.out.println(students.remove("NonExisting") != null);

        // 5 isEmpty & clear
        System.out.println(students.isEmpty());
        students.clear();
        System.out.println(students.isEmpty());
        students.put("Aida", 85);
        students.put("Mira", 88);

        // 6 getOrDefault
        System.out.println(students.getOrDefault("Aida", -1));
        System.out.println(students.getOrDefault("Azat", -1));

        // 7 putIfAbsent
        students.putIfAbsent("Aida", 90);
        students.putIfAbsent("Azat", 91);
        System.out.println(students);

        // 8 replace
        students.replace("Aida", 85, 86);
        students.replace("Aida", 91);
        students.replace("Non", 10);
        System.out.println(students);

        // 9 Iterate
        for (String k : students.keySet()) System.out.println(k);
        for (Integer v : students.values()) System.out.println(v);
        for (Map.Entry<String, Integer> e : students.entrySet())
            System.out.println(e.getKey() + "=" + e.getValue());

        // 10 Count >=80
        int count = 0;
        for (Integer v : students.values()) if (v >= 80) count++;
        System.out.println(count);

        // 11 Find max
        int max = Integer.MIN_VALUE;
        for (Integer v : students.values()) if (v > max) max = v;
        for (Map.Entry<String, Integer> e : students.entrySet())
            if (e.getValue() == max) System.out.println(e.getKey());

        // 12 Word Frequency
        String text1 = "Java is fun and Java is powerful and fun";
        HashMap<String, Integer> wordMap = new HashMap<>();
        for (String w : text1.toLowerCase().split(" "))
            wordMap.put(w, wordMap.getOrDefault(w, 0) + 1);
        System.out.println(wordMap);

        // 13 Character Frequency
        String text2 = "Mississippi";
        HashMap<Character, Integer> charMap = new HashMap<>();
        for (char c : text2.toCharArray())
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        char maxChar = ' ';
        int maxVal = 0;
        for (Map.Entry<Character, Integer> e : charMap.entrySet())
            if (e.getValue() > maxVal) { maxVal = e.getValue(); maxChar = e.getKey(); }
        System.out.println(charMap);
        System.out.println(maxChar);

        // 14 Group by Length
        String[] arr = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> lenMap = new HashMap<>();
        for (String s : arr)
            lenMap.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s);
        System.out.println(lenMap);

        // 15 First Non-Repeating
        String text3 = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char c : text3.toCharArray())
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        Character first = null;
        for (char c : text3.toCharArray())
            if (freq.get(c) == 1) { first = c; break; }
        System.out.println(first != null ? first : "None");

        // 16 Two Sum
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int comp = target - nums[i];
            if (indexMap.containsKey(comp)) {
                System.out.println(indexMap.get(comp) + " " + i);
                break;
            }
            indexMap.put(nums[i], i);
        }

        // 17 Detect Duplicates
        String[] items = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> dup = new HashMap<>();
        for (String s : items)
            dup.put(s, dup.getOrDefault(s, 0) + 1);
        for (String k : dup.keySet())
            if (dup.get(k) == 1) System.out.println("Unique: " + k);
        for (String k : dup.keySet())
            if (dup.get(k) > 1) System.out.println("Duplicate: " + k + "=" + dup.get(k));

        // 18 Equals
        HashMap<String, Integer> m1 = new HashMap<>();
        m1.put("A", 1); m1.put("B", 2);
        HashMap<String, Integer> m2 = new HashMap<>();
        m2.put("B", 2); m2.put("A", 1);
        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());

        // 19 Remove Conditionally
        HashMap<String, Integer> st = new HashMap<>();
        st.put("Aida", 75);
        st.put("Azat", 55);
        st.put("Dana", 40);
        Iterator<Map.Entry<String, Integer>> it = st.entrySet().iterator();
        while (it.hasNext())
            if (it.next().getValue() < 60) it.remove();
        System.out.println(st);

        // 20 Merge
        HashMap<String, Integer> s1 = new HashMap<>();
        s1.put("Aida", 40); s1.put("Azat", 35); s1.put("Dana", 50);
        HashMap<String, Integer> s2 = new HashMap<>();
        s2.put("Azat", 10); s2.put("Dana", 5); s2.put("Mira", 45);
        for (Map.Entry<String, Integer> e : s2.entrySet())
            s1.merge(e.getKey(), e.getValue(), Integer::sum);
        System.out.println(s1);

        // 21 Invert Map
        HashMap<String, Integer> sm = new HashMap<>();
        sm.put("Aida", 90);
        sm.put("Azat", 85);
        sm.put("Dana", 90);
        HashMap<Integer, ArrayList<String>> inv = new HashMap<>();
        for (String name : sm.keySet())
            inv.computeIfAbsent(sm.get(name), k -> new ArrayList<>()).add(name);
        System.out.println(inv);

        // 22 Top 2 Frequent
        String text4 = "java is fun java is powerful fun java";
        HashMap<String, Integer> freqMap = new HashMap<>();
        for (String w : text4.split(" "))
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
        List<Map.Entry<String, Integer>> list = new ArrayList<>(freqMap.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        for (int i = 0; i < 2 && i < list.size(); i++)
            System.out.println(list.get(i).getKey() + "=" + list.get(i).getValue());
    }
}
