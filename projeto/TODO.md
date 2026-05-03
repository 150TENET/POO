# DomusControl Project - Implementation Checklist

**Last Updated:** May 3, 2026  
**Deadline:** May 10, 2026 (Code) | June 2-6, 2026 (Presentation)  
**Days to Deadline:** 7 days  
**Total Points Available:** 20 points (Tiers 1-4) + 2 points (Report) = 22 points

---

## 📊 IMPLEMENTATION STATUS OVERVIEW

| Component | Tier | Status | Points | Notes |
|-----------|------|--------|--------|-------|
| **User/House/Room/Device CRUD** | 1 | ✅ DONE | 12 | All entity management complete |
| **Device Operations** | 1 | ✅ DONE | — | Toggle, configure, view, remove all working |
| **Save/Load State** | 1 | ✅ DONE | — | JSON serialization with persistence |
| **Statistics & Metrics** | 2 | ❌ NOT STARTED | 14 | **BLOCKING** - need activation tracking |
| **Automations** | 3 | ⚠️ PARTIAL | 18 | Framework exists, not integrated |
| **Schedules** | 3 | ❌ NOT STARTED | — | Class doesn't exist |
| **Scenarios** | 3 | ❌ NOT STARTED | — | Class doesn't exist |
| **Auto-Suggestion** | 4 | ❌ NOT STARTED | 20 | Optional - lower priority |
| **Testing Framework** | — | ❌ BROKEN | — | **BLOCKING** - Gradle config issue |
| **Report + UML** | — | ❌ NOT STARTED | 2 | **REQUIRED** |

**Current Expected Score:** 12 points (Tier 1 only) → Potential: 48+ points with full implementation

---

## ✅ TIER 1: Basic Entity Management (12 points) - COMPLETE

### Implemented Features
- [x] User system (registration, login, authentication)
- [x] House management (create, list, associate to user)
- [x] Room management (add rooms to house, list rooms)
- [x] Device types (14 types: relays, lamps, smart plugs, speakers, curtains, garage doors, AC, etc.)
- [x] Device operations (turn on/off, toggle, configure level/temperature, remove)
- [x] State persistence (JSON save/load with device states)
- [x] Simulated time system (LocalDateTime, advanceTime method)
- [x] Complete UI workflow (UserMainMenu → HouseMainMenu → RoomsMainMenu → OperateDevice)
- [x] Input validation (error handling for all user inputs)
- [x] Project compilation (./gradlew clean build passes)

### DomusControl Core Methods (All Implemented)
```
turnOnDevice(houseId, roomId, deviceId)
turnOffDevice(houseId, roomId, deviceId)
toggleDevice(houseId, roomId, deviceId)
setDeviceLevel(houseId, roomId, deviceId, level)
getDeviceFromRoom(houseId, roomId, deviceId)
getDeviceInternalFromRoom(houseId, roomId, deviceId)
removeDevice(houseId, roomId, deviceId)
getDeviceIdByName(houseId, roomId, deviceName)
```

**Status:** ✅ READY FOR DEMO - all acceptance criteria met

---

## ❌ TIER 2: Statistics & Persistence (14 points) - NOT STARTED

### Required by Specification (Section 8.2)

**Statistics Methods to Implement:**
- [ ] `getCurrentHouseConsumption(String houseId)` - sum wattage of all ON devices in house
- [ ] `getHouseWithHighestConsumption()` - which house consuming most power right now
- [ ] `getTopDevicesPerHouse(String houseId, int limit)` - top 3 devices by usage (time + activations)
- [ ] `getTopRoomsWithMostDevices(int limit)` - top 3 rooms by device count
- [ ] `calculateDeviceUsageTime(String deviceId)` - total minutes device was ON
- [ ] `getDeviceActivationCount(String deviceId)` - count of ON/OFF toggles
- [ ] **At least 2 additional statistics** (e.g., device with highest consumption, most-used room)

**Infrastructure Needed:**
- [ ] Track device activation count (increment when device state changes)
- [ ] Track device on-time (log when device turns on/off with timestamps)
- [ ] Store metrics in Device or new Statistics class
- [ ] Aggregate consumption across devices in house

**File Persistence:**
- [ ] Binary file save/load (in addition to JSON)
- [ ] Methods: `saveStateToBinary(String filename)`, `loadStateFromBinary(String filename)`

