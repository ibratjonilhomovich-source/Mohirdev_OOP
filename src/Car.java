import java.math.BigDecimal;

public class Car {
    private String rang;
    private String model;
    private BigDecimal narx;
    private Boolean avtomat;

    public String getRang() {
        return rang;
    }

    public void setRang(String rang) {
        this.rang = rang;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getNarx() {
        return narx;
    }

    public void setNarx(BigDecimal narx) {
        this.narx = narx;
    }

    public Boolean getAvtomat() {
        return avtomat;
    }

    public void setAvtomat(Boolean avtomat) {
        this.avtomat = avtomat;
    }
}
