package com.ntms.model;

public class Alert {
    private int    alertId;
    private int    deviceId;
    private int    adminId;
    private String alertType;
    private String description;
    private String alertTime;

    private String deviceName;
    private String adminName;

    public Alert() {}

    public int    getAlertId()     { return alertId;     }
    public int    getDeviceId()    { return deviceId;    }
    public int    getAdminId()     { return adminId;     }
    public String getAlertType()   { return alertType;   }
    public String getDescription() { return description; }
    public String getAlertTime()   { return alertTime;   }
    public String getDeviceName()  { return deviceName;  }
    public String getAdminName()   { return adminName;   }

    public void setAlertId(int a)         { this.alertId     = a; }
    public void setDeviceId(int d)        { this.deviceId    = d; }
    public void setAdminId(int ad)        { this.adminId     = ad;}
    public void setAlertType(String t)    { this.alertType   = t; }
    public void setDescription(String d)  { this.description = d; }
    public void setAlertTime(String t)    { this.alertTime   = t; }
    public void setDeviceName(String n)   { this.deviceName  = n; }
    public void setAdminName(String n)    { this.adminName   = n; }
}