**UI Integration:**
- [ ] Add "View Statistics" menu option in UserMainMenu or HouseMainMenu
- [ ] Display: consumption per house, top devices, top rooms
- [ ] Format output clearly (tables/lists)

**Acceptance Criteria:**
- [ ] All 7+ methods work correctly and return accurate data
- [ ] Statistics visible in UI with formatted output
- [ ] Binary save/load preserves all state
- [ ] Metrics tracked and persisted across sessions

**Estimated Effort:** 2 days

---

## ❌ TIER 3: Automations, Schedules, Scenarios (18 points) - NOT STARTED

### 3A: Automations Integration

**What Exists:**
- Automation class defined
- Condition and Action interfaces exist
- LowTemperatureCondition, MotionCondition partially sketched

**What Needs Implementation:**
- [ ] Add `List<Automation> automations` field to House class
- [ ] Store automations persistently (JSON/binary save/load)

**DomusControl Methods Needed:**
- [ ] `addAutomationToHouse(String houseId, Automation automation)`
- [ ] `removeAutomationFromHouse(String houseId, String automationName)`
- [ ] `listAutomationsForHouse(String houseId)`
- [ ] `evaluateAutomationsForHouse(String houseId)` - check conditions & execute actions

**Implement At Least 2 Automations:**
- [ ] **Automation 1: Low Temperature → Turn On Heater**
  - Condition: AirTemperatureCondition (< 18°C)
  - Action: TurnOnHeaterAction (turn on AirConditioner to 22°C)
  
- [ ] **Automation 2: Motion Detected → Turn On Lights**
  - Condition: MotionCondition (detected = true)
  - Action: TurnOnLightsAction (turn on all lamps to 80%)

**UI Menu:**
- [ ] Option to create new automation (select condition, action, target devices)
- [ ] Option to view automations for house
- [ ] Option to delete automation
- [ ] Test automation (manually trigger)

**Acceptance Criteria:**
- [ ] Automations persist across save/load
- [ ] 2+ automations execute correctly when conditions met
- [ ] UI allows creation/deletion/testing of automations

**Estimated Effort:** 1-2 days

---

### 3B: Schedules (NEW CLASS)

**Schedule Class Structure:**
```java
class Schedule {
  String name;                    // "Wake up", "Go to sleep", etc.
  LocalTime time;                 // 07:00, 22:00, etc.
  boolean recurring;              // true for daily, false for one-time
  Action action;                  // What to execute
  
  boolean isTimeToExecute(LocalDateTime now)  // Check if time matches
  void execute()                               // Run the action
}
```

**Storage:**
- [ ] Store schedules in House: `Map<String, Schedule> schedules` or `List<Schedule> schedules`
- [ ] Persist to JSON/binary

**DomusControl Methods:**
- [ ] `addScheduleToHouse(String houseId, Schedule schedule)`
- [ ] `removeScheduleFromHouse(String houseId, String scheduleName)`
- [ ] `listSchedulesForHouse(String houseId)`
- [ ] `evaluateSchedulesForHouse(LocalDateTime now)` - check & execute triggered schedules

**Implement At Least 4 Schedules:**
- [ ] **07:00 - Wake Up:** Turn on bedroom lights (80%), open curtains, set heater to 22°C
- [ ] **09:00 - Leave Home:** Turn off all lights, close all blinds, close garage door
- [ ] **18:00 - Return Home:** Open all curtains, turn on hallway lights
- [ ] **22:00 - Sleep:** Turn off all lights, close all curtains/blinds, set AC to 18°C

**Acceptance Criteria:**
- [ ] Schedule class compiles and persists correctly
- [ ] Time-based execution logic works (isTimeToExecute accurate)
- [ ] All 4 schedules execute correctly when time matches
- [ ] Schedules persist across save/load

**Estimated Effort:** 1-2 days

---

### 3C: Scenarios (NEW CLASS)

**Scenario Class Structure:**
```java
class Scenario {
  String name;                    // "Sair de Casa", "Acordar", etc.
  String description;             // Brief description
  List<Action> actions;           // Actions to execute in sequence
  
  void execute()                  // Run all actions
}
```

**Storage:**
- [ ] Store scenarios in DomusControl or as static predefined
- [ ] Persist to JSON/binary

