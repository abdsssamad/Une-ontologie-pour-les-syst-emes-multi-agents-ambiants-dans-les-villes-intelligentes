package agents;

import jade.core.Agent;

public class SensorAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println(getLocalName() + " détecte les événements de capteur.");
    }
}