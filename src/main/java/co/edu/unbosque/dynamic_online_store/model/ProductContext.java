package co.edu.unbosque.dynamic_online_store.model;

public class ProductContext {

    private boolean DA;
    private boolean DB;
    private boolean OB;
    private boolean VA;
    private boolean VB;
    private boolean MA;
    private boolean MB;
    private boolean TL;
    private boolean PF;
    private boolean EG;
    private boolean DR;
    private boolean GE;

    private boolean increasePrice;
    private boolean decreasePrice;
    private boolean applyDiscount;

    // Getters y setters de los atributos
    public boolean isDA() { return DA; }
    public void setDA(boolean DA) { this.DA = DA; }

    public boolean isDB() { return DB; }
    public void setDB(boolean DB) { this.DB = DB; }

    public boolean isOB() { return OB; }
    public void setOB(boolean OB) { this.OB = OB; }

    public boolean isVA() { return VA; }
    public void setVA(boolean VA) { this.VA = VA; }

    public boolean isVB() { return VB; }
    public void setVB(boolean VB) { this.VB = VB; }

    public boolean isMA() { return MA; }
    public void setMA(boolean MA) { this.MA = MA; }

    public boolean isMB() { return MB; }
    public void setMB(boolean MB) { this.MB = MB; }

    public boolean isTL() { return TL; }
    public void setTL(boolean TL) { this.TL = TL; }

    public boolean isPF() { return PF; }
    public void setPF(boolean PF) { this.PF = PF; }

    public boolean isEG() { return EG; }
    public void setEG(boolean EG) { this.EG = EG; }

    public boolean isDR() { return DR; }
    public void setDR(boolean DR) { this.DR = DR; }

    public boolean isGE() { return GE; }
    public void setGE(boolean GE) { this.GE = GE; }

    // Resultado
    public boolean isIncreasePrice() { return increasePrice; }
    public void setIncreasePrice(boolean increasePrice) { this.increasePrice = increasePrice; }

    public boolean isDecreasePrice() { return decreasePrice; }
    public void setDecreasePrice(boolean decreasePrice) { this.decreasePrice = decreasePrice; }

    public boolean isApplyDiscount() { return applyDiscount; }
    public void setApplyDiscount(boolean applyDiscount) { this.applyDiscount = applyDiscount; }
}
