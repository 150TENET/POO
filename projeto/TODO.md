# DomusControl Project TODO (Updated Action Plan)

Last update: 2026-04-30

Deadline:
- Code: May 10, 2026 (10 days remaining)
- Presentation: June 2-6, 2026

---

## QUICK STATUS SUMMARY

| Tier | Status | Progress | Key Blocker |
|------|--------|----------|-------------|
| **Tier 1 (MVP)** | ⚠️ IN PROGRESS | 50% | Device operation API & UI wiring |
| **Tier 2 (Stats)** | ❌ NOT STARTED | 0% | Tier 1 must complete first |
| **Tier 3 (Advanced)** | ❌ NOT STARTED | 0% | Schedule & Scenario classes needed |
| **Tier 4 (Optional)** | ❌ NOT STARTED | 0% | Lower priority |
| **Tests** | ⚠️ BROKEN | 0% | Gradle config + no test files |

### What's Done ✅
- House/user/room CRUD operations
- Device creation (all 14 types)
- JSON save/load
- Basic UI menu structure
- Device state model (ON/OFF)
- Automation classes (Condition/Action)

### What's Blocking 🚫
1. **Device operation methods** not in DomusControl (turnOn, turnOff, setLevel)
2. **OperateDevice.java** has commented-out calls
3. **gradle test** fails (kotlin-test dependency broken)
4. **No unit tests** written
5. **No statistics** implementation
6. **No Schedule/Scenario** classes

### Immediate Next Steps (3-4 days to MVP complete)
1. Implement DomusControl device operation API
2. Fix Gradle test configuration
3. Wire UI to real methods
4. Write basic unit tests
5. Deploy working demo before Tier 2 features

---

Deadline:
- Code: May 10, 2026
- Presentation: June 2-6, 2026

## 0) Current Snapshot

✅ Completed recently:
- Fixed house list duplicate display and out-of-bounds issue.
- Added multiple exit aliases in main user menu (`quit`, `exit`, `q`).
- House ID generation uses UUID.
- User now stores house IDs (set-based association), not cloned house objects.
- Device ON/OFF state is unified in `Device` base model.
- Generic automation structure (`Condition` + `Action`) exists in `Automation`.
- **Fixed device type imports** - all 14 device types now importable in DomusControl.
- **Device creation method** now supports all device types (Blinds, Curtain, Lamp, GarageDoor, Sensors, Relay, SmartPlug, Speakers, Heater, AirConditioner, Dehumidifier).

❌ Main blockers now:
- House menu/device flows are only partially wired.
- `OperateDevice` and `CreateDevice` have commented-out calls to DomusControl methods.
- Device operation methods (turnOn, turnOff, setLevel) not yet implemented in DomusControl.
- `gradle test` is currently blocked by dependency config (`kotlin-test` unresolved).
- No automated tests yet.
- No statistics methods (Tier 2 requirement).
- Schedule and Scenario classes not yet created (Tier 3 requirement).
- Automations not integrated into simulation flow (Tier 3).

## 1) Must-Fix First (Standards + Tier 1 blockers)

### Domain consistency (mandatory before new features)

- [x] House ID generation must use UUID (not sequential based on map size).
Done when:
- [x] New house IDs are generated with UUID and never reused.
- [x] Creating/deleting houses does not break future IDs.

- [x] Fix user-house association model (store house IDs in user).
Done when:
- [x] `User` does not keep stale cloned houses as source of truth.
- [ ] House ownership/access is consistent after updates in `DomusControl` (validate with tests).

- [x] Unify device ON/OFF state model.
Done when:
- [x] Only one state model is used (`Device` base state).
- [x] `SmartPlug` and all device types follow the same state logic.

- [x] Refactor `Automation` into generic condition + action structure.
Done when:
- [x] `Automation` stores generic `Condition` and `Action`.
- [ ] Automation is integrated with house/device simulation flow.

- [x] All device types importable and creatable.
Done when:
- [x] DomusControl imports all device subpackages (BinaryDevices, PercentageDevices, Sensors).
- [x] createDevice() switch statement includes all 14 device types.

### UI completeness (Tier 1)

- [ ] Complete house menu flow.
Done when:
- [x] User can enter house menu and create room.
- [ ] **User can add device from house menu options.**
- [ ] **User can operate device (on/off/set level) from house menu options.**
- [ ] Invalid options do not crash program.

- [ ] Complete device operation API (Priority: CRITICAL).
Done when:
- [ ] **DomusControl.turnOnDevice(houseId, roomId, deviceId)** - implemented
- [ ] **DomusControl.turnOffDevice(houseId, roomId, deviceId)** - implemented
- [ ] **DomusControl.toggleDevice(houseId, roomId, deviceId)** - implemented
- [ ] **DomusControl.setDeviceLevel(houseId, roomId, deviceId, level)** - for percentage devices
- [ ] **DomusControl.getDeviceFromRoom(houseId, roomId, deviceId)** - retrieve device
- [ ] **DomusControl.listDevicesInRoom(houseId, roomId)** - list devices

