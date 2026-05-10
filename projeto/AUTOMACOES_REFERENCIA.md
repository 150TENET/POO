# 🚀 REFERÊNCIA RÁPIDA - SISTEMA DE AUTOMAÇÕES

## Resumo da Implementação

O sistema de automações foi **completamente refeito** para permitir que o administrador crie automações de forma intuitiva, escolhendo de um catálogo pré-definido.

## 📁 Ficheiros Envolvidos

### Core Logic (Catálogo e Criação)
```
core/
├── AutomationCatalog.java ............. NOVO ✨
│   ├── 7 templates pré-definidos
│   ├── Método createAutomationFromTemplate()
│   └── Enum de tipos de condições/ações
├── Automation.java .................... Existente (não alterado)
├── Condition.java ..................... Interface (não alterada)
├── Action.java ........................ Interface (não alterada)
├── HighLightCondition.java ............ NOVO ✨
├── HighTemperatureCondition.java ...... NOVO ✨
├── MotionCondition.java ............... NOVO ✨
├── LowLightCondition.java ............. Existente
├── LowTemperatureCondition.java ....... Existente
└── RainCondition.java ................. Existente
```

### UI (Menu de Automações)
```
ui/
└── AutomationMenu.java ................ MODIFICADO ✏️
    ├── display() ...................... Novo menu principal
    ├── criarAutomacao() ............... Novo fluxo de criação
    ├── avaliarAutomacoes() ............ Existente (melhorado)
    ├── removerAutomacao() ............. Existente (melhorado)
    ├── listAllSensorsInHouse() ........ Novo método auxiliar
    ├── listAllActuatorsInHouse() ...... Novo método auxiliar
    ├── getDeviceNameFromId() .......... Novo método auxiliar
    ├── isSensor() ..................... Novo método auxiliar
    └── isActuator() ................... Novo método auxiliar
```

### Controlador Principal
```
core/
└── DomusControl.java .................. MODIFICADO ✏️
    └── listRoomIDsInHouse() ........... NOVO método
```

## 🎯 Fluxo de Criação de Automações

```
┌─────────────────────────────────────────┐
│  Menu Principal de Automações           │
│  ────────────────────────────────────   │
│  1. Criar nova automação                │
│  2. Avaliar automações                  │
│  3. Remover automação                   │
│  0. Voltar                              │
└─────────────────────────────────────────┘
                    │
                    ├─→ (Opção 1)
                    │
        ┌───────────▼──────────────┐
        │ Seleccionar Template     │
        │ ──────────────────────── │
        │ 1. Pouca Luz → Lâmpada   │
        │ 2. Muita Luz → Lâmpada   │
        │ 3. Chuva → Cortina       │
        │ 4. Movimento → Luz       │
        │ 5. Temp Baixa → AC       │
        │ 6. Temp Alta → AC        │
        │ 7. Movimento Noite → Luz │
        └───────────┬──────────────┘
                    │
        ┌───────────▼──────────────────┐
        │ Seleccionar Sensor           │
        │ ──────────────────────────── │
        │ 1. Sensor de Luz (Sala)      │
        │ 2. Sensor Temperatura (Quar) │
        │ 3. Sensor Movimento (Entr)   │
        │ 4. Sensor Chuva (Gar)        │
        └───────────┬──────────────────┘
                    │
        ┌───────────▼──────────────────┐
        │ Seleccionar Atuador          │
        │ ──────────────────────────── │
        │ 1. Candeeiro Principal (Sala)│
        │ 2. Lamp Quarto               │
        │ 3. Cortina Sala              │
        │ 4. AC Quarto                 │
        └───────────┬──────────────────┘
                    │
        ┌───────────▼──────────────────┐
        │ ✓ Automação Criada!          │
        │ ──────────────────────────── │
        │ Aparece na lista de          │
        │ automações existentes        │
        └──────────────────────────────┘
```

## 📋 Catálogo de Automações (7 Templates)

### 1. Pouca Luz → Liga Lâmpada
- **Tipo Condição**: LowLight
- **Threshold**: 200 lux
- **Tipo Ação**: TurnOnLamp
- **Ideal para**: Sala de estar, hall

