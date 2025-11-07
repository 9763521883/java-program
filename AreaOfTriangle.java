public class AreaOfTriangle {
    public static float areaOfTriangle(float base, float height){
        double at = 0.5 * base * height;
        return (float) at;
    }
    public static void main(String[] args) {
        float b = 5;
        float h = 7;
        
        int area = (int) areaOfTriangle(b, h);
        System.err.println(area);
    }
}
