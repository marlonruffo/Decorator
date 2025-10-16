package padroesestruturais.decorator;

public class MedicamentoComBrinde extends MedicamentoDecorator {

    public MedicamentoComBrinde(Medicamento medicamento) {
        super(medicamento);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Brinde incluso";
    }

    @Override
    public float getCusto() {
        return super.getCusto() + 2.0f;
    }
}
