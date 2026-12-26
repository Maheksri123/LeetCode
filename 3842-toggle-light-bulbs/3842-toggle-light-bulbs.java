class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int bulb = 1; bulb <= 100; bulb++) {
            if (isOn[bulb]) {
                result.add(bulb);
            }
        }

        return result;
    }
}