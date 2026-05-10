package core;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Catalog of predefined schedule templates for common smart home routines.
 * 
 * Schedules run at specific times of day and execute an action.
 * Unlike automations (which trigger based on sensor conditions),
 * schedules are time-based and deterministic.
 */
public class ScheduleCatalog {

    /**
     * Represents a schedule template with predefined configuration.
     */
    public static class ScheduleTemplate implements Serializable {
        public final String    id;
        public final String    name;
        public final String    description;
        public final LocalTime time;
        public final boolean   recurring;
        public final String    actionDescription;

        public ScheduleTemplate(String id, String name, String description, 
                                LocalTime time, boolean recurring, 
                                String actionDescription) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.time = time;
            this.recurring = recurring;
            this.actionDescription = actionDescription;
        }
    }

    /**
     * Returns the catalog of predefined schedule templates.
     */
    public static List<ScheduleTemplate> getCatalog() {
        List<ScheduleTemplate> catalog = new ArrayList<>();

        // Morning routine
        catalog.add(new ScheduleTemplate(
            "morning_lights",
            "Manhã → Liga Todas as Luzes",
            "Todas as manhãs às 07:00, liga todas as lâmpadas da casa para acordar",
            LocalTime.of(7, 0),
            true,
            "Ligar dispositivo de luz"
        ));

        // Morning heating
        catalog.add(new ScheduleTemplate(
            "morning_heat",
            "Manhã → Liga Aquecimento",
            "Todas as manhãs às 06:30, liga o ar condicionado para aquecer antes de acordar",
            LocalTime.of(6, 30),
            true,
            "Ligar ar condicionado"
        ));

        // Evening routine
        catalog.add(new ScheduleTemplate(
            "evening_lights",
            "Noite → Liga Luzes Sala",
            "Todas as noites às 18:00, liga as luzes da sala de estar",
            LocalTime.of(18, 0),
            true,
            "Ligar dispositivo de luz"
        ));

        // Bedtime routine
        catalog.add(new ScheduleTemplate(
            "bedtime_lights",
            "Dormir → Desliga Todas as Luzes",
            "Todas as noites às 23:00, desliga automaticamente todas as lâmpadas",
            LocalTime.of(23, 0),
            true,
            "Desligar dispositivo de luz"
        ));

        // Cooling at night
        catalog.add(new ScheduleTemplate(
            "night_cooling",
            "Noite → Arrefecimento",
            "Todas as noites às 22:00, liga o ar condicionado para manter temperatura confortável",
            LocalTime.of(22, 0),
            true,
            "Ligar ar condicionado"
        ));

        // Work time routine
        catalog.add(new ScheduleTemplate(
            "work_time",
            "Saída de Casa → Desliga Tudo",
            "Todos os dias às 08:30, desliga luzes e dispositivos quando sai de casa",
            LocalTime.of(8, 30),
            true,
            "Desligar todos os dispositivos"
        ));

        // Return home routine
        catalog.add(new ScheduleTemplate(
            "arrive_home",
            "Chegada → Liga Entrada",
            "Todos os dias às 18:30, liga a luz da entrada para receber",
            LocalTime.of(18, 30),
            true,
            "Ligar dispositivo de luz"
        ));

        // Lunch time
        catalog.add(new ScheduleTemplate(
            "lunch_time",
            "Almoço → Liga Cozinha",
            "Todos os dias ao meio-dia (12:00), liga as luzes da cozinha",
            LocalTime.of(12, 0),
            true,
            "Ligar dispositivo de luz"
        ));

        return catalog;
    }

    /**
     * Finds a schedule template by ID.
     */
    public static ScheduleTemplate getTemplateById(String id) {
        return getCatalog().stream()
            .filter(t -> t.id.equals(id))
            .findFirst()
            .orElse(null);
    }
}
