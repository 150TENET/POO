# 🎬 EXEMPLO PRÁTICO: Criar Uma Automação

## Cenário
Queres criar uma automação na sala de estar que **liga a lâmpada automaticamente quando a luz ambiente fica baixa** (ex: ao cair da noite).

## Passo-a-Passo Completo

### Passo 1: Iniciar a Aplicação
```bash
./gradlew :app:run
```

Verás:
```
╔══════════════════════════════════╗
║   Bem-vindo ao DomusControl      ║
╚══════════════════════════════════╝

Opções de arranque:
  new     - Iniciar sistema vazio
  <nome>  - Carregar ficheiro JSON existente em data/<nome>.json
```

### Passo 2: Carregar Demo Data
```
Entrada: demo
```

A aplicação carrega os dados de demonstração com:
- 2 utilizadores
- 1 casa (Rua das Flores 10, Lisboa)
- 5 salas com todos os dispositivos

### Passo 3: Login como Administrador
```
===== LOGIN =====
Email: admin@demo.pt
Password: 1234
```

Verás:
```
===== MENU PRINCIPAL =====
Bem-vindo, admin@demo.pt!
Seleccione o numero de uma casa para gerir essa casa
0 - Criar nova casa

1. Rua das Flores 10, Lisboa
```

### Passo 4: Seleccionar a Casa
```
Escolha uma opção: 1
```

Verás o menu da casa:
```
===== MENU DA CASA =====
Morada: Rua das Flores 10, Lisboa
Administrador: admin@demo.pt
Hora simulada: 07:35:20

── Divisões ──
0 - Criar divisão
1. Sala de Estar
2. Quarto Principal
3. Cozinha
4. Entrada
5. Garagem

── Funcionalidades ──
u - Adicionar utilizador à casa
s - Estatísticas
a - Automações
e - Escalonamentos
c - Cenários
t - Avançar tempo
q - Voltar ao menu anterior
```

### Passo 5: Abrir Menu de Automações
```
Escolha uma opção: a
```

Verás:
```
===== AUTOMAÇÕES =====
Casa: Rua das Flores 10, Lisboa

Automações existentes:
1. Pouca Luz → Liga Candeeiro
2. Chuva → Fecha Cortina
3. Temperatura Baixa → Liga AC

1 - Criar nova automação
2 - Avaliar todas as automações agora
3 - Remover automação
0 - Voltar ao menu anterior
────────────────────────────
Escolha uma opção:
```

### Passo 6: Seleccionar "Criar Nova Automação"
```
Escolha uma opção: 1
```

Verás o catálogo:
```
===== CRIAR AUTOMAÇÃO =====

Automações disponíveis:
1. Pouca Luz → Liga Lâmpada
   Quando a luz ambiente cai abaixo de 200 lux, liga a lâmpada automaticamente
2. Muita Luz → Desliga Lâmpada
   Quando a luz ambiente ultrapassa 500 lux, desliga a lâmpada automaticamente
3. Chuva Detectada → Fecha Cortina
   Quando a chuva é detectada, fecha automaticamente a cortina/estore
4. Movimento Detectado → Liga Luz
   Quando há movimento detectado, liga a lâmpada automaticamente (ideal para entrada)
5. Temperatura Baixa → Liga Aquecimento
   Quando a temperatura cai abaixo de 18°C, liga o ar condicionado para aquecer
6. Temperatura Alta → Liga Arrefecimento
   Quando a temperatura ultrapassa 26°C, liga o ar condicionado para arrefecer
7. Movimento à Noite → Liga Todas as Luzes
   Se houver movimento e for noite (pouca luz), liga todas as lâmpadas da sala

Seleccione a automação (número): 
```

### Passo 7: Escolher a Automação
```
Seleccione a automação (número): 1
```

