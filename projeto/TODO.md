# DomusControl Project - Presentation Checklist

**Last Updated:** May 9, 2026  
**Code Deadline:** May 10, 2026 (TODAY) ✅  
**Presentation Deadline:** June 2-6, 2026 (24 days)  
**Days to Presentation:** 24 days  
**Total Points Available:** 20 points (Tiers 1-4) + 2 points (Report) = 22 points

---

## 📊 PRESENTATION READINESS STATUS

| Component | Status | Demo Ready | Notes |
|-----------|--------|-----------|-------|
| **Tier 1: CRUD Operations** | ✅ DONE | YES | User/House/Room/Device - fully functional |
| **Tier 2: Statistics** | ⚠️ PARTIAL | NEEDS WORK | Class exists; methods partially implemented |
| **Tier 3: Automations** | ⚠️ PARTIAL | NEEDS WORK | Classes exist (Schedule, Scenario, Automation); integration incomplete |
| **Tier 3: Time System** | ⚠️ PARTIAL | NEEDS WORK | Simulated time exists; UI menu missing |
| **Testing** | ❌ NOT STARTED | NO | No test classes written yet |
| **Report + UML** | ❌ NOT STARTED | NO | **CRITICAL - MUST COMPLETE** |
| **Demo Data** | ⚠️ PARTIAL | NEEDS SETUP | demo_full_state.json with rich example required |

**Expected Presentation Score:** 12-14 points (Tier 1 + partial Tier 2) → **Potential: 46+ points** with full implementation

---

---

## 🎯 PRIORITY ACTION ITEMS FOR PRESENTATION (24 days)

### CRITICAL (Must Complete - 3 days max)

**1. Report + UML Diagram (2 points) - BLOCKS PRESENTATION**
- [ ] Create architecture diagram (PNG/PDF)
  - [ ] UML class diagram with all classes, inheritance, relationships
  - [ ] Layer architecture: UI → Core → Domain → Persistence
  - [ ] Include all 14 device types in diagram
- [ ] Write report document (5-6 pages)
  - [ ] Cover page (group info + photo)
  - [ ] Architecture section with design decisions
  - [ ] Feature implementation status table
  - [ ] Screenshots/output examples
  - [ ] Known limitations and future work

**2. Demo Data Setup (1 day)**
- [ ] Create demo_full_state.json with rich example:
  - 2-3 users with different houses
  - 3+ houses with various rooms
  - All 14 device types represented
  - At least 1 active automation/schedule per house
  - Ready to load and demo immediately

**3. Code Verification (1 day)**
- [ ] Full gradle clean build passes
- [ ] No compilation errors
- [ ] UI menus all functioning
- [ ] Save/Load round-trip works
- [ ] Demo script ready (sequence of actions to show in presentation)

### HIGH PRIORITY (Strong Presentation - 3 days)

**4. Tier 2: Statistics - Core Methods**
- [ ] Implement/verify: `getCurrentHouseConsumption(houseId)`
- [ ] Implement/verify: `getHouseWithHighestConsumption()`
- [ ] Implement/verify: `getTopDevicesPerHouse(houseId, limit)`
- [ ] Implement/verify: `getTopRoomsWithMostDevices(limit)`
- [ ] Implement/verify: `calculateDeviceUsageTime(deviceId)` 
- [ ] Implement/verify: `getDeviceActivationCount(deviceId)`
- [ ] Add 2+ additional custom statistics
- [ ] Wire StatisticsMenu to DomusControl
- [ ] Format statistics output nicely in UI

**5. Tier 3: Time Advancement + Automation Trigger**
- [ ] Add "Advance Time" menu option to UserMainMenu
- [ ] Allow: advance 1 hour, 1 day, jump to time
- [ ] Auto-evaluate schedules when time advances
- [ ] Auto-evaluate automations when time advances
- [ ] Display current simulated time in menu
- [ ] Verify demo data has schedules at accessible times

### MEDIUM PRIORITY (If Time Permits - 2 days)

**6. Tier 3: Complete Automations & Schedules**
- [ ] Ensure Schedule class fully functional and integrated into House
- [ ] Ensure Automation class fully functional and integrated into House
- [ ] Wire AutomationMenu and ScheduleMenu to UI
- [ ] Create at least 2 sample automations
- [ ] Create at least 4 sample schedules
- [ ] Verify persistence (save/load preserves automations + schedules)

**7. Tier 3: Scenarios Validation**
- [ ] Verify Scenario class fully implemented
- [ ] Create 4 predefined scenarios (Wake Up, Leave Home, Dinner, Sleep)
- [ ] Wire ScenarioMenu to UI  
- [ ] Test scenario execution affects devices correctly
- [ ] Verify persistence

### OPTIONAL (If Time Permits - 2+ days)

**8. Testing Framework (Optional but Impressive)**
- [ ] Write 8-10 unit tests for core classes
- [ ] DeviceTest (device state transitions)
- [ ] DomusControlTest (CRUD operations)
- [ ] Statistics tests
- [ ] Run tests and show results in presentation

