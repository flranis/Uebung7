package h3;

public class H3_main {
	public static void main(String[] args) {
		
		Mensch m = new Mensch();
		
		m.setName("Shatu");
		System.out.println(m.name);

		m.setGebJahr(2006);
		System.out.println(m.gebJahr);

		m.setAlter();
		System.out.println(m.alter);
	}
}
