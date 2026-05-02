# DomusControl Project TODO (Updated Action Plan)

Last update: 2026-05-02

Deadline:
- Code: May 10, 2026 (8 days remaining)
- Presentation: June 2-6, 2026

---

## QUICK STATUS SUMMARY (UPDATED - May 3, 2026)

| Tier | Status | Progress | Details |
|------|--------|----------|---------|
| **Tier 1 (MVP)** | ✅ **COMPLETE!** | **100%** | All device ops working, UI fully wired, OperateDevice fully implemented |
| **Tier 2 (Stats)** | ❌ NOT STARTED | 0% | Ready to start after MVP validation |
| **Tier 3 (Advanced)** | ❌ NOT STARTED | 0% | Schedule & Scenario classes needed |
| **Tier 4 (Optional)** | ❌ NOT STARTED | 0% | Lower priority |
| **Tests** | ⚠️ BROKEN | 0% | Gradle config broken; no test files yet |

### What's Done ✅ (TIER 1 COMPLETE!)
- ✅ User CRUD (login, create user, authentication)
- ✅ House CRUD (create, list, get, associate to user)
- ✅ Room CRUD (create, list, get) - via House
- ✅ Device creation (all 14 types available)
- ✅ **Device operations in Room:** turnOn, turnOff, toggle, listDevices, getDevice
- ✅ **DomusControl wrapper methods IMPLEMENTED:**
  - turnOnDevice(), turnOffDevice(), toggleDevice(), setDeviceLevel()
  - getDeviceFromRoom(), getDeviceInternalFromRoom(), getDeviceIdByName()
  - removeDevice()
- ✅ **OperateDevice.java FULLY IMPLEMENTED:**
  - Toggle on/off (calls DomusControl.toggleDevice)
  - View device state (shows name, brand, model, wattage, state, level/temp)
  - Configure device (brightness for PercentageDevices, temp for Lamp & AC)
  - Remove device (calls DomusControl.removeDevice)
- ✅ JSON save/load with LocalDateTime adapter (working)
- ✅ Device state persistence (ON/OFF state saves/loads correctly)
- ✅ Simulated time (initialized, advanceTime method works)
- ✅ UI menu flow complete: UserMainMenu → HouseMainMenu → RoomsMainMenu → OperateDevice
- ✅ CreateDevice.java fully wired and working
- ✅ Device state model (ON/OFF) unified in Device base class
- ✅ Automation framework (Condition/Action interfaces ready)
- ✅ devicesTypesList public in DomusControl
- ✅ **Project compiles successfully** (./gradlew clean build SUCCESSFUL)

### What's MISSING ❌
1. **Gradle test configuration** - kotlin-test dependency broken (need to fix build.gradle.kts)

2. **Unit tests** - no test files exist (src/test/java/org/ empty)

3. **Tier 2 Statistics** - 0 methods implemented:
   - getCurrentHouseConsumption(), getHouseWithHighestConsumption()
   - getTopDevicesPerHouse(), getTopRoomsWithMostDevices()
   - calculateDeviceUsageTime(), getDeviceActivationCount()
   - Need tracking infrastructure (activation counts, usage timestamps)

4. **Tier 3 Automations integration** - Automation classes exist but:
   - Not stored in House
   - No evaluateAutomationsForHouse() method
   - No UI to create/manage automations

5. **Schedule class** - doesn't exist yet
   - Needs: name, LocalTime, recurring flag, Action
   - Needs: isTimeToExecute(), execute()

6. **Scenario class** - doesn't exist yet
   - Needs: name, description, List<Action>
   - Needs 4 predefined scenarios (Acordar, Sair, Jantar, Deitar)

---

## 1) Tier 1 - MVP (COMPLETE ✅)

### Status: 100% DONE

**All acceptance criteria met:**
- [x] OperateDevice fully implements all 4 menu options (calls real DomusControl methods)
- [x] Device state changes persist in DomusControl
- [x] Input validation works (try-catch for NumberFormatException, IllegalArgumentException)
- [x] User can: create house → add room → create device → operate device (on/off/settings) → see state
- [x] Save/load preserves all device states correctly
- [x] Project compiles successfully

