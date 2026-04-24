package state;

import model.LoanApplication;
import java.awt.Color;

public class UnderReviewState implements LoanState {

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue enviada y est\u00e1 en proceso de revisi\u00f3n.");
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya se encuentra en revisi\u00f3n por un analista.");
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry("\u2705 Solicitud APROBADA. Verificaci\u00f3n crediticia satisfactoria. Estado: 'Aprobada'.");
        loan.setState(new ApprovedState());
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u274c Solicitud RECHAZADA. No cumple con los requisitos crediticios.");
        loan.setState(new RejectedState());
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede desembolsar: la solicitud a\u00fan est\u00e1 en revisi\u00f3n.");
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede completar: el cr\u00e9dito no ha sido desembolsado.");
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede cancelar durante la revisi\u00f3n. Contacte al analista asignado.");
    }

    @Override
    public String getStateName() {
        return "UNDER_REVIEW";
    }

    @Override
    public String getDisplayName() {
        return "En Revisi\u00f3n";
    }

    @Override
    public Color getStateColor() {
        return new Color(0xAB, 0x47, 0xBC);
    }
}
