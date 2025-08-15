package agents;

import jade.core.Agent;

public class DeviceAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println(getLocalName() + " contrôle les dispositifs physiques.");
    }
}