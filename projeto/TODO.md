# DomusControl Project TODO (Updated Action Plan)

Last update: 2026-05-02

Deadline:
- Code: May 10, 2026 (8 days remaining)
- Presentation: June 2-6, 2026

---

## QUICK STATUS SUMMARY (UPDATED)

| Tier | Status | Progress | Status Details |
|------|--------|----------|-----------------|
| **Tier 1 (MVP)** | ✅ MOSTLY DONE | 85% | Device ops ready in Room; UI mostly wired; needs OperateDevice impl |
| **Tier 2 (Stats)** | ❌ NOT STARTED | 0% | Tier 1 almost complete - can start soon |
| **Tier 3 (Advanced)** | ❌ NOT STARTED | 0% | Schedule & Scenario classes needed |
| **Tier 4 (Optional)** | ❌ NOT STARTED | 0% | Lower priority |
| **Tests** | ⚠️ BROKEN | 0% | Gradle config + no test files |

### What's Done ✅ (Updated)
- ✅ User CRUD (login, create user)
- ✅ House CRUD (create, list, get)
- ✅ Room CRUD (create, list, get) - via House
- ✅ Device creation (all 14 types available)
- ✅ **Device operations in Room class:** turnOn, turnOff, toggle, listDevices, getDevice
- ✅ JSON save/load with LocalDateTime adapter
- ✅ UI menu structure: HouseMainMenu → RoomsMainMenu → OperateDevice
- ✅ CreateDevice.java fully wired and working
- ✅ Device state model (ON/OFF) unified in Device base class
- ✅ Automation classes (Condition/Action interfaces)
- ✅ devicesTypesList public in DomusControl (for UI dropdown)

### What's Partially Done ⚠️
- ⚠️ **OperateDevice.java** - UI exists but only shows menu, doesn't call any methods
- ⚠️ **Device operation wrapper methods** - Room has them, but DomusControl doesn't expose them to UI yet

### What's MISSING ❌
1. **DomusControl wrapper methods for device operations** (needed for UI to call from OperateDevice)
   - turnOnDevice(houseId, roomId, deviceId)
   - turnOffDevice(houseId, roomId, deviceId)  
   - toggleDevice(houseId, roomId, deviceId)
   - setDeviceLevel(houseId, roomId, deviceId, level) - for PercentageDevice
   - getDeviceFromRoom(houseId, roomId, deviceId) - retrieve device state
   
2. **OperateDevice.java implementation** - needs to call DomusControl methods for:
   - Toggle on/off
   - View device state
   - Set device-specific configs (brightness for Lamp, temperature for AC, etc)
   - Remove device

3. **Input validation in UtilitiesUI** - no bounds checking, can crash on bad input

4. **Gradle test configuration** - kotlin-test dependency broken

5. **Unit tests** - no test files exist

6. **Tier 2 Statistics** - 0 methods implemented

7. **Tier 3 Automations integration** - not wired into House/simulation

8. **Schedule & Scenario classes** - don't exist yet

---

## 1) Must-Fix First (Tier 1 - MVP Completion)

### Domain consistency ✅ ALL DONE

- [x] House ID generation uses UUID
- [x] User stores house IDs (not cloned house objects)
- [x] Device ON/OFF state unified in `Device` base class
- [x] `Automation` with generic `Condition` + `Action` interfaces
- [x] All 14 device types importable and creatable

### UI & Device Operation (85% DONE - Almost MVP Complete!)

**Currently working:**
- [x] User login/registration
- [x] House creation and navigation
- [x] Room creation and navigation  
- [x] Device creation via UI (CreateDevice.java fully functional)
- [x] Device operation methods exist in `Room` class (turnOn, turnOff, toggle)
- [x] UI menu flow: UserMainMenu → HouseMainMenu → RoomsMainMenu → OperateDevice
- [x] devicesTypesList available for UI dropdowns

**Still needed for MVP completion (1-2 days of work):**

1. **Add wrapper methods in DomusControl** for device operations
   - [ ] `public void turnOnDevice(String houseId, String roomId, String deviceId)`
   - [ ] `public void turnOffDevice(String houseId, String roomId, String deviceId)`
   - [ ] `public void toggleDevice(String houseId, String roomId, String deviceId)`
   - [ ] `public void setDeviceLevel(String houseId, String roomId, String deviceId, int level)` - for PercentageDevices
   - [ ] `public Device getDeviceFromRoom(String houseId, String roomId, String deviceId)` - to retrieve device for status display
   - **Why:** These provide a clean API between UI and domain layers. Room already has the implementation.

2. **Implement OperateDevice menu (most critical)**
   - [ ] Uncomment/implement the menu options:
     - Option "1 - Ligar/Desligar" → call DomusControl.toggleDevice()
     - Option "2 - Configurações" → allow device-specific settings (Lamp brightness, AC temp, etc)
     - Option "3 - Ver Estado" → call DomusControl.getDeviceFromRoom() and display status
     - Option "4 - Remover" → call House.removeDeviceFromRoom() or DomusControl.removeDevice()

