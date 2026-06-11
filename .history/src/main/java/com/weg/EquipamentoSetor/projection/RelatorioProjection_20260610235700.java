package com.weg.EquipamentoSetor.projection;

import java.math.BigDecimal;

public interface RelatorioProjection {
    String getNomeEquipamento();
    BigDecimal getValorEquipamento();
    String getStatusEquipamento();
    String getNomeSetor();
}
