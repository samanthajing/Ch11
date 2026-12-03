public class Hero {
	private int hp, maxHp, power;
	private String name;
	private static int heroCount;
	public Hero(String name, int maxHp, int power) {
		hp = maxHp;
		this.maxHp = maxHp;
		this.name = name;
		this.power = power;
		heroCount++;
	}
	public String getName() {
		return name;
	}
	public int getHp() {
		return hp;
	}
	public int getPower() {
		return power;
	}
	public static int getHeroCount() {
		return heroCount;
	}
	public boolean isDefeated() {
		return hp == 0;
	}
	public void takeDamage(int amount) {
		hp = Math.max(hp-amount, 0);
	}
	public void heal(int amount) {
		if (!isDefeated()) {
			hp = Math.min(hp+amount, maxHp);
		}
	}
	public boolean attack(Hero target) {
		if(isDefeated() || target.name.equals(name)) {
			return false;
		} else {
			target.takeDamage(power);
			return true;
		}
	}
	public String toString() {
		if (isDefeated()) {
			return name + " [DEFEATED]";
		} else {
			 return name + " [HP " + hp + "/" + maxHp + "]";
		 }
	}
}

