# DomusControl Project TODO

**Deadline:** May 10, 2026 (code), June 2-6, 2026 (presentation)

---

## ✅ COMPLETED

- [x] Core entity classes (User, StandardUser, Administrator, House, Room, Device)
- [x] Device types (Lamp, Relay, Blinds, Speakers)
- [x] File I/O (binary save/load in DomusControl)
- [x] Time simulation (tempoSimulado, avancarTempo)
- [x] Basic app scaffolding (App.java, LoginPage, UtilitiesUI)

---

## 🔨 IN PROGRESS

- [ ] Implement device operations UI (turn on/off, adjust settings)
- [ ] Create complete UI menu system

---

## ⏳ TODO - TIER 1 (Base - 12 pts max)

### UI & Entity Management
- [ ] UI menus for creating users
- [ ] UI menus for creating houses
- [ ] UI menus for creating rooms in houses
- [ ] UI menus for creating devices in rooms
- [ ] House ID generation (currently missing)
- [ ] Fix user-house association (associateHouseToUser is incomplete)
- [ ] Device operation UI interface
- [ ] Complete LoginPage implementation
- [ ] Complete UtilitiesUI implementation

---

## ⏳ TODO - TIER 2 (Statistics - 14 pts max)

- [ ] Add method: find house with highest consumption
- [ ] Add method: find top 3 most-used devices per house (by time and activations)
- [ ] Add method: find top 3 rooms with most devices (with house info)
- [ ] Add method: calculate device usage time
- [ ] Add method: track device activation count
- [ ] Add other relevant statistics methods

---

## ⏳ TODO - TIER 3 (Automations/Schedules/Scenarios - 18 pts max)

### Automations
- [ ] Create `Automation` class
- [ ] Implement condition checking (rain detection, light level)
- [ ] Implement action execution (close blinds, turn on light)
- [ ] Create at least 2 test automations
- [ ] Test automation triggering

### Schedules
- [ ] Create `Schedule` class
- [ ] Implement time-based rules (lights on at HH:mm)
- [ ] Define at least 4 schedules
- [ ] Test schedule triggering at simulated times

### Scenarios
- [ ] Create `Scenario` class (proper implementation, not just strings)
- [ ] Create 4 named scenarios:
  - "Sair de Casa" (Leave House)
  - "Jantar com Amigos" (Dinner with Friends)
  - "Deitar" (Bedtime)
  - "Acordar" (Wake Up)
- [ ] Implement scenario execution (multiple device actions)
- [ ] Test all 4 scenarios

---

## ⏳ TODO - TIER 4 (Auto-suggestion - 20 pts max)

- [ ] Track user interactions with devices (interaction history)
- [ ] Implement pattern recognition algorithm
- [ ] Generate automation suggestions based on patterns
- [ ] Generate schedule suggestions based on patterns
- [ ] User can accept/reject suggestions
- [ ] Add accepted suggestions to their definitions

---

## ⏳ TODO - Testing & Demo

- [ ] Create test data (sample house, rooms, devices, users)
- [ ] Populate with realistic scenarios
- [ ] Test all Tier 1-3 features
- [ ] Save test state to file
- [ ] Create demo save file for presentation

---

## ⏳ TODO - Report (2 pts, included above)

- [ ] Create class diagram (UML)
- [ ] Write architecture description
- [ ] Describe application functionality with examples
- [ ] Add cover page (course, group name, number, photo)
- [ ] Compile final report

---

## Key Classes to Create/Modify

### New Classes Needed
- `Automation` — conditions & actions
- `Schedule` — time-based rules
- `Scenario` — bundle of device actions
- (Optional) `Condition`, `Action` interfaces for extensibility

### Files Needing Work
- `App.java` — main menu system
- `LoginPage.java` — login flow
- `UtilitiesUI.java` — helper UI methods
- `DomusControl.java` — add statistics methods
- `House.java` — add ID generation logic (UUID)
- `User.java` — fix house association

---

## Priority Order

1. **Complete Tier 1** (UI + entity management)
2. **Implement Tier 2** (statistics)
3. **Implement Tier 3** (automations, schedules, scenarios)
4. **Implement Tier 4** (auto-suggestion)
5. **Create test data** and demo file
6. **Write report**
