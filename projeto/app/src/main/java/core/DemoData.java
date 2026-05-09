package core;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import devices.*;
import devices.BinaryDevices.*;
import devices.PercentageDevices.*;
import devices.Sensors.*;

/**
 * Populates a DomusControl instance with demo data for testing and presentation.
 *
 * Call: DemoData.populate(domusControl);
 *
 * Creates:
 *  - 2 users  (admin@demo.pt / 1234,  user@demo.pt / 1234)
 *  - 1 house  (Rua das Flores 10, Lisboa)
 *  - 5 rooms  with various devices
 *  - 2 automations
 *  - 4 schedules (Acordar, Sair, Regressar, Deitar)
 *  - 4 scenarios (Acordar, Sair de Casa, Jantar com Amigos, Deitar)
 */
public class DemoData {

    public static void populate(DomusControl dc) {

        // ── Users ──────────────────────────────────────────────
        dc.createUser("admin@demo.pt", "1234");
        dc.createUser("user@demo.pt",  "1234");

        // ── House ──────────────────────────────────────────────
        dc.createHouse("Rua das Flores 10, Lisboa", "admin@demo.pt");
        dc.associateHouseToUser("user@demo.pt", dc.getHouseByIndex(1, "admin@demo.pt"));

        String houseId = dc.getHouseByIndex(1, "admin@demo.pt");

        // ── Rooms & Devices ────────────────────────────────────
        // Sala de Estar
        dc.createRoomInHouse(houseId, "Sala de Estar");
        String salaId = dc.getRoomIDByName(houseId, "Sala de Estar");
        dc.createDeviceToRoom(houseId, salaId, "Candeeiro Principal", "Lamp");
        dc.createDeviceToRoom(houseId, salaId, "Coluna Bluetooth",    "Speakers");
        dc.createDeviceToRoom(houseId, salaId, "Cortina Sala",        "Curtain");
        dc.createDeviceToRoom(houseId, salaId, "Sensor de Luz",       "LightSensor");

        // Quarto Principal
        dc.createRoomInHouse(houseId, "Quarto Principal");
        String quartoId = dc.getRoomIDByName(houseId, "Quarto Principal");
        dc.createDeviceToRoom(houseId, quartoId, "Lâmpada Quarto",    "Lamp");
        dc.createDeviceToRoom(houseId, quartoId, "Ar Condicionado",   "AirConditioner");
        dc.createDeviceToRoom(houseId, quartoId, "Estore Quarto",     "Blinds");
        dc.createDeviceToRoom(houseId, quartoId, "Sensor Temperatura","TemperatureSensor");

        // Cozinha
        dc.createRoomInHouse(houseId, "Cozinha");
        String cozinhaId = dc.getRoomIDByName(houseId, "Cozinha");
        dc.createDeviceToRoom(houseId, cozinhaId, "Luz Cozinha",      "Lamp");
        dc.createDeviceToRoom(houseId, cozinhaId, "Tomada Inteligente","SmartPlug");

        // Entrada
        dc.createRoomInHouse(houseId, "Entrada");
        String entradaId = dc.getRoomIDByName(houseId, "Entrada");
        dc.createDeviceToRoom(houseId, entradaId, "Luz Entrada",      "Lamp");
        dc.createDeviceToRoom(houseId, entradaId, "Sensor Movimento", "MotionSensor");

        // Garagem
        dc.createRoomInHouse(houseId, "Garagem");
        String garagemId = dc.getRoomIDByName(houseId, "Garagem");
        dc.createDeviceToRoom(houseId, garagemId, "Portão Garagem",   "GarageDoor");
        dc.createDeviceToRoom(houseId, garagemId, "Luz Garagem",      "Lamp");
        dc.createDeviceToRoom(houseId, garagemId, "Sensor Chuva",     "RainSensor");

        // Simulate some usage so statistics are interesting
        dc.turnOnDevice(houseId, salaId,   dc.getDeviceIdByName(houseId, salaId,   "Candeeiro Principal"));
        dc.turnOnDevice(houseId, salaId,   dc.getDeviceIdByName(houseId, salaId,   "Coluna Bluetooth"));
        dc.turnOnDevice(houseId, quartoId, dc.getDeviceIdByName(houseId, quartoId, "Ar Condicionado"));
        dc.turnOnDevice(houseId, cozinhaId,dc.getDeviceIdByName(houseId, cozinhaId,"Luz Cozinha"));

        // ── Automations ────────────────────────────────────────
        // Get internal sensor references for condition objects
        String luzSensorId  = dc.getDeviceIdByName(houseId, salaId,   "Sensor de Luz");
        String tempSensorId = dc.getDeviceIdByName(houseId, quartoId, "Sensor Temperatura");
        String chuvaId      = dc.getDeviceIdByName(houseId, garagemId,"Sensor Chuva");
        String cortinaSalaId= dc.getDeviceIdByName(houseId, salaId,   "Cortina Sala");
        String acId         = dc.getDeviceIdByName(houseId, quartoId, "Ar Condicionado");
        String lampadaSalaId= dc.getDeviceIdByName(houseId, salaId,   "Candeeiro Principal");

        LightSensor       luzSensor  = (LightSensor)       dc.getDeviceInternalFromRoom(houseId, salaId,   luzSensorId);
        TemperatureSensor tempSensor = (TemperatureSensor)  dc.getDeviceInternalFromRoom(houseId, quartoId, tempSensorId);
        RainSensor        chuva      = (RainSensor)         dc.getDeviceInternalFromRoom(houseId, garagemId,chuvaId);
        Curtain           cortina    = (Curtain)            dc.getDeviceInternalFromRoom(houseId, salaId,   cortinaSalaId);
        AirConditioner    ac         = (AirConditioner)     dc.getDeviceInternalFromRoom(houseId, quartoId, acId);
        Lamp              lampSala   = (Lamp)               dc.getDeviceInternalFromRoom(houseId, salaId,   lampadaSalaId);

        // Automation 1: Low light → turn on main lamp
        if (luzSensor != null && lampSala != null) {
            Automation a1 = new Automation(
                    "Pouca Luz → Liga Candeeiro",
                    new LowLightCondition(luzSensor, 200.0),
                    () -> lampSala.turnOn()
            );
            dc.addAutomationToHouse(houseId, a1);
        }

        // Automation 2: Rain detected → close curtain
        if (chuva != null && cortina != null) {
            Automation a2 = new Automation(
                    "Chuva → Fecha Cortina",
                    new RainCondition(chuva),
                    () -> cortina.turnOff()
            );
            dc.addAutomationToHouse(houseId, a2);
        }

        // Automation 3: Low temperature → turn on AC
        if (tempSensor != null && ac != null) {
            Automation a3 = new Automation(
                    "Temperatura Baixa → Liga AC",
                    new LowTemperatureCondition(tempSensor, 18.0),
                    () -> ac.turnOn()
            );
            dc.addAutomationToHouse(houseId, a3);
        }

        // ── Schedules ──────────────────────────────────────────
        // References for schedule actions
        String luzEntradaId = dc.getDeviceIdByName(houseId, entradaId, "Luz Entrada");
        String estoreId     = dc.getDeviceIdByName(houseId, quartoId,  "Estore Quarto");
        String lampadaQuartoId = dc.getDeviceIdByName(houseId, quartoId, "Lâmpada Quarto");

        Lamp       luzEntrada   = (Lamp)    dc.getDeviceInternalFromRoom(houseId, entradaId, luzEntradaId);
        Blinds     estore       = (Blinds)  dc.getDeviceInternalFromRoom(houseId, quartoId,  estoreId);
        Lamp       lamparaQuarto= (Lamp)    dc.getDeviceInternalFromRoom(houseId, quartoId,  lampadaQuartoId);
        Speakers   coluna       = (Speakers)dc.getDeviceInternalFromRoom(houseId, salaId,    dc.getDeviceIdByName(houseId, salaId, "Coluna Bluetooth"));

        // Schedule 1 – 07:00 Acordar
        dc.addScheduleToHouse(houseId, new Schedule("Acordar", LocalTime.of(7, 0), true,
                () -> {
                    if (lamparaQuarto != null) { lamparaQuarto.turnOn(); }
                    if (estore        != null) { estore.turnOn(); }
                    if (ac            != null) { ac.turnOn(); }
                }));

        // Schedule 2 – 09:00 Sair de Casa
        dc.addScheduleToHouse(houseId, new Schedule("Sair de Casa", LocalTime.of(9, 0), true,
                () -> {
                    if (lamparaQuarto != null) lamparaQuarto.turnOff();
                    if (lampSala      != null) lampSala.turnOff();
                    if (luzEntrada    != null) luzEntrada.turnOff();
                    if (cortina       != null) cortina.turnOff();
                    if (estore        != null) estore.turnOff();
                    if (coluna        != null) coluna.turnOff();
                }));

        // Schedule 3 – 18:00 Regressar a Casa
        dc.addScheduleToHouse(houseId, new Schedule("Regressar a Casa", LocalTime.of(18, 0), true,
                () -> {
                    if (luzEntrada != null) luzEntrada.turnOn();
                    if (cortina    != null) cortina.turnOn();
                    if (estore     != null) estore.turnOn();
                }));

        // Schedule 4 – 22:30 Deitar
        dc.addScheduleToHouse(houseId, new Schedule("Deitar", LocalTime.of(22, 30), true,
                () -> {
                    if (lampSala      != null) lampSala.turnOff();
                    if (lamparaQuarto != null) lamparaQuarto.turnOff();
                    if (luzEntrada    != null) luzEntrada.turnOff();
                    if (cortina       != null) cortina.turnOff();
                    if (estore        != null) estore.turnOff();
                    if (coluna        != null) coluna.turnOff();
                    if (ac            != null) ac.turnOn();
                }));

        // ── Scenarios ──────────────────────────────────────────

        // Scenario 1 – Acordar
        dc.addScenarioToHouse(houseId, new Scenario("Acordar",
                "Liga luzes e abre estores para começar o dia",
                Arrays.asList(
                        () -> { if (lamparaQuarto != null) lamparaQuarto.turnOn(); },
                        () -> { if (estore        != null) estore.turnOn(); },
                        () -> { if (ac            != null) ac.turnOn(); }
                )));

        // Scenario 2 – Sair de Casa
        dc.addScenarioToHouse(houseId, new Scenario("Sair de Casa",
                "Desliga tudo e fecha cortinas",
                Arrays.asList(
                        () -> { if (lampSala      != null) lampSala.turnOff(); },
                        () -> { if (lamparaQuarto != null) lamparaQuarto.turnOff(); },
                        () -> { if (luzEntrada    != null) luzEntrada.turnOff(); },
                        () -> { if (cortina       != null) cortina.turnOff(); },
                        () -> { if (estore        != null) estore.turnOff(); },
                        () -> { if (coluna        != null) coluna.turnOff(); },
                        () -> { if (ac            != null) ac.turnOff(); }
                )));

        // Scenario 3 – Jantar com Amigos
        dc.addScenarioToHouse(houseId, new Scenario("Jantar com Amigos",
                "Ambiente acolhedor para jantar",
                Arrays.asList(
                        () -> { if (lampSala != null) { lampSala.turnOn(); } },
                        () -> { if (coluna   != null) { coluna.turnOn(); } },
                        () -> { if (cortina  != null) { cortina.turnOff(); } }
                )));

        // Scenario 4 – Deitar
        dc.addScenarioToHouse(houseId, new Scenario("Deitar",
                "Prepara a casa para a noite",
                Arrays.asList(
                        () -> { if (lampSala      != null) lampSala.turnOff(); },
                        () -> { if (lamparaQuarto != null) lamparaQuarto.turnOff(); },
                        () -> { if (luzEntrada    != null) luzEntrada.turnOff(); },
                        () -> { if (cortina       != null) cortina.turnOff(); },
                        () -> { if (estore        != null) estore.turnOff(); },
                        () -> { if (coluna        != null) coluna.turnOff(); },
                        () -> { if (ac            != null) ac.turnOn(); }
                )));

        System.out.println("✅ Dados de demonstração carregados com sucesso!");
        System.out.println("   Email: admin@demo.pt | Password: 1234");
    }
}