package padroesestruturais.decorator;

public class Main {
    public static void main(String[] args) {
        Medicamento medicamento = new MedicamentoBase();
        System.out.println(medicamento.getDescricao() + " = R$" + medicamento.getCusto());

        medicamento = new MedicamentoComReceita(medicamento);
        System.out.println(medicamento.getDescricao() + " = R$" + medicamento.getCusto());

        medicamento = new MedicamentoComDesconto(medicamento);
        System.out.println(medicamento.getDescricao() + " = R$" + medicamento.getCusto());

        medicamento = new MedicamentoComBrinde(medicamento);
        System.out.println(medicamento.getDescricao() + " = R$" + medicamento.getCusto());
    }
}
