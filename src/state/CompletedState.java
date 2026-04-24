package state;

import model.LoanApplication;
import java.awt.Color;

public class CompletedState implements LoanState {

    private static final String TERMINAL_MSG =
            "\u26a0 El cr\u00e9dito ya fue liquidado. No se permiten m\u00e1s acciones.";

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
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry("\u26a0 El cr\u00e9dito ya fue liquidado anteriormente.");
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry(TERMINAL_MSG);
    }

    @Override
    public String getStateName() {
        return "COMPLETED";
    }

    @Override
    public String getDisplayName() {
        return "Liquidado";
    }

    @Override
    public Color getStateColor() {
        return new Color(0x6A, 0x1B, 0x9A);
    }
}