### Currently implemented in OperateDevice:
1. **Option "1 - Ligar/Desligar"** ✅
   - Calls domusControl.toggleDevice(houseID, roomID, deviceID)
   - Updates device state immediately
   - Shows success message

2. **Option "2 - Configurações"** ✅
   - PercentageDevices: Set level 0-100 with validation
   - Lamp: Set temperature Kelvin 2700-4000 (with exception handling)
   - AirConditioner: Set target temperature 16-30 (with exception handling)
   - Speakers: Can set volume (via level)
   - Shows validation errors clearly

3. **Option "3 - Ver Estado"** ✅
   - Shows device name, brand, model, wattage
   - Shows current state (Ligado/Desligado)
   - For PercentageDevices: shows level
   - For Lamp: shows temperature Kelvin
   - For AirConditioner: shows target temperature

4. **Option "4 - Remover"** ✅
   - Calls domusControl.removeDevice()
   - Removes device from room
   - Returns to previous menu

### What DomusControl provides:
- [x] turnOnDevice(houseId, roomId, deviceId)
- [x] turnOffDevice(houseId, roomId, deviceId)
- [x] toggleDevice(houseId, roomId, deviceId)
- [x] setDeviceLevel(houseId, roomId, deviceId, level) - for PercentageDevices
- [x] getDeviceFromRoom(houseId, roomId, deviceId) - returns clone for display
- [x] getDeviceInternalFromRoom(houseId, roomId, deviceId) - returns reference for modification
- [x] removeDevice(houseId, roomId, deviceId)
- [x] getDeviceIdByName(houseId, roomId, deviceName)

**MVP is READY FOR DEMO and further feature development!**

---


## 2) Tier 2 - Statistics (Core requirements)

**Status:** Not started. All methods missing.

Add these methods to DomusControl (or StatisticsService class):

- [ ] `getCurrentHouseConsumption(String houseId)` - current wattage draw from all on devices
- [ ] `getHouseWithHighestConsumption()` - which house is using most power right now
- [ ] `getTopDevicesPerHouse(String houseId, int limit)` - most-used devices (by activation count or on-time)
- [ ] `getTopRoomsWithMostDevices(int limit)` - rooms ranked by device count
- [ ] `calculateDeviceUsageTime(String deviceId)` - total minutes/hours device was on
- [ ] `getDeviceActivationCount(String deviceId)` - how many times turned on
- [ ] Add at least 2 more custom statistics (e.g., average device lifespan, peak consumption time, etc.)

**Infrastructure needed:**
- Track device state changes: store events with timestamp, old state, new state
- Aggregate per-device metrics in DomusControl or Device class
- Store activation counts and usage timestamps

**UI exposure:**
- [ ] Add "View Statistics" menu option in UserMainMenu or HouseMainMenu
- [ ] Display results in readable format (table or list)
- [ ] Show per-house and per-device statistics

Done when:
- [ ] All 7+ statistics methods are implemented and tested
- [ ] Methods are deterministic and return correct data
- [ ] Statistics visible in UI menu with formatted output

## 3) Tier 3 - Automations, Schedules, Scenarios

**Status:** Partial. Automation class exists but not integrated. Schedule & Scenario not started.

### Automations (Integration Required)
- [ ] **Store automations in House class:** `List<Automation> automations`
- [ ] **DomusControl methods:**
  - `addAutomationToHouse(String houseId, Automation automation)`
  - `removeAutomation(String houseId, String automationName)`
  - `listAutomations(String houseId)`
  - `evaluateAutomationsForHouse(String houseId)` - run all condition checks
- [ ] **Implement at least 2 working automations:**
  - Automation 1: Low temperature → turn on heater (LowTemperatureCondition + TurnOnHeaterAction)
  - Automation 2: Motion detected → turn on lights (MotionCondition + TurnOnLightsAction)
- [ ] **UI:** Menu to create/view/delete automations per house

Done when:
- [ ] Automation executes actions on target devices
- [ ] Automation persists in saved state
- [ ] At least 2 automations trigger correctly when conditions met