**9. Tier 4: Auto-Suggestion (20 points - BONUS)**
- [ ] Only if Tiers 1-3 complete and working
- [ ] Implement pattern detection
- [ ] Suggest automations/schedules based on history
- [ ] Accept/reject suggestions in UI

---

## 📋 PRESENTATION DEMO SCRIPT

When presenting, demonstrate this flow to maximize impact:

```
1. LOGIN
   - Show user authentication working
   
2. NAVIGATE HOUSE STRUCTURE  
   - Select house → show rooms → show devices
   - Demonstrate 2-3 different device types
   
3. OPERATE DEVICES (Tier 1 - Core Feature)
   - Toggle binary device (lamp on/off)
   - Set percentage device (brightness to 50%)
   - Show sensor values
   - Demonstrate state persistence
   
4. SHOW STATISTICS (Tier 2 - If Working)
   - View house consumption
   - Show top devices
   - Show top rooms
   
5. ADVANCE TIME (Tier 3 - If Working)
   - Show current simulated time
   - Advance 1 hour
   - Verify schedules trigger
   - Verify automations execute
   
6. TRIGGER AUTOMATION/SCENARIO (Tier 3 - If Working)
   - Manually trigger scenario (e.g., "Leave Home")
   - Show devices update correctly
   
7. SAVE & LOAD
   - Save current state
   - Load and verify same state restored
   
8. SHOW CODEBASE
   - Quick tour of architecture
   - Show UML diagram
   - Highlight key design patterns
```

---

## 📅 PRESENTATION EXECUTION TIMELINE

**Tier 1 Features (All Working):**
- ✅ User system (registration, login, authentication)
- ✅ House/Room/Device CRUD operations
- ✅ All 14 device types implemented
- ✅ Device operations (on/off/toggle, level control, removal)
- ✅ JSON save/load persistence
- ✅ Simulated time system
- ✅ Complete UI workflow (login → house → rooms → devices)
- ✅ Input validation

**Status:** ✅ READY FOR DEMO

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
- [ ] No test classes exist in `src/test/java/`
- [x] Gradle/JUnit 5 test configuration is already in place in `app/build.gradle.kts`

### Write Unit Tests (BLOCKING - 4 to 6 hours)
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

### MAY 10 (TODAY) - Code Submission
- [x] Push final code to repository
- [x] Verify build passes: `./gradlew clean build`
- [x] Note: Code deadline has passed - focus now on presentation

### MAY 10-14 (5 days) - PREPARATION PHASE
**Week 1: Foundation**
1. Day 1-2: Report + UML Diagram (CRITICAL)
   - Create architecture diagrams
   - Write 5-6 page report
   - Review spec section 9 requirements

2. Day 3: Demo Data + Verification
   - Create rich demo_full_state.json
   - Test full save/load cycle
   - Verify all Tier 1 features work

3. Day 4-5: Tier 2 Statistics
   - Complete all statistics methods
   - Wire UI menu
   - Format output for demo

### MAY 15-28 (14 days) - ENHANCEMENT PHASE  
**Week 2-3: Advanced Features**
1. Tier 3 Part A: Time System
   - Add "Advance Time" menu
   - Wire schedule/automation triggers
   - Test with demo data

2. Tier 3 Part B: Automations & Schedules
   - Verify classes fully integrated
   - Create sample automations
   - Create sample schedules
   - Test execution and persistence

3. Tier 3 Part C: Scenarios
   - Complete scenario implementation
   - Wire UI menu
   - Create 4 sample scenarios

4. Testing (Optional but Impressive)
   - Write 8-10 unit tests
   - Show test results

### MAY 29 - JUNE 1 (4 days) - FINAL POLISH
**Pre-Presentation Sprint**
1. Final build verification
2. Create presentation slides
3. Prepare demo script
4. Practice presentation demo
5. Double-check all deliverables

### JUNE 2-6 - PRESENTATION WEEK
- Group presentation (15-20 minutes)
- Demonstrate live demo
- Present architecture & design decisions
- Submit report + UML

---

## 📊 SCORING PROJECTION

**Guaranteed (Tier 1 + Report):** 12 + 2 = **14 points**

**With Tier 2 (Statistics):** 14 + 14 = **28 points** ✅ Feasible

**With Tier 3A (Time + Automations):** 28 + 6 = **34 points** ✅ Highly Feasible

**With Full Tier 3 (Add Schedules + Scenarios):** 34 + 12 = **46 points** 🎯 **TARGET**

**With Testing:** 46 + (bonus) = **47+ points** ⭐ Excellent

**With Tier 4 (Auto-suggest):** 46 + 20 = **66 points** 🚀 Exceptional (if time permits)

**Realistic Presentation Score:** 28-46 points

---

## ✅ WHAT'S ALREADY DONE (Tier 1 - Complete)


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
