-- ============================================================
--  Network Traffic Monitoring and Analysis System
--  MySQL Schema  |  Run this FIRST before starting the app
-- ============================================================

CREATE DATABASE IF NOT EXISTS ntms_db;
USE ntms_db;

-- ── Admin ───────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS Admin (
    admin_id   INT          AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL UNIQUE
);

-- ── Device ──────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS Device (
    device_id   INT          AUTO_INCREMENT PRIMARY KEY,
    device_name VARCHAR(100) NOT NULL,
    mac_address VARCHAR(17)  NOT NULL UNIQUE,
    ip_address  VARCHAR(15)  NOT NULL
);

-- ── Traffic_Log ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS Traffic_Log (
    log_id    INT      AUTO_INCREMENT PRIMARY KEY,
    device_id INT      NOT NULL,
    admin_id  INT      NOT NULL,
    log_time  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data      TEXT,
    FOREIGN KEY (device_id) REFERENCES Device(device_id)  ON DELETE CASCADE,
    FOREIGN KEY (admin_id)  REFERENCES Admin(admin_id)    ON DELETE CASCADE
);

-- ── Alert ───────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS Alert (
    alert_id    INT          AUTO_INCREMENT PRIMARY KEY,
    device_id   INT          NOT NULL,
    admin_id    INT          NOT NULL,
    alert_type  VARCHAR(50)  NOT NULL,
    description TEXT,
    alert_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (device_id) REFERENCES Device(device_id) ON DELETE CASCADE,
    FOREIGN KEY (admin_id)  REFERENCES Admin(admin_id)   ON DELETE CASCADE
);

-- ── Control_Action ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS Control_Action (
    control_id  INT          AUTO_INCREMENT PRIMARY KEY,
    admin_id    INT          NOT NULL,
    alert_id    INT,
    action_type VARCHAR(100) NOT NULL,
    action_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    remarks     TEXT,
    FOREIGN KEY (admin_id)  REFERENCES Admin(admin_id) ON DELETE CASCADE,
    FOREIGN KEY (alert_id)  REFERENCES Alert(alert_id) ON DELETE SET NULL
);

-- ── Seed Data ───────────────────────────────────────────────
INSERT IGNORE INTO Admin (username, password, email) VALUES
  ('admin',  'admin123',  'admin@ntms.com'),
  ('jdoe',   'pass123',   'jdoe@ntms.com');

INSERT IGNORE INTO Device (device_name, mac_address, ip_address) VALUES
  ('Router-01',  'AA:BB:CC:DD:EE:01', '192.168.1.1'),
  ('Switch-02',  'AA:BB:CC:DD:EE:02', '192.168.1.2'),
  ('Server-03',  'AA:BB:CC:DD:EE:03', '192.168.1.10');

INSERT IGNORE INTO Traffic_Log (device_id, admin_id, data) VALUES
  (1, 1, 'Normal HTTP traffic — 1.2 MB'),
  (2, 1, 'High bandwidth usage detected'),
  (3, 2, 'SSH login attempt from external IP');

INSERT IGNORE INTO Alert (device_id, admin_id, alert_type, description) VALUES
  (1, 1, 'DDoS',          'Unusual spike in inbound packets'),
  (3, 2, 'Unauthorised',  'Failed SSH from 203.0.113.5');

INSERT IGNORE INTO Control_Action (admin_id, alert_id, action_type, remarks) VALUES
  (1, 1, 'Block IP',      'Blocked 203.0.113.5 at firewall'),
  (2, 2, 'Rate Limiting', 'Applied rate limit on port 22');
