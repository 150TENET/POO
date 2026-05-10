package core;

import java.util.ArrayList;
import java.util.List;

/**
 * Tier 3 — Scenario Catalog
 *
 * Provides a curated set of predefined scenarios with descriptions.
 * Admins can create new scenarios by selecting templates and confirming.
 *
 * Templates included:
 * 1. Acordar (Wake Up) - Turn on bedroom lights, increase temperature
 * 2. Sair de Casa (Leave Home) - Turn off all lights, close blinds, lock doors
 * 3. Chegar a Casa (Arrive Home) - Turn on entrance lights, unlock doors
 * 4. Jantar com Amigos (Dinner with Friends) - Turn on dining lights, adjust temperature, close blinds
 * 5. Cinema (Movie Night) - Turn off all lights except living room, draw curtains
 * 6. Deitar (Go to Sleep) - Turn off all lights, close blinds, lower temperature
 * 7. Sábado Manhã (Saturday Morning) - Gradual brightness increase, coffee maker
 * 8. Limpeza (Cleaning) - Turn on all lights, open all blinds/doors
 */
public class ScenarioCatalog {

    /**
     * Template for scenario with metadata and suggested actions.
     */
    public static class ScenarioTemplate {
        public final String  id;
        public final String  name;
        public final String  description;
        public final String  actionDescription;

        public ScenarioTemplate(String id, String name, String description, String actionDescription) {
            this.id                  = id;
            this.name                = name;
            this.description         = description;
            this.actionDescription   = actionDescription;
        }
    }

    /**
     * Returns the catalog of scenario templates.
     */
    public static List<ScenarioTemplate> getCatalog() {
        List<ScenarioTemplate> catalog = new ArrayList<>();

        catalog.add(new ScenarioTemplate(
            "wake_up",
            "Acordar",
            "Cenário matinal para acordar confortável.",
            "Liga lâmpadas do quarto, aumenta temperatura"
        ));

        catalog.add(new ScenarioTemplate(
            "leave_home",
            "Sair de Casa",
            "Cenário de segurança ao sair.",
            "Desliga todas as luzes, fecha cortinas, trancar portas"
        ));

        catalog.add(new ScenarioTemplate(
            "arrive_home",
            "Chegar a Casa",
            "Cenário de boas-vindas ao chegar.",
            "Liga luzes da entrada, abre portas inteligentes"
        ));

        catalog.add(new ScenarioTemplate(
            "dinner_guests",
            "Jantar com Amigos",
            "Cenário para receber convidados.",
            "Liga luzes da sala de jantar, ajusta temperatura, fecha cortinas"
        ));

        catalog.add(new ScenarioTemplate(
            "movie_night",
            "Cinema",
            "Cenário para noite de filmes.",
            "Desliga luzes, mantém sala de estar iluminada, fecha cortinas"
        ));

        catalog.add(new ScenarioTemplate(
            "sleep",
            "Deitar",
            "Cenário noturno para descanso.",
            "Desliga todas as luzes, fecha cortinas, baixa temperatura"
        ));

        catalog.add(new ScenarioTemplate(
            "saturday_morning",
            "Sábado Manhã",
            "Cenário relaxado do fim de semana.",
            "Aumento gradual de brilho, máquina de café automática"
        ));

        catalog.add(new ScenarioTemplate(
            "cleaning",
            "Limpeza",
            "Cenário para limpeza da casa.",
            "Liga todas as luzes, abre cortinas e portas"
        ));

        return catalog;
    }

    /**
     * Finds a scenario template by ID.
     */
    public static ScenarioTemplate getTemplateById(String id) {
        for (ScenarioTemplate t : getCatalog()) {
            if (t.id.equals(id)) {
                return t;
            }
        }
        return null;
    }

    /**
     * Creates a scenario from a template (with placeholder action).
     * In a real implementation, this would collect user-selected devices/actions.
     */
    public static Scenario createScenarioFromTemplate(ScenarioTemplate template) {
        // For now, return a scenario with a simple description-based action
        List<Action> actions = new ArrayList<>();
        
        // Add a placeholder action that describes what the scenario does
        actions.add(new Action() {
            @Override
            public void execute() {
                System.out.println("  → " + template.actionDescription);
            }
        });

        return new Scenario(template.name, template.description, actions);
    }
}
