package com.ntms.model;

public class Device {
    private int    deviceId;
    private String deviceName;
    private String macAddress;
    private String ipAddress;

    public Device() {}
    public Device(int deviceId, String deviceName, String macAddress, String ipAddress) {
        this.deviceId   = deviceId;
        this.deviceName = deviceName;
        this.macAddress = macAddress;
        this.ipAddress  = ipAddress;
    }

    public int    getDeviceId()   { return deviceId;   }
    public String getDeviceName() { return deviceName; }
    public String getMacAddress() { return macAddress; }
    public String getIpAddress()  { return ipAddress;  }

    public void setDeviceId(int id)       { this.deviceId   = id;   }
    public void setDeviceName(String n)   { this.deviceName = n;    }
    public void setMacAddress(String m)   { this.macAddress = m;    }
    public void setIpAddress(String ip)   { this.ipAddress  = ip;   }

    @Override public String toString() { return deviceName + " (" + ipAddress + ")"; }
}