- [ ] Wire UI to use real DomusControl methods.
Done when:
- [ ] OperateDevice.turnOn() calls domusControl.turnOnDevice() (uncomment & implement)
- [ ] OperateDevice.turnOff() calls domusControl.turnOffDevice() (uncomment & implement)
- [ ] CreateDevice integrates with domusControl.createDeviceToRoom()
- [ ] HouseMainMenu includes "Add device" and "Operate device" menu options

- [ ] Improve LoginPage behavior.
Done when:
- [x] Email/password validation message exists and is clear.
- [ ] No null/invalid state after failed login.

- [ ] Improve UtilitiesUI (Priority: HIGH).
Done when:
- [ ] Console clear works safely in Linux/Windows fallback mode.
- [ ] **Utility input helpers exist:** validateInt(min, max), validateDouble(min, max), selectFromListSafe()
- [ ] **All menu input validated** - no crashes on invalid selections or bounds.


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

## 8) Priority Order (execution - by deadline urgency)

**Current status: 10 days to code deadline (May 10)**

1. **[CRITICAL - 1 day]** Fix Gradle test configuration
   - Remove kotlin-test, add JUnit Jupiter, run `./gradlew test`
   
2. **[CRITICAL - 2 days]** Implement DomusControl device operation API
   - Add: turnOnDevice, turnOffDevice, toggleDevice, setDeviceLevel, getDeviceFromRoom, listDevicesInRoom
   - Test each method with unit tests
   
3. **[HIGH - 1 day]** Wire UI to call real DomusControl methods
   - Uncomment OperateDevice calls and implement
   - Implement CreateDevice integration
   - Expand HouseMainMenu with device options
   
4. **[HIGH - 1 day]** Add robust input validation helpers in UtilitiesUI
   - validateInt, validateDouble, selectFromListSafe
   - Apply to all menu flows
   - Test edge cases (invalid input, out of bounds)
   
5. **[HIGH - 1 day]** Write initial unit tests and verify Tier 1 completion
   - DeviceTest, RoomTest, HouseTest, DomusControlTest
   - Confirm all basic operations work
   
6. **[MEDIUM - 2 days]** Implement Tier 2 statistics
   - Add 7+ statistic methods to DomusControl
   - Track device usage (activation count, on-time)
   - Expose in UI menu
   
7. **[MEDIUM - 2 days]** Implement Tier 3 basic (Automations + Time)
   - Integrate automations into House
   - Implement 2 working automations
   - Add simulated time advancement UI
   
8. **[LOW - 2 days]** Implement Tier 3 advanced (Schedules + Scenarios)
   - Create Schedule class with time checking
   - Create Scenario class with 4 predefined scenarios
   - Test execution flow
   
9. **[LOW - 1 day]** Create demo dataset and documentation
   - Build comprehensive demo_full_state.json
   - Add README with usage instructions
   - Prepare UML diagram
   
**Total estimated:** 13 days of work. 3 days buffer before deadline. **Focus on Tier 1 completion first.**

## 9) Next Sprint (This Week - Recommended Path)

**Goal:** Complete Tier 1 + pass first unit tests before implementing Tier 2-3 features.

**Pick ONE of these paths:**

### Path A - MVP Stabilization (RECOMMENDED - Lowest Risk)
**Timeline: 3-4 days of focused work**
1. [ ] Fix Gradle test configuration (day 1)
2. [ ] Implement DomusControl device operation API + unit tests (day 2)
3. [ ] Wire UI calls to real DomusControl methods (day 1)
4. [ ] Add input validation helpers and test edge cases (day 1)
5. **Result:** Demoable, testable MVP with working device control. **Safe** to add features after.

### Path B - Feature-First (Higher Risk - Feature velocity over stability)
**Timeline: 4-5 days**
1. [ ] Implement DomusControl device API (no tests yet)
2. [ ] Wire UI immediately to real methods
3. [ ] Start Tier 2 statistics (house consumption, device usage)
4. [ ] Fix Gradle test and backfill tests for completed features
5. **Result:** More features visible, but risk of integration bugs. **Not recommended** given tight deadline.

### Path C - Balanced Hybrid (Moderate Risk)
**Timeline: 5-6 days**
1. [ ] Fix Gradle test (day 1)
2. [ ] Implement device API + wire UI (day 1-2)
3. [ ] Write tests for device + UI flows (day 1)
4. [ ] Implement 1 Tier 2 statistic + 1 Tier 3 automation as proof-of-concept (day 2-3)
5. **Result:** MVP complete with one advanced feature demo. Moderate risk if timeline slips.

---

**RECOMMENDED:** Choose **Path A** to guarantee a passing, presentable system by May 10.
