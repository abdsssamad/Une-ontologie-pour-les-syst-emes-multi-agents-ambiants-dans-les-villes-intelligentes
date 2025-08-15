package agents;

import jade.core.Agent;

public class AssistanceAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println(getLocalName() + " est prêt à assister l'utilisateur.");
    }
}