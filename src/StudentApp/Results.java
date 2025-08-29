package StudentApp;

public class Results {
    private int roll_no;
    private float maths;
    private float physics;
    private float chemistry;

    public Results(int var1, float var2, float var3, float var4) {
        this.roll_no = var1;
        this.maths = var2;
        this.physics = var3;
        this.chemistry = var4;
    }

    public int getRoll_no() {
        return this.roll_no;
    }

    public float getMaths() {
        return this.maths;
    }

    public float getPhysics() {
        return this.physics;
    }

    public float getChemistry() {
        return this.chemistry;
    }
}
