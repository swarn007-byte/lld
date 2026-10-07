//food class peform few tasks

// 1.kiss food ko kahne se kitne points milenge

public class Food {
    public enum Type {
        // NORMAL(1), BONUS(5);

        // private final int points;

        private final int points;

        NORMAL(1),
        BONUS(5),
        POISON(-1);

        Type(int points){
            this.points=points;
        }

        public int getPoints(){
            return points;
        }
    }

    // /2. next food item ka object bnao

    private final Position position;
    private final Type type;

    public Food (int row , int col,Type type){
        // 
        this.position=new Position(row,col);
        this.type=Type;
    }

    public Position getPosition(){
        return position;
    }
    public Type gettype(){
        return type;
    }
    public int getpoint(){
        return type.getPoints();
    }
   



}