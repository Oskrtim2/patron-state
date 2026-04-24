package state;

import model.LoanApplication;
import java.awt.Color;

public class ApprovedState implements LoanState {

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue aprobada. No requiere nuevo env\u00edo.");
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La revisi\u00f3n ya fue completada. Solicitud aprobada.");
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue aprobada anteriormente.");
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede rechazar una solicitud ya aprobada.");
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry("\ud83d\udcb0 Fondos desembolsados exitosamente a la cuenta del solicitante. Estado: 'Desembolsado'.");
        loan.setState(new DisbursedState());
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede completar: los fondos a\u00fan no han sido desembolsados.");
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede cancelar una solicitud ya aprobada. Contacte a gerencia.");
    }

    @Override
    public String getStateName() {
        return "APPROVED";
    }

    @Override
    public String getDisplayName() {
        return "Aprobada";
    }

    @Override
    public Color getStateColor() {
        return new Color(0x8E, 0x6A, 0xC8);
    }
}
