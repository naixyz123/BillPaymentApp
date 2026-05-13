package com.example.billingsystem.Model;
public class Customer {

    public int CUSID;

    public String Fullname;

    public String AddressName;

    public String MobileNo;

    public String getDemand_type() {
        return demand_type;
    }

    public void setDemand_type(String demand_type) {
        this.demand_type = demand_type;
    }

    public String getMobileNo() {
        return MobileNo;
    }

    public void setMobileNo(String mobileNo) {
        MobileNo = mobileNo;
    }

    public String getAddressName() {
        return AddressName;
    }

    public void setAddressName(String addressName) {
        AddressName = addressName;
    }

    public String getFullname() {
        return Fullname;
    }

    public void setFullname(String fullname) {
        Fullname = fullname;
    }

    public int getCUSID() {
        return CUSID;
    }

    public void setCUSID(int CUSID) {
        this.CUSID = CUSID;
    }

    public String demand_type;
}