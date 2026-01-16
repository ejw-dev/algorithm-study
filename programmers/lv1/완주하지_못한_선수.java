/**
 * [프로그래머스 Lv1 - 완주하지 못한 선수]
 *
 * 문제 요약:
 * - 참가자 명단과 완주자 명단이 주어진다.
 * - 완주자 명단은 참가자 명단보다 항상 1명 적다.
 * - 동명이인이 있을 수 있으며, 완주하지 못한 참가자 1명을 찾아야 한다.
 *
 * 풀이: HashMap으로 참가자 빈도 계산 후 완주자 차감
 */

import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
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

        return "";
    }
}