Verás:
```
✓ Selecionada: Pouca Luz → Liga Lâmpada

Sensores disponíveis na casa:
1. Sensor de Luz (ID: sensor-luz-001)
2. Sensor Temperatura (ID: sensor-temp-001)
3. Sensor Movimento (ID: sensor-mov-001)
4. Sensor Chuva (ID: sensor-chuva-001)
5. Sensor Humidade (ID: sensor-hum-001)

Seleccione o sensor (número): 
```

### Passo 8: Escolher o Sensor
```
Seleccione o sensor (número): 1
```

Verás:
```
Dispositivos para accionar (atuadores):
1. Candeeiro Principal (ID: lamp-sala-001) - Sala de Estar
2. Coluna Bluetooth (ID: speakers-001) - Sala de Estar
3. Cortina Sala (ID: curtain-001) - Sala de Estar
4. Lâmpada Quarto (ID: lamp-quarto-001) - Quarto Principal
5. Luz Cozinha (ID: lamp-cozinha-001) - Cozinha
6. Luz Entrada (ID: lamp-entrada-001) - Entrada
7. Luz Garagem (ID: lamp-garagem-001) - Garagem
...

Seleccione o dispositivo a accionar (número): 
```

### Passo 9: Escolher o Atuador
```
Seleccione o dispositivo a accionar (número): 1
```

Verás:
```
✓ Automação "Pouca Luz → Liga Lâmpada" criada com sucesso!

Prima ENTER para continuar...
```

### Passo 10: Verificar a Automação Criada
Ao voltar ao menu de Automações, verás:
```
===== AUTOMAÇÕES =====
Casa: Rua das Flores 10, Lisboa

Automações existentes:
1. Pouca Luz → Liga Candeeiro
2. Chuva → Fecha Cortina
3. Temperatura Baixa → Liga AC
4. Pouca Luz → Liga Lâmpada     ← NOVA!
```

## ✅ Resultado Final

A automação foi criada com sucesso! A partir de agora:

- **Quando** o Sensor de Luz da Sala de Estar detectar luz < 200 lux
- **Então** o Candeeiro Principal da Sala de Estar liga-se automaticamente

## 🎯 Próximas Ações (No Menu)

### Ver Estatísticas da Automação
```
Opção: 2 (Avaliar automações agora)
```
Mostrará se a automação dispara ou não (depende da condição).

### Remover a Automação
```
Opção: 3 (Remover automação)
Seleccione a número: 4
✓ Automação removida.
```

## 💡 Dicas Práticas

1. **Para simular diferentes condições**: 
   - Usa a opção "t" (Avançar tempo) para mudar a hora
   - Isso afeta automaticamente os sensores

2. **Para testar múltiplas automações**:
   - Cria várias com sensores e atuadores diferentes
   - Avança tempo para ver múltiplas dispararem

3. **Para economia de energia**:
   - Cria "Muita Luz → Desliga Lâmpada"
   - Cria "Temperatura Alta → Liga AC"

4. **Para segurança noturna**:
   - Cria "Movimento → Liga Luz" para entrada/garagem
   - Cria "Movimento à Noite → Liga Todas Luzes"

## 🔍 Verificação de Dados

Para ver o que foi salvo, verifica o ficheiro:
```bash
cat app/data/demo.json | grep -A 5 "houseAutomations"
```

Verás a automação em JSON:
```json
"houseAutomations": {
  "house-001": [
    {
      "name": "Pouca Luz → Liga Lâmpada",
      "condition": {
        "type": "LowLightCondition",
        "threshold": 200
      },
      "action": "TurnOnLamp"
    },
    ...
  ]
}
```

## 🎓 O Que Aprendeste

✅ Como o padrão Catalog fornece escolhas predefinidas  
✅ Como o padrão Strategy permite diferentes condições e ações  
✅ Como associar sensores a atuadores dinamicamente  
✅ Como criar objetos complexos de forma intuitiva  
✅ Como manter a segurança do sistema com templates testados

Parabéns! Criaste uma automação completa! 🎉

