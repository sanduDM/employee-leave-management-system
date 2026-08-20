package Model;


public class Department {
    private int deptId;
    private String deptName;
    private String telNo;
    private String deptHead;

    public Department() {

    }

    public Department(int id, String name, String tel, String head) {
        this.deptId = id;
        this.deptName = name;
        this.telNo = tel;
        this.deptHead = head;
    }

    // getters / setters
    public int getDeptId() {
        return deptId;
    }
    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
    public String getDeptName() {
        return deptName;
    }
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    public String getTelNo() {
        return telNo;
    }
    public void setTelNo(String telNo) {
        this.telNo = telNo;
    }
    public String getDeptHead() {
        return deptHead;
    }
    public void setDeptHead(String deptHead) {
        this.deptHead = deptHead;
    }
}
