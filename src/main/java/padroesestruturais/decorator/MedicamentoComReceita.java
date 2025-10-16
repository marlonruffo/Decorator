package padroesestruturais.decorator;

public class MedicamentoComReceita extends MedicamentoDecorator {

    public MedicamentoComReceita(Medicamento medicamento) {
        super(medicamento);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Necessita de receita médica";
    }

    @Override
    public float getCusto() {
        return super.getCusto() + 5.0f;
    }
}
