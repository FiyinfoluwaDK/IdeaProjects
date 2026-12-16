public class Button {

     private static String[] states = {
            "OFF",
            "AUTO OFF",
            "ON",
            "AUTO ON"
    };

    public int currentState = 0;

    public void buttonPressed() {
        currentState = (currentState + 1) % states.length;
    }

    public void displayStates() {
        System.out.println("Current State: " + states[currentState]);
    }

    public String getCurrentState() {
        return states[currentState];
    }
}
