package padroesestruturais.decorator;

public abstract class MedicamentoDecorator extends Medicamento {
    private final Medicamento medicamento;

    public MedicamentoDecorator(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    @Override
    public String getDescricao() {
        return medicamento.getDescricao();
    }

    @Override
    public float getCusto() {
        return medicamento.getCusto();
    }
}
