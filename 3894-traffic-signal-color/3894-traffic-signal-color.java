class Solution {
    public String trafficSignal(int timer) {
        return timer<=90?timer>30?"Red":timer==30?"Orange":timer==0?"Green":"Invalid":"Invalid";
    }
}