### Schedules (NEW CLASS)
- [ ] **Create:** `core/Schedule.java`
- [ ] **Fields:** String name, LocalTime time, boolean recurring, Action action
- [ ] **Methods:**
  - `isTimeToExecute(LocalDateTime now)` - check if should run now
  - `execute()` - call action
- [ ] **Storage:** In DomusControl: `Map<String, List<Schedule>> schedules`
- [ ] **DomusControl methods:**
  - `addSchedule(String houseId, Schedule schedule)`
  - `removeSchedule(String houseId, String scheduleName)`
  - `listSchedules(String houseId)`
  - `evaluateSchedules(LocalDateTime now)` - check and run triggered schedules
- [ ] **Define at least 4 schedules:**
  - 07:00 Wake-up: turn on lights, open curtains, set heater to 22°C
  - 09:00 Leave home: turn off lights, close blinds, close garage door
  - 18:00 Return home: open curtains, turn on hallway lights
  - 22:00 Sleep: turn off all lights, close curtains, close blinds

Done when:
- [ ] Schedule class compiles and stores properly
- [ ] Time-based checks work correctly
- [ ] 4 example schedules defined and can be executed

### Scenarios (NEW CLASS)
- [ ] **Create:** `core/Scenario.java`
- [ ] **Fields:** String name, String description, List<Action> actions
- [ ] **Methods:** `execute()` - run all actions in sequence
- [ ] **Storage:** Static predefined scenarios or in DomusControl: `Map<String, Scenario> scenarios`
- [ ] **DomusControl method:** `executeScenario(String scenarioName)`
- [ ] **Implement 4 predefined scenarios:**

  1. **Sair de Casa (Leave Home):**
     - Turn off all lights
     - Close all blinds/curtains
     - Close garage door
     - Turn off heater/AC
     
  2. **Jantar com Amigos (Dinner with Friends):**
     - Dim living room lights to 50%
     - Set speakers to 30% volume
     - Close dining room blinds
     - Set temperature to 21°C
     
  3. **Deitar (Go to Sleep):**
     - Turn off all lights
     - Close all curtains
     - Set bedroom temperature to 18°C
     - Turn on night mode sensors (if exist)
     
  4. **Acordar (Wake Up):**
     - Turn on bedroom lights to 80%
     - Open all curtains
     - Set temperature to 22°C
     - Turn on hallway lights

Done when:
- [ ] All 4 scenarios defined and executable
- [ ] Scenario execution affects all target devices correctly
- [ ] Scenarios persist across save/load

### Time Integration (Required for all above)
- [ ] Initialize `simulatedTime` to 07:00 on startup
- [ ] **UI option:** Advance simulated time (e.g., "+1 hour", "+1 day")
- [ ] **Auto-trigger:** When time advances, check and execute:
  - All schedules that match the new time
  - All automations (condition checks)
- [ ] **Simulated day/night cycle** (optional visual enhancement)

Done when:
- [ ] Advancing time to specific hours triggers corresponding schedules/automations
- [ ] All 4 scenarios work as expected
- [ ] Persistent state survives save/load with correct time

## 4) Tier 4 - Auto-suggestion (ADVANCED - Optional if time)

**Status:** Not started. Lower priority, do after Tier 1-3.

- [ ] Record user interaction history (device operation events with timestamp).
- [ ] Implement basic pattern detection (e.g., "every workday at 9:00, user closes blinds").
- [ ] Suggest automations based on detected patterns.
- [ ] Suggest schedules based on detected patterns.
- [ ] User accept/reject suggestion UI.
- [ ] Accepted suggestions persisted and active.

Done when:
- [ ] Pattern detection runs on command
- [ ] At least 2 patterns detected and suggested
- [ ] User can accept suggestions which become active automations

---

## 5) Testing and Demo Data (CRITICAL - Required)

**Status:** Incomplete. Tests framework broken, no tests written.

### A. Fix Gradle Test Configuration (BLOCKING)
- [ ] **Update `app/build.gradle.kts`:**
  - Remove broken `kotlin-test` dependency
  - Add JUnit Jupiter 5: `testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")`
  - Add test runtime: `testRuntimeOnly("org.junit.platform:junit-platform-launcher")`
  - Configure task: `tasks.withType<Test> { useJUnitPlatform() }`
