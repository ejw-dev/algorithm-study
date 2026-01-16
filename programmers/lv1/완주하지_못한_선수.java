/*
문제: 완주하지 못한 선수 (프로그래머스 Lv1)
풀이: HashMap으로 참가자 빈도 계산 후 완주자 차감
시간복잡도: O(n)
*/

import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        Map<String, Integer> map = new HashMap<>();

        // 참가자 카운트
        for (String p : participant) {
            map.put(p, map.getOrDefault(p, 0) + 1);
        }

        // 완주자 차감
        for (String c : completion) {
            map.put(c, map.get(c) - 1);
        }

        // 값이 1인 사람이 완주 못한 선수
        for (String key : map.keySet()) {
            if (map.get(key) == 1) {
                return key;
            }
        }

        return answer;
    }
}
