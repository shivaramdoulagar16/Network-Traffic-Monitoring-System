package com.ntms.model;

public class ControlAction {
    private int    controlId;
    private int    adminId;
    private int    alertId;
    private String actionType;
    private String actionTime;
    private String remarks;

    private String adminName;
    private String alertInfo;

    public ControlAction() {}

    public int    getControlId()  { return controlId;  }
    public int    getAdminId()    { return adminId;    }
    public int    getAlertId()    { return alertId;    }
    public String getActionType() { return actionType; }
    public String getActionTime() { return actionTime; }
    public String getRemarks()    { return remarks;    }
    public String getAdminName()  { return adminName;  }
    public String getAlertInfo()  { return alertInfo;  }

    public void setControlId(int c)      { this.controlId  = c; }
    public void setAdminId(int a)        { this.adminId    = a; }
    public void setAlertId(int a)        { this.alertId    = a; }
    public void setActionType(String t)  { this.actionType = t; }
    public void setActionTime(String t)  { this.actionTime = t; }
    public void setRemarks(String r)     { this.remarks    = r; }
    public void setAdminName(String n)   { this.adminName  = n; }
    public void setAlertInfo(String i)   { this.alertInfo  = i; }
}