**DomusControl Method:**
- [ ] `executeScenario(String houseId, String scenarioName)`

**Implement 4 Predefined Scenarios:**

**1. Acordar (Wake Up)**
- Turn on bedroom lights to 80%
- Open all curtains
- Set temperature to 22°C
- Turn on hallway lights to 60%

**2. Sair de Casa (Leave Home)**
- Turn off all lights in all rooms
- Close all curtains/blinds
- Close garage door
- Ensure heater is OFF

**3. Jantar com Amigos (Dinner with Friends)**
- Set dining room lights to 70% brightness
- Set speakers to 40% volume
- Close dining room blinds (privacy)
- Set temperature to 21°C (comfortable)

**4. Deitar (Sleep)**
- Turn off all lights
- Close all curtains
- Set bedroom temperature to 18°C
- Close all blinds

**Acceptance Criteria:**
- [ ] All 4 scenarios defined and executable
- [ ] Scenario execution correctly affects target devices
- [ ] Scenarios persist across save/load
- [ ] User can trigger scenarios from UI menu

**Estimated Effort:** 1 day

---

### 3D: Time Integration (Required for All Above)

**Current State:**
- Simulated time initialized
- `advanceTime()` method exists but not exposed in UI

**What Needs Implementation:**
- [ ] Initialize simulated time to 07:00 AM on startup
- [ ] **UI Menu Option:** "Advance Time" with options:
  - Advance 1 hour
  - Advance 1 day
  - Jump to specific time (user enters HH:MM)
  
- [ ] **Auto-trigger Logic:**
  - When time advances, automatically check and execute:
    - All schedules matching the new time
    - All automations (check conditions again)
  
- [ ] **Optional:** Display current simulated time in main menu
- [ ] **Optional:** Visual day/night cycle indicator

**Acceptance Criteria:**
- [ ] Time advances correctly when user requests
- [ ] Schedules execute when time reaches trigger time
- [ ] Automations re-evaluated when time changes
- [ ] Time persists across save/load

**Estimated Effort:** Included in schedule/automation implementation

---

## ❌ TIER 4: Auto-Suggestion (20 points) - OPTIONAL

### Overview
Generate automation and schedule suggestions based on user interaction history.

**Features to Implement:**
- [ ] Record user interactions (device operations with timestamp)
- [ ] Pattern detection algorithm (detect recurring patterns like "every day at 9:00, user closes blinds")
- [ ] Generate automation/schedule suggestions
- [ ] UI to accept/reject suggestions
- [ ] Persist accepted suggestions as active automations/schedules

**Minimum Requirements:**
- [ ] Detect at least 2 distinct patterns
- [ ] Suggest 2+ automations or schedules
- [ ] User can accept suggestions (becomes active)
- [ ] Suggestions persist in state

**Estimated Effort:** 1-2 days (only if time permits after Tier 1-3)

**Priority:** LOW - pursue only after all Tier 1-3 complete and tested

---

## 🧪 TESTING & QUALITY ASSURANCE

### Current Blockers
- [ ] **CRITICAL:** Gradle test configuration broken (kotlin-test dependency error)
- [ ] No test classes exist in `src/test/java/`

### Fix Gradle Test Configuration (BLOCKING - 2 hours)
**File to Update:** `app/build.gradle.kts`
```kotlin
// REMOVE if exists:
// kotlin("test")

// ADD:
testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
testRuntimeOnly("org.junit.platform:junit-platform-launcher")

// ADD task configuration:
tasks.withType<Test> {
  useJUnitPlatform()
}
```
**Verify:** `./gradlew test` runs without errors

### Write Unit Tests (4-6 hours)
- [ ] **DeviceTest.java** - device state transitions
  - Test turnOn() / turnOff() / toggle()
  - Test PercentageDevice.setLevel() validation (0-100)
  - Test Lamp.setTemperatureKelvin() validation (2700-4000K)
  - Test AirConditioner temperature validation (16-30°C)

- [ ] **RoomTest.java** - room device management
  - Add device to room
  - List devices in room
  - Get device by ID
  - Remove device from room
  - Verify device is no longer in room

- [ ] **HouseTest.java** - house/room management
  - Add room to house
  - List rooms
  - Get room by ID
  - Verify room storage

