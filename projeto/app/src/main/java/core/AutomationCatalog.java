package core;

import java.util.ArrayList;
import java.util.List;

import devices.BinaryDevices.AirConditioner;
import devices.PercentageDevices.Curtain;
import devices.PercentageDevices.Lamp;
import devices.Sensors.LightSensor;
import devices.Sensors.MotionSensor;
import devices.Sensors.RainSensor;
import devices.Sensors.TemperatureSensor;

/**
 * Catálogo pré-definido de automações que o administrador pode escolher.
 * Cada automação é um template que pode ser adicionado à casa.
 */
public class AutomationCatalog {

    public static class AutomationTemplate {
        public String id;                  // identificador único
        public String name;                // nome exibido
        public String description;         // descrição curta
        public String conditionType;       // tipo de condição (LowLight, LowTemp, Rain, Motion)
        public String actionType;          // tipo de ação (TurnOnLamp, CloseCurtain, TurnOnAC, etc.)
        public double conditionThreshold;  // limiar (para Light, Temp)

        public AutomationTemplate(String id, String name, String description, 
                                 String conditionType, String actionType, double threshold) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.conditionType = conditionType;
            this.actionType = actionType;
            this.conditionThreshold = threshold;
        }

        @Override
        public String toString() {
            return name + " - " + description;
        }
    }

    /**
     * Retorna a lista de automações pré-definidas disponíveis
     */
    public static List<AutomationTemplate> getCatalog() {
        List<AutomationTemplate> catalog = new ArrayList<>();

        // Automação 1: Pouca luz → Liga lâmpada
        catalog.add(new AutomationTemplate(
                "low_light_lamp",
                "Pouca Luz → Liga Lâmpada",
                "Quando a luz ambiente cai abaixo de 200 lux, liga a lâmpada automaticamente",
                "LowLight",
                "TurnOnLamp",
                200.0
        ));

        // Automação 2: Muita luz → Desliga lâmpada
        catalog.add(new AutomationTemplate(
                "high_light_lamp",
                "Muita Luz → Desliga Lâmpada",
                "Quando a luz ambiente ultrapassa 500 lux, desliga a lâmpada automaticamente",
                "HighLight",
                "TurnOffLamp",
                500.0
        ));

        // Automação 3: Chuva → Fecha cortina
        catalog.add(new AutomationTemplate(
                "rain_curtain",
                "Chuva Detectada → Fecha Cortina",
                "Quando a chuva é detectada, fecha automaticamente a cortina/estore",
                "Rain",
                "CloseCurtain",
                0.0
        ));

        // Automação 4: Movimento detectado → Liga luz
        catalog.add(new AutomationTemplate(
                "motion_light",
                "Movimento Detectado → Liga Luz",
                "Quando há movimento detectado, liga a lâmpada automaticamente (ideal para entrada)",
                "Motion",
                "TurnOnLamp",
                0.0
        ));

        // Automação 5: Temperatura baixa → Liga AC
        catalog.add(new AutomationTemplate(
                "low_temp_ac",
                "Temperatura Baixa → Liga Aquecimento",
                "Quando a temperatura cai abaixo de 18°C, liga o ar condicionado para aquecer",
                "LowTemp",
                "TurnOnAC",
                18.0
        ));

        // Automação 6: Temperatura alta → Liga AC
        catalog.add(new AutomationTemplate(
                "high_temp_ac",
                "Temperatura Alta → Liga Arrefecimento",
                "Quando a temperatura ultrapassa 26°C, liga o ar condicionado para arrefecer",
                "HighTemp",
                "TurnOnAC",
                26.0
        ));

        // Automação 7: Movimento + Noite → Liga todas as lâmpadas
        catalog.add(new AutomationTemplate(
                "motion_all_lights",
                "Movimento à Noite → Liga Todas as Luzes",
                "Se houver movimento e for noite (pouca luz), liga todas as lâmpadas da sala",
                "Motion",
                "TurnOnAllLamps",
                0.0
        ));

        return catalog;
    }

    /**
     * Retorna um template pelo ID
     */
    public static AutomationTemplate getTemplateById(String id) {
        for (AutomationTemplate template : getCatalog()) {
            if (template.id.equals(id)) {
                return template;
            }
        }
        return null;
    }

    /**
     * Cria uma automação real a partir de um template e dispositivos específicos
     */
    public static Automation createAutomationFromTemplate(
            DomusControl domusControl,
            String houseId,
            AutomationTemplate template,
            String sensorDeviceId,   // ID do sensor que vai ser monitorizado
            String actionDeviceId    // ID do dispositivo que vai ser acionado
    ) {
        // Obter referências dos dispositivos
        Object sensor = null;
        Object actionDevice = null;

        // Procurar os dispositivos em todas as salas da casa
        List<String> roomIds = domusControl.listRoomIDsInHouse(houseId);
        for (String roomId : roomIds) {
            Object dev = domusControl.getDeviceInternalFromRoom(houseId, roomId, sensorDeviceId);
            if (dev != null) sensor = dev;
            
            dev = domusControl.getDeviceInternalFromRoom(houseId, roomId, actionDeviceId);
            if (dev != null) actionDevice = dev;
        }

        if (sensor == null || actionDevice == null) {
            return null; // Dispositivos não encontrados
        }

        // Criar automação baseado no tipo - fazer casting das referências para finais
        Condition condition = null;
        Action action = null;

        // Cast to final references for lambda use
        final Object finalActionDevice = actionDevice;

        switch (template.conditionType) {
            case "LowLight":
                if (sensor instanceof LightSensor lightSensor) {
                    condition = new LowLightCondition(lightSensor, template.conditionThreshold);
                }
                break;
            case "HighLight":
                if (sensor instanceof LightSensor lightSensor) {
                    condition = new HighLightCondition(lightSensor, template.conditionThreshold);
                }
                break;
            case "Rain":
                if (sensor instanceof RainSensor rainSensor) {
                    condition = new RainCondition(rainSensor);
                }
                break;
            case "Motion":
                if (sensor instanceof MotionSensor motionSensor) {
                    condition = new MotionCondition(motionSensor);
                }
                break;
            case "LowTemp":
                if (sensor instanceof TemperatureSensor tempSensor) {
                    condition = new LowTemperatureCondition(tempSensor, template.conditionThreshold);
                }
                break;
            case "HighTemp":
                if (sensor instanceof TemperatureSensor tempSensor) {
                    condition = new HighTemperatureCondition(tempSensor, template.conditionThreshold);
                }
                break;
        }

        switch (template.actionType) {
            case "TurnOnLamp":
                if (finalActionDevice instanceof Lamp lamp) {
                    action = () -> lamp.turnOn();
                }
                break;
            case "TurnOffLamp":
                if (finalActionDevice instanceof Lamp lamp) {
                    action = () -> lamp.turnOff();
                }
                break;
            case "TurnOnAllLamps":
                // Ligar todas as lâmpadas da sala (simplificado)
                if (finalActionDevice instanceof Lamp lamp) {
                    action = () -> lamp.turnOn();
                }
                break;
            case "CloseCurtain":
                if (finalActionDevice instanceof Curtain curtain) {
                    action = () -> curtain.turnOff();
                }
                break;
            case "TurnOnAC":
                if (finalActionDevice instanceof AirConditioner ac) {
                    action = () -> ac.turnOn();
                }
                break;
        }

        if (condition != null && action != null) {
            return new Automation(template.name, condition, action);
        }

        return null;
    }
}
