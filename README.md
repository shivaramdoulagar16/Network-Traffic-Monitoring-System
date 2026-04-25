# Network Traffic Monitoring and Analysis System
## DBMS Project — Java + MySQL (Swing Frontend)

---

## PROJECT STRUCTURE

```
NetworkTrafficSystem/
├── run.sh                          ← ONE-CLICK build & run script
├── sql/
│   └── schema.sql                  ← Run this in MySQL FIRST
├── lib/                            ← Place mysql-connector-j.jar here
├── out/                            ← Compiled .class files go here (auto-created)
└── src/
    └── com/ntms/
        ├── Main.java               ← Entry point
        ├── db/
        │   └── DBConnection.java   ← MySQL connection settings
        ├── model/
        │   ├── Admin.java
        │   ├── Device.java
        │   ├── TrafficLog.java
        │   ├── Alert.java
        │   └── ControlAction.java
        ├── dao/                    ← All INSERT / SELECT / UPDATE / DELETE
        │   ├── AdminDAO.java
        │   ├── DeviceDAO.java
        │   ├── TrafficLogDAO.java
        │   ├── AlertDAO.java
        │   └── ControlActionDAO.java
        └── ui/                     ← Swing GUI panels
            ├── LoginFrame.java
            ├── MainFrame.java
            ├── DashboardPanel.java
            ├── DevicePanel.java
            ├── TrafficLogPanel.java
            ├── AlertPanel.java
            ├── ControlActionPanel.java
            └── AdminPanel.java
```

---

## STEP-BY-STEP SETUP

### STEP 1 — Set up MySQL Database

1. Open **Terminal** on your Mac.
2. Log in to MySQL:
   ```bash
   mysql -u root -p
   ```
   (Press Enter if you have no password set)

3. Run the schema file:
   ```sql
   source /full/path/to/NetworkTrafficSystem/sql/schema.sql
   ```
   Example:
   ```sql
   source /Users/yourname/Desktop/NetworkTrafficSystem/sql/schema.sql
   ```

4. Verify tables were created:
   ```sql
   USE ntms_db;
   SHOW TABLES;
   ```
   You should see: Admin, Device, Traffic_Log, Alert, Control_Action

5. Type `exit` to quit MySQL.

---

### STEP 2 — Configure Database Password

Open this file:
```
src/com/ntms/db/DBConnection.java
```

Find these two lines and edit them:
```java
private static final String USER     = "root";   // your MySQL username
private static final String PASSWORD = "";        // your MySQL password
```

If your MySQL has no password (common on Mac default install), leave PASSWORD as `""`.
If you set a password during MySQL install, put it there: `"yourpassword"`.

---

### STEP 3 — Download MySQL JDBC Driver

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Select "Platform Independent" → Download the ZIP
3. Extract it and find the file named: `mysql-connector-j-8.0.33.jar`
4. Create a folder called `lib` inside `NetworkTrafficSystem/`
5. Copy the `.jar` file into `NetworkTrafficSystem/lib/`

**OR** the `run.sh` script will auto-download it for you (needs internet).

---

### STEP 4 — Build and Run

Open **Terminal**, navigate to the project folder:

```bash
cd /path/to/NetworkTrafficSystem
```

Make the script executable (only needed once):
```bash
chmod +x run.sh
```

Run it:
```bash
./run.sh
```

The app will compile and launch automatically.

---

### STEP 5 — Login

Use these default credentials:
```
Username: admin
Password: admin123
```

---

## HOW THE APP WORKS

### Login Screen
- Enter username and password
- Credentials are verified against the Admin table in MySQL
- Wrong credentials show an error message

### Dashboard Tab
- Shows live counts from the database: how many devices, logs, alerts, actions, admins
- Refreshes every time you open the tab

### Devices Tab
- **View** all devices in a table
- **Add** a new device: fill in Name, MAC, IP → click Add
- **Update** a device: click a row (form fills automatically) → edit → click Update
- **Delete** a device: click a row → click Delete → confirm

### Traffic Logs Tab
- Shows all logs joined with device name and admin name
- **Add** a log: pick device from dropdown, pick admin, type data → Add
- Update and Delete work the same as Devices

### Alerts Tab
- Manage security alerts linked to devices and admins
- Alert types: e.g. DDoS, Unauthorised, Anomaly, etc.
- Full Add / Update / Delete support

### Control Actions Tab
- Record what action was taken in response to an alert
- Link an action to a specific alert using the dropdown
- Action types: e.g. Block IP, Rate Limiting, Notify, Shutdown

### Admins Tab
- Add, update, or delete admin accounts
- Used for user management

---

## MANUAL COMPILE COMMANDS (if not using run.sh)

```bash
# From inside NetworkTrafficSystem/

# Compile
mkdir -p out
find src -name "*.java" > sources.txt
javac -cp lib/mysql-connector-j-8.0.33.jar -d out @sources.txt

# Run
java -cp out:lib/mysql-connector-j-8.0.33.jar com.ntms.Main
```

---

## TROUBLESHOOTING

| Problem | Fix |
|---|---|
| `Communications link failure` | MySQL not running. Start it: `brew services start mysql` |
| `Access denied for user 'root'` | Wrong password in DBConnection.java |
| `Unknown database 'ntms_db'` | schema.sql not run yet. Do Step 1 again |
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | JDBC jar not in lib/ folder |
| App opens but table is empty | Check DB connection; seed data may not have inserted |
| `Permission denied: ./run.sh` | Run `chmod +x run.sh` first |

---

## DATABASE TABLES SUMMARY

| Table | Primary Key | Foreign Keys |
|---|---|---|
| Admin | admin_id | — |
| Device | device_id | — |
| Traffic_Log | log_id | device_id → Device, admin_id → Admin |
| Alert | alert_id | device_id → Device, admin_id → Admin |
| Control_Action | control_id | admin_id → Admin, alert_id → Alert |
