# DomusControl Project TODO (Updated Action Plan)

Last update: 2026-04-27

Deadline:
- Code: May 10, 2026
- Presentation: June 2-6, 2026

## 0) Current Snapshot

Completed recently:
- Fixed house list duplicate display and out-of-bounds issue.
- Added multiple exit aliases in main user menu (`quit`, `exit`, `q`).
- House ID generation uses UUID.
- User now stores house IDs (set-based association), not cloned house objects.
- Device ON/OFF state is unified in `Device` base model.
- Generic automation structure (`Condition` + `Action`) exists in `Automation`.

Main blockers now:
- House menu/device flows are only partially wired.
- `AddDevice` and `OperateDevice` are not connected to real `DomusControl` methods.
- `gradle test` is currently blocked by dependency config (`kotlin-test` unresolved).
- No automated tests yet.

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

### UI completeness (Tier 1)

- [ ] Complete house menu flow.
Done when:
- [x] User can enter house menu and create room.
- [ ] User can add device and operate device from house menu options.
- [ ] Invalid options do not crash program.

- [ ] Complete device operation UI.
Done when:
- [ ] Turn on/off/toggle calls real core methods (not commented placeholders).
- [ ] Device-specific settings can be adjusted (lamp brightness/temp, speakers volume, blinds opening).

- [ ] Improve LoginPage behavior.
Done when:
- [x] Email/password validation message exists and is clear.
- [ ] No null/invalid state after failed login.

- [ ] Improve UtilitiesUI.
Done when:
- [ ] Console clear works safely in Linux/Windows fallback mode.
- [ ] Utility input helpers exist for int/double/range validation.

## 2) Tier 2 - Statistics (Core requirements)

- [ ] Add method: house with highest current consumption.
- [ ] Add method: top 3 most-used devices per house (usage time + activation count).
- [ ] Add method: top 3 rooms with most devices (include house info).
- [ ] Add method: calculate per-device usage time.
- [ ] Add method: track per-device activation count.
- [ ] Add at least 2 extra useful statistics for demo/report.

Done when:
- [ ] Methods are in `DomusControl` (or clear service class), deterministic, and tested.
- [ ] Statistics are visible in UI (not only internal methods).

## 3) Tier 3 - Automations, Schedules, Scenarios

### Automations
- [ ] Implement at least 2 automations with real trigger checks.
- [ ] Ensure automation executes actions on target devices.

### Schedules
- [ ] Create `Schedule` class.
- [ ] Implement time-based execution against simulated time.
- [ ] Define at least 4 schedules.

### Scenarios
- [ ] Create `Scenario` class (not plain string list).
- [ ] Implement scenarios:
- [ ] Sair de Casa
- [ ] Jantar com Amigos
- [ ] Deitar
- [ ] Acordar
- [ ] Execute scenario as a set of device actions.

Done when:
- [ ] Advancing simulated time triggers schedules/automations correctly.
- [ ] All 4 scenarios execute and affect devices as expected.

## 4) Tier 4 - Auto-suggestion

- [ ] Record user interaction history (device operations with timestamp/context).
- [ ] Implement basic pattern detection (repeated actions by time/device).
- [ ] Suggest automations based on patterns.
- [ ] Suggest schedules based on patterns.
- [ ] User can accept/reject suggestions.
- [ ] Accepted suggestions are persisted and active.

## 5) Testing and Demo Data (Required for credibility)

- [ ] Fix Gradle test dependency/configuration so test task runs.
- [ ] Create unit tests for domain logic (`Device`, `Room`, `House`, `DomusControl`).
- [ ] Create integration tests for menu/core flows.
- [ ] Add sample data generator (users, houses, rooms, devices).
- [ ] Build one complete demo scenario save file.
- [ ] Verify save/load preserves full state.

Done when:
- [ ] `./gradlew build` runs tests and reports passing tests.
- [ ] Demo flow can be reproduced from clean start.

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

## 8) Priority Order (execution)

1. Fix `gradle test` dependency/configuration issue so tests can run in CI/local.
2. Add missing `DomusControl` methods for add device / on / off / toggle and wire UI calls.
3. Expand `HouseMainMenu` to include add device + operate device entries.
4. Add robust input validation helpers in `UtilitiesUI` and apply them in all menus.
5. Add first unit tests (`User`, `Device`, `Room`, `DomusControl`) and validate existing completed items.
6. Implement Tier 2 statistics and expose them in UI.
7. Implement Tier 3 execution engine (schedules/scenarios integration).
8. Add demo dataset and finish report/PDF artifacts.

## 9) Next Sprint (recommended)

- [x] Refactor `SmartPlug` to use only `Device.state`.
- [ ] Fix test dependency issue (`kotlin-test`) and make `gradle test` execute.
- [ ] Add missing core methods for device add/on/off/toggle and call them from UI.
- [ ] Expand `HouseMainMenu` with options: add room, add device, operate device, back/exit.
- [ ] Add utility input validators for int/double/range and use them in menu flows.
- [ ] Add first unit tests for `User`, `Device`, `Room`, and `DomusControl`.

## 10) Decision Guide (pick one path for next week)

Path A - Stabilize MVP (recommended now)
- Goal: finish Tier 1 + baseline tests before adding new features.
- Do: items 1-5 in Priority Order.
- Outcome: demoable and testable base system, lower risk before deadline.

Path B - Feature-first
- Goal: start Tier 2/Tier 3 quickly.
- Do: implement statistics + schedules/scenarios before test hardening.
- Risk: integration regressions and weaker demo reliability.

Path C - Hybrid
- Goal: keep momentum on features while reducing immediate risk.
- Do: fix tests + wire device core/UI first, then one Tier 2 statistic, then return to tests.
- Outcome: balanced progress, moderate risk.
