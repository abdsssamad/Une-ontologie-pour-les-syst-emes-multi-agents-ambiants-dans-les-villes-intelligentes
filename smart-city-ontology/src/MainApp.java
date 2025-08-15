import gui.MainFrame;
import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.core.Runtime;

public class MainApp {
    public static void main(String[] args) {
        new MainFrame();

        Runtime rt = Runtime.instance();
        Profile p = new ProfileImpl();
        AgentContainer mc = rt.createMainContainer(p);

        try {
            AgentController a1 = mc.createNewAgent("Assist", "agents.AssistanceAgent", null);
            AgentController a2 = mc.createNewAgent("Sensor", "agents.SensorAgent", null);
            AgentController a3 = mc.createNewAgent("Device", "agents.DeviceAgent", null);

            a1.start();
            a2.start();
            a3.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}