- [ ] **Verify:** `./gradlew test` runs without dependency errors

### B. Write Unit Tests (Minimum Coverage)
- [ ] **DeviceTest.java** - test device state changes, level validation
  - Test Device.turnOn() / turnOff() / switchState()
  - Test PercentageDevice.setLevel() boundaries (0-100)
  - Test Lamp.setTemperatureKelvin() validation (2700-4000K)
  
- [ ] **RoomTest.java** - test room device management
  - Add device, list devices, remove device
  - Verify device retrieval
  
- [ ] **HouseTest.java** - test house/room management
  - Add room, list rooms, get room
  - Verify room storage
  
- [ ] **DomusControlTest.java** - test core workflows
  - Create user, house, room, device
  - Device state changes (on/off)
  - JSON serialization round-trip
  
- [ ] **AutomationTest.java** - test automation logic
  - LowTemperatureCondition evaluation
  - Automation.checkAndExecute() triggers action

### C. Create Demo Data
- [ ] **Generate sample data:**
  - 2-3 demo users with passwords
  - 3-4 houses per user with different addresses
  - 5-8 rooms per house with varied device counts
  - 15-20 devices per house across all types
  - 2-3 automations per house (e.g., heater, lights)
  - 4-6 schedules per house
  - All 4 scenarios defined
  
- [ ] **Save demo state:** `data/demo_full_state.json`
  - Include populated houses, rooms, devices, automations
  - Verify load reproduces exact state

### D. Integration Testing
- [ ] **Create integration test script or test class:**
  - Full user login flow
  - House creation and navigation
  - Device add and operation
  - Save state and reload
  - Verify state consistency

Done when:
- [ ] `./gradlew test` passes all tests
- [ ] Demo data loads successfully
- [ ] Round-trip save/load preserves all state
- [ ] At least 8+ test methods covering core domain

## 6) Report / PDF Checklist (what to deliver)

- [ ] UML class diagram (final architecture).
- [ ] Architecture explanation (UI, Core, Domain, Persistence layers).
- [ ] Requirement coverage table (Tier 1-4: done/partial/missing).
- [ ] Functional examples with screenshots/output snippets.
- [ ] Testing section (what was tested and results).
- [ ] Cover page with required group/course info.

## 7) File-Level Worklist

Core:
- [ ] `app/src/main/java/core/DomusControl.java`
- [ ] `app/src/main/java/core/Automation.java`
- [ ] `app/src/main/java/core/Schedule.java` (new)
- [ ] `app/src/main/java/core/Scenario.java` (new)

Domain:
- [ ] `app/src/main/java/place/House.java`
- [ ] `app/src/main/java/place/Room.java`
- [ ] `app/src/main/java/user/User.java`
- [ ] `app/src/main/java/devices/Device.java`
- [ ] `app/src/main/java/devices/SmartPlug.java`

UI:
- [ ] `app/src/main/java/ui/App.java`
- [ ] `app/src/main/java/ui/LoginPage.java`
- [ ] `app/src/main/java/ui/UserMainMenu.java`
- [ ] `app/src/main/java/ui/HouseMainMenu.java`
- [ ] `app/src/main/java/ui/AddDevice.java`
- [ ] `app/src/main/java/ui/OperateDevice.java`
- [ ] `app/src/main/java/ui/UtilitiesUI.java`

Tests:
- [ ] `app/src/test/java/...` (new test classes)

## 8) Priority Order (execution - NEW TIMELINE)

**Current status: 7 days to code deadline (May 10)**

**AMAZING NEWS: Tier 1 (MVP) is 100% COMPLETE!** ✅

Now we can focus on Tier 2-3 features with confidence.

### Immediate Actions (Next 2-3 days):

1. **[CRITICAL - 2 hours]** Fix Gradle test configuration
   - Update `app/build.gradle.kts`: remove `kotlin-test`, add JUnit Jupiter 5
   - Configure `useJUnitPlatform()` for test task
   - Run `./gradlew test` to verify it works
   
2. **[HIGH - 4-6 hours]** Write baseline unit tests
   - DeviceTest: test turnOn/Off, state changes, level validation
   - RoomTest: test device add/remove/list operations
   - DomusControlTest: test wrapper methods (turnOnDevice, toggleDevice, etc)
   - Goal: validate Tier 1 is rock-solid before adding features

