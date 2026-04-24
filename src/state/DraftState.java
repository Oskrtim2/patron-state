package state;

import model.LoanApplication;
import java.awt.Color;

public class DraftState implements LoanState {

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry("\u2705 Solicitud enviada exitosamente para revisi\u00f3n. Estado: 'Enviada'.");
        loan.setState(new SubmittedState());
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede revisar: la solicitud a\u00fan no ha sido enviada.");
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede aprobar: la solicitud est\u00e1 en borrador.");
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede rechazar: la solicitud est\u00e1 en borrador. Use 'Cancelar'.");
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
        loan.addLogEntry("\u274c Solicitud cancelada por el solicitante desde estado 'Borrador'.");
        loan.setState(new RejectedState());
    }

    @Override
    public String getStateName() {
        return "DRAFT";
    }

    @Override
    public String getDisplayName() {
        return "Borrador";
    }

    @Override
    public Color getStateColor() {
        return new Color(0xB3, 0x9D, 0xDB);
    }
}
