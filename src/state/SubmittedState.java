package state;

import model.LoanApplication;
import java.awt.Color;

public class SubmittedState implements LoanState {

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue enviada. Esperando asignaci\u00f3n de analista.");
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry("\ud83d\udd0d Solicitud asignada a analista de cr\u00e9dito. Estado: 'En Revisi\u00f3n'.");
        loan.setState(new UnderReviewState());
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede aprobar: la solicitud a\u00fan no ha sido revisada.");
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede rechazar sin revisi\u00f3n previa. Use 'Cancelar'.");
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede desembolsar: la solicitud no ha sido aprobada.");
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede completar: el cr\u00e9dito no ha sido desembolsado.");
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry("\u274c Solicitud cancelada por el solicitante desde estado 'Enviada'.");
        loan.setState(new RejectedState());
    }

    @Override
    public String getStateName() {
        return "SUBMITTED";
    }

    @Override
    public String getDisplayName() {
        return "Enviada";
    }

    @Override
    public Color getStateColor() {
        return new Color(0xCE, 0x93, 0xD8);
    }
}