**After tests pass (by May 5):**

3. **[MEDIUM - 2 days]** Implement Tier 2 Statistics
   - Add 7+ statistic methods to DomusControl:
     - getCurrentHouseConsumption(houseId)
     - getHouseWithHighestConsumption()
     - getTopDevicesPerHouse(houseId, limit)
     - getTopRoomsWithMostDevices(limit)
     - calculateDeviceUsageTime(deviceId)
     - getDeviceActivationCount(deviceId)
     - Add 2+ custom statistics
   - Need infrastructure: track device activation count, on-time
   - Expose in UI menu with formatted output

4. **[MEDIUM - 2 days]** Implement Tier 3 Core (Automations integration)
   - Add `List<Automation> automations` to House class
   - Add DomusControl methods:
     - addAutomationToHouse(houseId, automation)
     - evaluateAutomationsForHouse(houseId)
     - listAutomations(houseId)
   - Implement 2 working automations:
     - LowTemperatureCondition → TurnOnHeaterAction
     - MotionCondition → TurnOnLightsAction (or similar)
   - Add UI option to create/manage automations

5. **[MEDIUM - 2 days]** Implement Tier 3 Advanced (Schedules & Scenarios)
   - Create Schedule class (name, LocalTime, recurring, Action)
   - Create Scenario class (name, description, List<Action>)
   - Implement 4 predefined scenarios:
     - Acordar (Wake up): lights on, curtains open, temp 22°C
     - Sair de Casa (Leave): lights off, blinds close, garage close
     - Jantar com Amigos (Dinner): dim lights, close blinds, set temp
     - Deitar (Sleep): all lights off, curtains closed, temp 18°C
   - Wire simulated time advancement to trigger schedules/automations

6. **[LOW - 1 day]** Create demo data and documentation
   - Build demo_full_state.json with populated houses/rooms/devices/automations
   - Verify save/load preserves full state
   - Create README with usage instructions
   - Prepare UML diagram

**Total realistic timeline:**
- Tier 1 complete + tests: **Already done + 1 day (May 3-4)**
- Tier 2 (Statistics): **2 days (May 5-6)**
- Tier 3 (Automations/Schedules/Scenarios): **2-3 days (May 7-9)**
- Demo data + buffer: **1 day (May 10)**

**WE ARE ON TRACK FOR DEADLINE!** 🎉

### Recommended Focus Path:
1. Fix Gradle test (2 hours today)
2. Write 3-4 baseline unit tests (4-6 hours today)
3. Start Tier 2 statistics (tomorrow)
4. Add Tier 3 features (May 5-9)
5. Polish and demo (May 10)

## 9) THIS WEEK ACTION PLAN (Tier 1 Complete - Now for Features!)

**Status: MVP DELIVERED ✅ | Now let's add impressive features!**

### What changed since last update:
- ✅ DomusControl wrapper methods → IMPLEMENTED
- ✅ OperateDevice.display() → FULLY IMPLEMENTED with all options
- ✅ Input validation → IMPLEMENTED (try-catch for errors)
- ✅ Device-specific configs → WORKING (Lamp temp, AC temp, PercentageDevice level)
- ✅ Device state display → COMPLETE (name, brand, model, state, level/temp)
- ✅ Project compiles → SUCCESSFUL (./gradlew clean build)

### Next 3-4 days (May 3-6): Fix tests + Add statistics

**TODAY (May 3) - 2-3 hours:**
1. Fix Gradle test configuration
   - Open `app/build.gradle.kts`
   - Remove `kotlin("test")` if exists
   - Add: `testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")`
   - Add task config: `tasks.withType<Test> { useJUnitPlatform() }`
   - Run: `./gradlew test` (should not error)

2. Write 3-4 quick unit tests (RoomTest, DomusControlTest minimal)
   - Test Room.turnOnDevice / getDevice
   - Test DomusControl.toggleDevice
   - Verify device state changes persist
   - Run tests to validate everything works

**TOMORROW (May 4-5) - 2 days:**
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
