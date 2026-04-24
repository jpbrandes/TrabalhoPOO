public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        setDia(dia);
        setMes(mes);
        setAno(ano);
    }

    public int getDia() { return dia; }
    public void setDia(int dia) { if (dia > 0 && dia <= 31) { this.dia = dia; }  }

    public int getMes() { return mes; }
    public void setMes(int mes) { if (mes > 0 && mes <= 12) this.mes =  mes; }

    public int getAno() { return ano; }
    public void setAno(int ano) { if (ano >= 1950 && ano <= 2026) this.ano = ano; }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", getDia(), getMes(), getAno());
    }
}