### 2. Muita Luz → Desliga Lâmpada
- **Tipo Condição**: HighLight
- **Threshold**: 500 lux
- **Tipo Ação**: TurnOffLamp
- **Ideal para**: Economizar energia durante o dia

### 3. Chuva → Fecha Cortina
- **Tipo Condição**: Rain
- **Tipo Ação**: CloseCurtain
- **Ideal para**: Proteção de móveis e privacidade

### 4. Movimento → Liga Luz
- **Tipo Condição**: Motion
- **Tipo Ação**: TurnOnLamp
- **Ideal para**: Entrada, garagem (segurança)

### 5. Temperatura Baixa → Liga Aquecimento
- **Tipo Condição**: LowTemp
- **Threshold**: 18°C
- **Tipo Ação**: TurnOnAC
- **Ideal para**: Quarto, sala de estar

### 6. Temperatura Alta → Liga Arrefecimento
- **Tipo Condição**: HighTemp
- **Threshold**: 26°C
- **Tipo Ação**: TurnOnAC
- **Ideal para**: Quarto em dias quentes

### 7. Movimento à Noite → Liga Todas Luzes
- **Tipo Condição**: Motion
- **Tipo Ação**: TurnOnAllLamps
- **Ideal para**: Segurança noturna

## 🛠️ Como Estender o Catálogo

Para adicionar uma nova automação ao catálogo:

### Passo 1: Criar Classe de Condição (se necessária)
```java
public class NovaCondition implements Condition {
    private final Sensor sensor;
    private final double threshold;
    
    public NovaCondition(Sensor s, double t) {
        this.sensor = s;
        this.threshold = t;
    }
    
    @Override
    public boolean evaluate() {
        return sensor != null && sensor.getValue() > threshold;
    }
}
```

### Passo 2: Adicionar ao Catálogo
```java
// Em AutomationCatalog.java
catalog.add(new AutomationTemplate(
    "nova_automacao_id",
    "Nome da Automação",
    "Descrição breve e clara",
    "TipoCondicao",  // ex: "LowLight"
    "TipoAcao",      // ex: "TurnOnLamp"
    10.0             // threshold se aplicável
));
```

### Passo 3: Adicionar Switch Case em createAutomationFromTemplate()
```java
case "NovaCondicao":
    if (sensor instanceof SensorType s) {
        condition = new NovaCondition(s, template.conditionThreshold);
    }
    break;
```

## ✅ Checklist de Testes

- [ ] Aplicação compila sem erros
- [ ] Login funciona (admin@demo.pt / 1234)
- [ ] Menu de Automações abre (opção 'a')
- [ ] Catálogo mostra 7 templates
- [ ] Sensores são listados corretamente
- [ ] Atuadores são listados corretamente
- [ ] Automação é criada com sucesso
- [ ] Automação aparece na lista
- [ ] Avaliar automações funciona
- [ ] Remover automação funciona
- [ ] Save/Load persiste automações

## 📊 Estatísticas da Implementação

| Métrica | Valor |
|---------|-------|
| Ficheiros Criados | 4 (AutomationCatalog + 3 Conditions) |
| Ficheiros Modificados | 2 (AutomationMenu + DomusControl) |
| Linhas de Código Adicionadas | ~500 |
| Templates Pré-definidos | 7 |
| Condições Disponíveis | 6 (Low/High Light, Low/High Temp, Rain, Motion) |
| Ações Disponíveis | 5 (TurnOn/OffLamp, TurnOnAC, CloseCurtain, TurnOnAllLamps) |
| Tempo de Desenvolvimento | ~1-2 horas |

## 🎓 Conceitos de Design Utilizados

1. **Catalog Pattern** - AutomationCatalog fornece lista de templates
2. **Template Method Pattern** - Template define estrutura, createAutomationFromTemplate implementa
3. **Strategy Pattern** - Condições e Ações implementam interfaces
4. **Dependency Injection** - Sensores e atuadores passados ao criar automação
5. **Separation of Concerns** - Menu de UI separado da lógica de criação

## 📚 Documentação Adicional

Vê também:
- `AUTOMACOES_MELHORADO.md` - Documentação detalhada do sistema
- `TODO.md` - Estado geral do projeto

