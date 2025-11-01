package model;

public class Client {
    private int clientId;
    private String name;
    private String mobile;
    private String workType;
    private double totalAmount;
    private String status;

    public Client() {}

    public Client(int clientId, String name, String mobile, String workType, double totalAmount, String status) {
        this.clientId = clientId;
        this.name = name;
        this.mobile = mobile;
        this.workType = workType;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    // getters and setters
    public int getClientId(){return clientId;}
    public void setClientId(int id){this.clientId = id;}
    public String getName(){return name;}
    public void setName(String n){this.name = n;}
    public String getMobile(){return mobile;}
    public void setMobile(String m){this.mobile = m;}
    public String getWorkType(){return workType;}
    public void setWorkType(String w){this.workType = w;}
    public double getTotalAmount(){return totalAmount;}
    public void setTotalAmount(double a){this.totalAmount = a;}
    public String getStatus(){return status;}
    public void setStatus(String s){this.status = s;}
    @Override
    public String toString(){
        return clientId + " | " + name + " | " + mobile + " | " + workType + " | " + totalAmount + " | " + status;
    }
}