3. **Add input validation helpers in UtilitiesUI** (prevent crashes)
   - [ ] `public static int validateInt(String prompt, int min, int max)` - with bounds checking
   - [ ] `public static double validateDouble(String prompt, double min, double max)`
   - [ ] `public static String validateFromList(String prompt, ArrayList<String> list)` - safe selection
   - [ ] Update all menu input calls to use these validators

**Tier 1 Acceptance Criteria:**
- [ ] OperateDevice fully implements all 4 menu options (calls real DomusControl methods)
- [ ] Device state changes persist in DomusControl
- [ ] No crashes on invalid input (all input validated)
- [ ] User can: create house → add room → create device → operate device (on/off/settings) → see state
- [ ] Save/load preserves all device states correctly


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

## 8) Priority Order (execution - Realistic Timeline)

**Current status: 8 days to code deadline (May 10)**

Since Tier 1 is 85% done, we can finish MVP and start Tier 2 features!

1. **[CRITICAL - 4 hours]** Add DomusControl wrapper methods for device operations
   - Implement 6 new methods that delegate to Room methods
   - Copy pattern from existing Room.getDevice / Room.turnOnDevice etc
   - Test with quick manual run
   
2. **[CRITICAL - 4-6 hours]** Implement OperateDevice.display() menu fully
   - Wire option "1" (toggle) → call DomusControl.toggleDevice()
   - Wire option "2" (settings) → device-specific UI (brightness for Lamp, temp for AC, etc)
   - Wire option "3" (view state) → display current device state
   - Wire option "4" (remove) → remove device from room
   - Test all 4 options work
   
3. **[HIGH - 2-3 hours]** Add input validation helpers to UtilitiesUI
   - validateInt(min, max), validateDouble(min, max), validateSelection()
   - Use in all menu input calls
   - Test with invalid inputs (out of bounds, non-numeric, etc)
   
4. **[HIGH - 2 hours]** Write quick unit tests (MVP validation)
   - Test Device.turnOn/Off
   - Test Room device operations
   - Test DomusControl wrapper methods
   - Test PercentageDevice level bounds
   
5. **[HIGH - 4 hours]** Fix Gradle test configuration
   - Update build.gradle.kts: remove kotlin-test, add JUnit Jupiter
   - Run `./gradlew test` successfully
   
**After Tier 1 complete (estimated: 2-3 days of focused work):**

6. **[MEDIUM - 2 days]** Implement Tier 2 statistics
   - Add 7+ statistic methods to DomusControl
   - Expose in UI menu
   
7. **[MEDIUM - 2 days]** Implement Tier 3 (Automations + Schedules + Scenarios)
   - Integrate automations into House
   - Create Schedule class
   - Create Scenario class with 4 scenarios
   
**Total realistic timeline:** 
- MVP complete: 2-3 days
- + Tier 2: 2 days  
- + Tier 3: 2 days
- Buffer: 1-2 days before deadline

**Recommended: Focus on items 1-4 TODAY, complete MVP by May 4-5, then add features.**

## 9) THIS WEEK ACTION PLAN (Recommended - 2-3 days to MVP)

**Goal:** Finish Tier 1 MVP (already 85% done!), then start Tier 2-3 features.

### Immediate Task List (Next 2-3 days)

**TODAY/TOMORROW (May 2-3):**

1. **[4 hours]** Add DomusControl wrapper methods
   ```java
   public void turnOnDevice(String houseId, String roomId, String deviceId)
   public void turnOffDevice(String houseId, String roomId, String deviceId)
   public void toggleDevice(String houseId, String roomId, String deviceId)
   public void setDeviceLevel(String houseId, String roomId, String deviceId, int level)
   public Device getDeviceFromRoom(String houseId, String roomId, String deviceId)
   ```
   - Just delegate to House.getRoom() → Room method
   - Mirror the pattern already in Room class
   
2. **[4-6 hours]** Implement OperateDevice.display() fully
   - Uncomment and wire all 4 menu options
   - Test manually: create device → operate device → toggle → see state change
   - ✅ **This completes MVP!**

3. **[2 hours]** Add UtilitiesUI input validation
   - Prevent crashes on bad input
   - Use in menus

4. **[2 hours]** Quick unit tests (verify it works)
   - DeviceTest, RoomTest, basic DomusControlTest
   - Run `./gradlew test` (after fixing Gradle)

5. **[2 hours]** Fix Gradle test config
   - Update build.gradle.kts once and for all

**By May 4-5:** MVP COMPLETE ✅ - Full working demo with device creation & operation

**May 5-10:** Add Tier 2-3 features
- Implement statistics
- Add automations integration  
- Create Schedule & Scenario classes
- Build demo data

---

**WHY THIS WORKS:**
- Tier 1 is 85% done (all hard work done, just need UI wiring)
- Room class already has all device operation methods implemented
- Only need 3-4 simple wrapper methods in DomusControl
- OperateDevice menu already exists, just needs option implementations
- **Realistic:** 2-3 days of actual coding to have a fully working system

**THEN:** 5-7 days to add impressive Tier 2-3 features before May 10 deadline
