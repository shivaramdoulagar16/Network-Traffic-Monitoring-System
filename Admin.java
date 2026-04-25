package com.ntms.model;

public class Admin {
    private int adminId;
    private String username;
    private String password;
    private String email;

    public Admin() {}
    public Admin(int adminId, String username, String password, String email) {
        this.adminId  = adminId;
        this.username = username;
        this.password = password;
        this.email    = email;
    }

    public int    getAdminId()  { return adminId;  }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail()    { return email;    }

    public void setAdminId(int adminId)    { this.adminId  = adminId;  }
    public void setUsername(String u)      { this.username = u;        }
    public void setPassword(String p)      { this.password = p;        }
    public void setEmail(String e)         { this.email    = e;        }

    @Override public String toString() { return username; }
}
