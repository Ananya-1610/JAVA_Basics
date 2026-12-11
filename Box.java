class Rectangle {
    int area, SA;
    int perimeter;
    int length, breadth, height;

    void Area(int l, int b) {
        this.length = l;
        this.breadth = b;

        area = length * breadth;

        System.out.println("Area : " + area);
    }

    void Perimeter(int l, int b) {
        this.length = l;
        this.breadth = b;

        perimeter = 2 * (length + breadth);

        System.out.println("Perimeter : " + perimeter);
    }

    void SA(int l, int b, int h) {
        this.length = l;
        this.breadth = b;
        this.height = h;

        SA = 2 * ((length * breadth) +
                  (breadth * height) +
                  (height * length));

        System.out.println("SA : " + SA);
    }
}

class Box extends Rectangle {

    void calculate() {
        //super.Area(4, 7);
        //super.Perimeter(4, 7);
        super.SA(4, 7, 3);
    }

    public static void main(String[] args) {

        Box b = new Box();

        b.calculate();
    }
}