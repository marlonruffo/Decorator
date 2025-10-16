package padroesestruturais.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MedicamentoTest {

    @Test
    void deveRetornarDescricaoECustoDoMedicamentoBase() {
        Medicamento medicamento = new MedicamentoBase();

        assertEquals("Medicamento genérico básico", medicamento.getDescricao());
        assertEquals(20.0f, medicamento.getCusto());
    }

    @Test
    void deveAdicionarReceitaAoMedicamento() {
        Medicamento medicamento = new MedicamentoComReceita(new MedicamentoBase());

        assertEquals("Medicamento genérico básico + Necessita de receita médica", medicamento.getDescricao());
        assertEquals(25.0f, medicamento.getCusto());
    }

    @Test
    void deveAdicionarDescontoAoMedicamento() {
        Medicamento medicamento = new MedicamentoComDesconto(new MedicamentoBase());

        assertEquals("Medicamento genérico básico + Desconto aplicado", medicamento.getDescricao());
        assertEquals(17.0f, medicamento.getCusto());
    }

    @Test
    void deveAdicionarBrindeAoMedicamento() {
        Medicamento medicamento = new MedicamentoComBrinde(new MedicamentoBase());

        assertEquals("Medicamento genérico básico + Brinde incluso", medicamento.getDescricao());
        assertEquals(22.0f, medicamento.getCusto());
    }

    @Test
    void deveCombinarDecoradoresCorretamente() {
        Medicamento medicamento = new MedicamentoBase();
        medicamento = new MedicamentoComReceita(medicamento);
        medicamento = new MedicamentoComDesconto(medicamento);
        medicamento = new MedicamentoComBrinde(medicamento);

        assertEquals(
                "Medicamento genérico básico + Necessita de receita médica + Desconto aplicado + Brinde incluso",
                medicamento.getDescricao()
        );
        assertEquals(24.0f, medicamento.getCusto());
    }
}