- [ ] **DomusControlTest.java** - core workflows
  - Create user
  - Create house
  - Add room
  - Create and add device
  - Toggle device (turnOn/Off)
  - Get device and verify state
  - JSON serialization round-trip test

- [ ] **AutomationTest.java** - automation logic (after Tier 3 implemented)
  - Create condition and verify evaluation
  - Execute automation action
  - Verify automation persists

### Minimum Coverage Target
- [ ] At least 8-12 test methods
- [ ] All core domain classes tested
- [ ] All public methods in DomusControl tested
- [ ] Device state transitions fully covered

---

## 📋 REPORT & DOCUMENTATION (2 points)

### Required Deliverables (Section 9 of Spec)

**Cover Page:**
- [ ] Course: Object-Oriented Programming (LEI + LCC)
- [ ] Group name and member names
- [ ] Group number
- [ ] Photo of group

**Architecture Section:**
- [ ] **UML Class Diagram** - all classes, relationships, inheritance
- [ ] Diagram of layers: UI, Core (DomusControl), Domain (User/House/Room/Device), Persistence
- [ ] Brief description of each layer's responsibility

**Architecture Decisions:**
- [ ] Design patterns used (e.g., Strategy for devices, Command for actions)
- [ ] Class organization and reasoning
- [ ] Key design choices (why Automation as interfaces, why Schedule as separate class, etc.)

**Application Description:**
- [ ] Functional overview (what app does)
- [ ] Device types supported (all 14 types)
- [ ] User flows (login → create house → add devices → operate → statistics → automations)
- [ ] Screenshots or output examples

**Feature Implementation Status:**
- [ ] Table showing Tier 1-4 requirements vs. what's implemented
- [ ] Testing section (what was tested, results)
- [ ] Known limitations or future improvements

**Estimated Effort:** 2-3 hours

---

## 📁 FILE STRUCTURE & WHAT NEEDS WORK

### Core Domain Classes
- [x] `User.java` - DONE
- [x] `House.java` - DONE (needs automations/schedules in Tier 3)
- [x] `Room.java` - DONE
- [x] `Device.java` - DONE (base class for all devices)
- [x] All device type classes - DONE (14 types)
- [ ] `Schedule.java` - **NEEDS TO BE CREATED** (Tier 3)
- [ ] `Scenario.java` - **NEEDS TO BE CREATED** (Tier 3)

### Core Logic
- [x] `DomusControl.java` - DONE (core wrapper, needs statistics methods in Tier 2)
- [x] `Automation.java` - DONE (framework, needs integration in Tier 3)
- [x] `Condition.java` - DONE (interface)
- [x] `Action.java` - DONE (interface)
- [ ] Condition implementations - **PARTIAL** (need more concrete conditions)
- [ ] Action implementations - **PARTIAL** (need device-specific actions)

### UI Layer
- [x] `App.java` - DONE
- [x] `LoginPage.java` - DONE
- [x] `UserMainMenu.java` - DONE (needs statistics/automation menus in Tier 2-3)
- [x] `HouseMainMenu.java` - DONE
- [x] `RoomsMainMenu.java` - DONE
- [x] `CreateDevice.java` - DONE
- [x] `OperateDevice.java` - DONE
- [ ] `StatisticsMenu.java` - **NEEDS TO BE CREATED** (Tier 2)
- [ ] `AutomationMenu.java` - **NEEDS TO BE CREATED** (Tier 3)
- [ ] `ScheduleMenu.java` - **NEEDS TO BE CREATED** (Tier 3)
- [ ] `ScenarioMenu.java` - **NEEDS TO BE CREATED** (Tier 3)

### Persistence
- [x] JSON serialization - DONE
- [ ] Binary serialization - **NEEDS TO BE ADDED** (Tier 2)

### Tests
- [ ] `src/test/java/devices/DeviceTest.java` - **NEEDS TO BE CREATED**
- [ ] `src/test/java/place/RoomTest.java` - **NEEDS TO BE CREATED**
- [ ] `src/test/java/place/HouseTest.java` - **NEEDS TO BE CREATED**
- [ ] `src/test/java/core/DomusControlTest.java` - **NEEDS TO BE CREATED**
- [ ] `src/test/java/core/AutomationTest.java` - **NEEDS TO BE CREATED**

---

