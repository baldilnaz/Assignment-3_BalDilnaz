public class Testing {
    int x, y;

    public Testing(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public int hashCode(){
        return x * 31 + y;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Testing)) return false;
        Testing other = (Testing) o;
        return x == other.x && y == other.y;
    }
}
