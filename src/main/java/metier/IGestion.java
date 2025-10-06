package metier;

import dao.ICalcul;

public interface IGestion {
    public double calcul();
    public void setCal(ICalcul cal);

}
