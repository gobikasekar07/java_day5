public class User{
 String id;
 String name;
 String address;
 String pnum;

public User()
{

}

    public User(String address, String id, String name, String pnum) {
        this.address = address;
        this.id = id;
        this.name = name;
        this.pnum = pnum;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPnum() {
        return pnum;
    }

    public void setPnum(String pnum) {
        this.pnum = pnum;
    }

    

}