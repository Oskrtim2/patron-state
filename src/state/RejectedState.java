package state;

import model.LoanApplication;
import java.awt.Color;

public class RejectedState implements LoanState {

    private static final String TERMINAL_MSG =
            "\u26a0 La solicitud fue rechazada/cancelada. No se permiten m\u00e1s acciones.";

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue rechazada anteriormente.");
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry("\u26a0 La solicitud ya fue cancelada/rechazada.");
    }

    @Override
    public String getStateName() {
        return "REJECTED";
    }

    @Override
    public String getDisplayName() {
        return "Rechazada";
    }

    @Override
    public Color getStateColor() {
        return new Color(0xC2, 0x62, 0x7A);
    }
}