## 🎯 EXECUTION TIMELINE (7 days to May 10)

### TODAY - May 3 (2-3 hours)
1. **Fix Gradle test configuration**
   - Edit `app/build.gradle.kts`
   - Remove broken kotlin-test dependency
   - Add JUnit Jupiter 5
   - Run `./gradlew test` (verify no errors)

2. **Write baseline unit tests**
   - Create DeviceTest.java (test device state changes)
   - Create RoomTest.java (test device add/remove/list)
   - Create DomusControlTest.java (test toggle operations)
   - Run tests to validate Tier 1 is solid

### May 4-5 (2 days) - TIER 2 Statistics
- [ ] Add device activation tracking to DomusControl
- [ ] Implement all 7 statistics methods
- [ ] Add binary save/load functionality
- [ ] Create StatisticsMenu.java UI
- [ ] Test all statistics methods

### May 6-7 (2 days) - TIER 3A Automations + 3B Schedules
- [ ] Create Schedule.java class
- [ ] Integrate automations into House
- [ ] Implement 2 concrete automations
- [ ] Implement 4 schedules
- [ ] Add time advancement to UI
- [ ] Create AutomationMenu.java and ScheduleMenu.java

### May 8-9 (2 days) - TIER 3C Scenarios + Polish
- [ ] Create Scenario.java class
- [ ] Implement 4 predefined scenarios
- [ ] Create ScenarioMenu.java UI
- [ ] Wire time advancement to trigger schedules/automations
- [ ] Write additional unit tests

### May 10 (1 day) - Demo Data & Final Polish
- [ ] Create demo_full_state.json with populated data
- [ ] Final compilation check
- [ ] Write report + UML diagram
- [ ] Final test run
- [ ] Verify all saves/loads correctly

---

## 📈 ESTIMATED SCORING

**Tier 1 (Basic - 12 points):** ✅ COMPLETE = **12 points**

**Tier 2 (Statistics - 14 points):** If all methods + binary save/load = **14 points**

**Tier 3 (Advanced - 18 points):** If automations + schedules + scenarios all working = **18 points**

**Tier 4 (Auto-suggest - 20 points):** If implemented = **20 points** (optional, lower priority)

**Report (2 points):** If complete with UML = **2 points**

**Maximum with Tiers 1-3 + Report:** 12 + 14 + 18 + 2 = **46 points** (out of 20 base points - may be curved)

**Realistic Target:** 12 + 14 + 18 + 2 = **46 points** (achievable in 7 days with focus)

---

## ⚠️ CRITICAL SUCCESS FACTORS

1. **Fix Gradle tests TODAY** - blocks everything else
2. **Tier 2 statistics before Tier 3** - simpler feature builds confidence
3. **Tier 3 time integration** - enables schedules + automations
4. **Demo data by May 10** - required for presentation
5. **Final compilation check** - ensure no breaking changes

**We are on track to hit all Tiers 1-3 by deadline!** 🚀


3. Implement Tier 2 Statistics (core methods)
   - Track device activation count (increment when toggleDevice called)
   - Track device on-time (record timestamps when state changes)
   - Implement getCurrentHouseConsumption(houseId) - sum wattage of on devices
   - Implement getTopDevicesPerHouse(houseId) - by activation count
   - Implement getHouseWithHighestConsumption() - compare all houses
   - Add 2-3 custom statistics (e.g., most-used room, device with most uptime)
   - Add UI menu option: "View Statistics" → show results formatted

**MAY 5-9 (4 days):**
4. Implement Tier 3 Advanced
   - Create Schedule class with time-based execution
   - Create Scenario class with 4 predefined scenarios
   - Integrate automations into House (store in List<Automation>)
   - Add UI to create/trigger automations and scenarios
   - Wire simulated time to trigger schedules

**MAY 10 (Deadline):**
5. Polish, demo data, final tests
   - Create demo_full_state.json with real data
   - Final build/test run
   - Prepare for presentation

---

### Why this timeline works:
- ✅ Tier 1 is done (no surprises, just needs test setup)
- ✅ 7 days remaining is enough for Tier 2-3 + demo data
- ✅ Testing first validates that nothing broke
- ✅ Statistics are impressive and quick to implement
- ✅ Scenarios/Schedules are complex but doable in 2 days

**LET'S GO! 🚀**
