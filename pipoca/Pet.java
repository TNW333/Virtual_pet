// Atributos guardam o estado do animal. Métodos dizem o que ele pode fazer.
public class Pet {
    private int saciedade = 64;
    private int energia = 78;
    private int alegria = 82;
    private int higiene = 75;

    public int getSaciedade() { return saciedade; }
    public int getEnergia() { return energia; }
    public int getAlegria() { return alegria; }

    public int getHigiene() { return higiene; }

    public String getHumor() {
        if (energia < 30) {
            return "Com sono";
        }
        if (saciedade < 35) {
            return "Com fome";
        }
        if (higiene < 45) {
            return "Precisando de um banho";
        }
        return "De bom humor";
    }

    public String darBanho() {
        higiene = Math.min(100, higiene + 40);
        return "Banho tomado! A Pipoca ficou limpinha.";
    }

    public String alimentar() {
        saciedade = Math.min(100, saciedade + 25);
        return "Que delícia! A saciedade da Pipoca aumentou.";
    }

    public String brincar() {
        if (energia < 15 || saciedade < 10) {
            return "A Pipoca precisa de comida ou descanso antes de brincar.";
        }
        alegria = Math.min(100, alegria + 20);
        energia -= 15;
        saciedade -= 10;
        higiene = Math.max(0, higiene - 12);
        return "A Pipoca adorou brincar! Agora ela está um pouco mais cansada.";
    }

    public String descansar() {
        energia = Math.min(100, energia + 30);
        return "Depois de uma soneca, a Pipoca recuperou energia.";
    }
}
