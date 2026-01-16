/**
 * [프로그래머스 Lv1 - 폰켓몬]
 *
 * 문제 요약:
 * - N마리의 폰켓몬 중에서 N/2마리를 선택할 수 있음
 * - 서로 다른 종류의 폰켓몬을 최대한 많이 선택해야 함
 *
 * 풀이:
 * - N/2마리만 선택할 수 있어서 선택 가능한 최대 종류 수는 N/2를 넘을 수 없음
 * - Set에 nums를 넣어 중복을 제거하면 ‘서로 다른 폰켓몬 종류 수’를 구할 수 있음
 * - (서로 다른 종류 수)와 (N/2) 중 더 작은 값이 정답
 */

import java.util.*;

class Solution {
    public int solution(int[] nums) {

        // 전체 폰켓몬 수의 절반만 선택 가능
        int pick = nums.length / 2;

        // Set을 사용해 중복을 제거하고 서로 다른 폰켓몬 종류 개수 계산
        Set<Integer> kinds = new HashSet<>();
        for (int n : nums) {
            kinds.add(n);
        }

        /*
         * 선택할 수 있는 최대 종류 수는
         * (서로 다른 종류 개수)와 (선택 가능한 마리 수) 중 더 작은 값
         *
         * 종류가 pick보다 많으면 pick까지만 선택 가능
         * 종류가 pick보다 적으면 가진 종류 수만큼만 선택 가능
         */
        if (kinds.size() > pick) {
            return pick;
        } else {
            return kinds.size();
        }
    }
}
