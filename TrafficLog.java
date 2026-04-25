package com.ntms.model;

public class TrafficLog {
    private int    logId;
    private int    deviceId;
    private int    adminId;
    private String logTime;
    private String data;

    // display helpers
    private String deviceName;
    private String adminName;

    public TrafficLog() {}
    public TrafficLog(int logId, int deviceId, int adminId, String logTime, String data) {
        this.logId    = logId;
        this.deviceId = deviceId;
        this.adminId  = adminId;
        this.logTime  = logTime;
        this.data     = data;
    }

    public int    getLogId()     { return logId;     }
    public int    getDeviceId()  { return deviceId;  }
    public int    getAdminId()   { return adminId;   }
    public String getLogTime()   { return logTime;   }
    public String getData()      { return data;      }
    public String getDeviceName(){ return deviceName;}
    public String getAdminName() { return adminName; }

    public void setLogId(int l)       { this.logId    = l; }
    public void setDeviceId(int d)    { this.deviceId = d; }
    public void setAdminId(int a)     { this.adminId  = a; }
    public void setLogTime(String t)  { this.logTime  = t; }
    public void setData(String d)     { this.data     = d; }
    public void setDeviceName(String n){ this.deviceName = n; }
    public void setAdminName(String n) { this.adminName  = n; }
}
