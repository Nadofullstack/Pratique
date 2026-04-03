class ProductElectronique extends Products {
    private int garantie;

    public ProductElectronique(String name, double price, int stock, int garantie) {
        super(name, price, stock);
        this.garantie = garantie;
    }

    public int getGarantie() {
        return garantie;
    }

    public void setGarantie(int garantie) {
        this.garantie = garantie;
    }

}