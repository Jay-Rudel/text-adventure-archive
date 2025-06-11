package Game.Enemy;

public class Enemy{
        private boolean isAlive;
        private String enemyName;
        private int hp;
        private int damage;
        private int type; //0: low, 1: mid, 2: high, 3: boss, 4: loading
        private double damageResistance;
        private String weakness;

        public Enemy(){
            this.isAlive = true;
            this.enemyName = "";
            this.hp = 0;
            this.damage = 0;
            this.type = 4;
            this.damageResistance = 0;
            this.weakness = "None";
        }

        public void setIsEnemyAlive(boolean status){
            isAlive = status;
        }

        public void setEnemyName(String name){
            enemyName = name;
        }

        public void setEnemyHP(int health){
            hp = health;
        }

        public void setEnemyDamge(int damage){
            this.damage = damage;
        }

        /**
         * @param type 0: low, 1: mid, 2: high, 3: boss
         */
        public void setEnemyType(int type){
            this.type = type;
        }

        public void setEnemyDmgResist(double dmgResist){
            damageResistance = dmgResist;
        }

        public void setEnemyWeakness(String type){
            weakness = type;
        }

        // Getters

        public boolean getIsEnemyAlive(){
            return isAlive;
        }

        public String getEnemyName(){
            return enemyName;
        }

        public String getEnemyWeakness(){
            return weakness;
        }

        public int getEnemyHP(){
            return hp;
        }

        public int getEnemyDamage(){
            return damage;
        }

        public int getEnemyType(){
            return type;
        }

        public double getEnemDmgResist(){
            return damageResistance;
        }
}