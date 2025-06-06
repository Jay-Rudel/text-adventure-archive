package Game.Player;

public class Likeable {
    private int king;
    private int goodsMerchants;
    private int smithy;

    private int narrator;

    private double chanceOfPosSpread;
    private double chanceOfNegSpread;

    public Likeable(){
        this.king = 0;
        this.goodsMerchants = 0;
        this.smithy = 0;

        this.narrator = 0;

        this.chanceOfPosSpread = 0.3;
        this.chanceOfNegSpread = 0.3;
    }


    // Actual functions
    public void changeOfLikenessKing(int change){
        king += change;
    }

    public void changeOfLikenessGoodsMercs(int change){
        goodsMerchants += change;
    }

    public void changeOfLikenessSmithy(int change){
        smithy += change;
    }

    public void changeOfLikenessNarrator(int change){
        narrator += change;
    }

    // Setters
    public void setLikableKingScore(int score){
        king = score;
    }

    public void setLikableGoodsMercScore(int score){
        goodsMerchants = score;
    }

    public void setLikableSmithyScore(int score){
        smithy = score;
    }

    public void setLikableNarratorScore(int score){
        narrator = score;
    }

    public void setLikablePosSpreadChance(double chance){
        chanceOfPosSpread = chance;
    }

    public void setLikableNegSpreadChance(double chance){
        chanceOfNegSpread = chance;
    }

    // Getters
    public int getLikableKingScore(){
        return king;
    }

    public int getLikableGoodsMercScore(){
        return goodsMerchants;
    }

    public int getLikableSmithyScore(){
        return smithy;
    }

    public int getLikableNarratorScore(){
        return narrator;
    }

    public double getLikablePosSpreadChance(){
        return chanceOfPosSpread;
    }

    public double getLikableNegSpreadChance(){
        return chanceOfNegSpread;
    }
}