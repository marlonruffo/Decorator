package padroesestruturais.decorator;

public class MedicamentoComDesconto extends MedicamentoDecorator {

    public MedicamentoComDesconto(Medicamento medicamento) {
        super(medicamento);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Desconto aplicado";
    }

    @Override
    public float getCusto() {
        return super.getCusto() - 3.0f;
    }
}
