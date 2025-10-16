package padroesestruturais.decorator;

public class MedicamentoBase extends Medicamento {

    @Override
    public String getDescricao() {
        return "Medicamento genérico básico";
    }

    @Override
    public float getCusto() {
        return 20.0f;
    }
}
