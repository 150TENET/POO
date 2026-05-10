# 🎯 AUTOMAÇÕES: Sistema de Criação Melhorado

## Mudanças Implementadas

Foram criadas/modificadas as seguintes classes para permitir ao administrador **criar automações a partir de um catálogo pré-definido**:

### 1. **AutomationCatalog.java** (NOVO)
Ficheiro: `core/AutomationCatalog.java`

Fornece um catálogo com 7 automações pré-configuradas que o administrador pode escolher:

1. **Pouca Luz → Liga Lâmpada** (LowLight)
   - Sensor: Sensor de Luz
   - Ação: Ligar lâmpada quando luz < 200 lux
   
2. **Muita Luz → Desliga Lâmpada** (HighLight)
   - Sensor: Sensor de Luz  
   - Ação: Desligar lâmpada quando luz > 500 lux

3. **Chuva Detectada → Fecha Cortina** (Rain)
   - Sensor: Sensor de Chuva
   - Ação: Fechar cortina/estore

4. **Movimento Detectado → Liga Luz** (Motion)
   - Sensor: Sensor de Movimento
   - Ação: Ligar lâmpada

5. **Temperatura Baixa → Liga Aquecimento** (LowTemp)
   - Sensor: Sensor de Temperatura
   - Ação: Ligar AC para aquecer quando temp < 18°C

6. **Temperatura Alta → Liga Arrefecimento** (HighTemp)
   - Sensor: Sensor de Temperatura
   - Ação: Ligar AC para arrefecer quando temp > 26°C

7. **Movimento à Noite → Liga Todas as Luzes** (Motion)
   - Sensor: Sensor de Movimento
   - Ação: Ligar todas as lâmpadas

### 2. **Novas Condições**
Foram criadas as seguintes classes:
- `HighLightCondition.java` - Luz acima de threshold
- `HighTemperatureCondition.java` - Temperatura acima de threshold
- `MotionCondition.java` - Movimento detectado

### 3. **AutomationMenu.java** (MODIFICADO)
Ficheiro: `ui/AutomationMenu.java`

Novo fluxo de criação de automações:

```
1. Apresentar catálogo de 7 automações
2. Utilizador escolhe uma automação
3. Listar sensores disponíveis na casa
4. Utilizador selecciona um sensor
5. Listar atuadores disponíveis na casa
6. Utilizador selecciona um atuador
7. Criar automação automaticamente
```

### 4. **DomusControl.java** (MODIFICADO)
Adicionado método:
- `listRoomIDsInHouse(String houseId)` - Retorna lista de IDs de salas

## 📋 Como Usar

### Passo a Passo:

1. **Login** como administrador
   ```
   email: admin@demo.pt
   password: 1234
   ```

2. **Seleccione uma casa**
   ```
   Opção: 1 (primeira casa)
   ```

3. **Aceda ao menu de Automações**
   ```
   Opção: a (no HouseMainMenu)
   ```

4. **Escolha "Criar nova automação"**
   ```
   Opção: 1
   ```

5. **Seleccione uma automação do catálogo**
   ```
   Ex: 1 (Pouca Luz → Liga Lâmpada)
   ```

6. **Seleccione o sensor a monitorizar**
   ```
   Ex: 1 (Sensor de Luz da Sala de Estar)
   ```

7. **Seleccione o dispositivo a accionar**
   ```
   Ex: 1 (Candeeiro Principal)
   ```

8. **Pronto!** A automação foi criada e aparece na lista

## 🔧 Estrutura de Classes

```
AutomationCatalog
├── AutomationTemplate (inner class)
│   ├── id (String)
│   ├── name (String)
│   ├── description (String)
│   ├── conditionType (String)
│   ├── actionType (String)
│   └── conditionThreshold (double)
│
├── getCatalog() → List<AutomationTemplate>
│
└── createAutomationFromTemplate()
    ├── Recebe: DomusControl, houseId, template, sensorId, actionId
    ├── Procura sensores nas salas da casa
    ├── Procura atuadores nas salas da casa
    ├── Cria Condition apropriada
    ├── Cria Action apropriada
    └── Retorna: Automation completa
```

## 🎯 Benefícios

✅ **Simples**: Administrador não precisa de conhecimento técnico  
✅ **Seguro**: Apenas templates pré-definidos e testados  
✅ **Flexível**: Pode escolher qualquer sensor e atuador na casa  
✅ **Extensível**: Fácil adicionar novos templates ao catálogo  
✅ **Intuitivo**: Interface clara e amigável em português

## 🚀 Próximos Passos (Opcional)

- Adicionar mais templates ao catálogo
- Permitir nomes customizados para automações
- Adicionar presets (ex: "Modo Noturno", "Modo Férias")
- Permitir combinações de condições (AND, OR)
