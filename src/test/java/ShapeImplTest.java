import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ShapeImplTest {
    ShapeImpl.Shape[] v;

    @Before
    public void setUp() throws Exception {
        this.v = new ShapeImpl.Shape[4];

        v[0] = new ShapeImpl.Rectangle(5, 3);
        v[1] = new ShapeImpl.Circle(5);
        v[2] = new ShapeImpl.Square(5);
        v[3] = new ShapeImpl.Circle(120);
    }

    @After
    public void tearDown() {
        this.v = null;
    }

    @Test
    public void testArea0() throws Exception {
        Assert.assertEquals(15, this.v[0].area(), 1e-9);
    }

    @Test
    public void testArea1() throws Exception {
        Assert.assertEquals(Math.PI * 5 * 5, this.v[1].area(), 1e-9);
    }

    @Test
    public void testArea2() throws Exception {
        Assert.assertEquals(25, this.v[2].area(), 1e-9);
    }

    @Test
    public void testArea3() throws Exception {
        Assert.assertEquals(Math.PI * 120 * 120, this.v[3].area(), 1e-9);
    }

    @Test
    public void testSum() throws Exception {
        double  sum = 5*3 + Math.PI*5*5 + 5*5 + Math.PI*120*120;
        Assert.assertEquals(sum, ShapeImpl.sum(this.v), 1e-9);
    }

    @Test
    public void testSort() throws Exception {
        ShapeImpl.sort(this.v);
        Assert.assertEquals(15, this.v[0].area(), 1e-9);
        Assert.assertEquals(25, this.v[1].area(), 1e-9);
        Assert.assertEquals(Math.PI*5*5, this.v[2].area(), 1e-9);
        Assert.assertEquals(Math.PI*120*120, this.v[3].area(), 1e-9);
    }
}





















