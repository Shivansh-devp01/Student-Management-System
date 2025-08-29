package StudentApp;
public class Students {
    private int rollno;
    private String name;
    private String course;
    private String email;

    public Students(int var1, String var2, String var3, String var4) {
        this.rollno = var1;
        this.name = var2;
        this.course = var3;
        this.email = var4;
    }

    public int getRollno() {
        return this.rollno;
    }

    public String getName() {
        return this.name;
    }

    public String getCourse() {
        return this.course;
    }

    public String getEmail() {
        return this.email;
    }
}
