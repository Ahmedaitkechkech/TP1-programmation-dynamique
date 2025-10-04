package metier;

import dao.IDAO;

public class MetierImp implements Imetier {
    private IDAO dao;

    public void setDao(IDAO dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getvalue() * 2;
    }
}
