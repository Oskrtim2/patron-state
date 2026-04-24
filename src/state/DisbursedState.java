package state;

import model.LoanApplication;
import java.awt.Color;

public class DisbursedState implements LoanState {

    @Override
    public void submit(LoanApplication loan) {
        loan.addLogEntry("\u26a0 El cr\u00e9dito ya fue desembolsado. No aplica esta acci\u00f3n.");
    }

    @Override
    public void review(LoanApplication loan) {
        loan.addLogEntry("\u26a0 El cr\u00e9dito ya fue desembolsado. No aplica esta acci\u00f3n.");
    }

    @Override
    public void approve(LoanApplication loan) {
        loan.addLogEntry("\u26a0 El cr\u00e9dito ya fue desembolsado. No aplica esta acci\u00f3n.");
    }

    @Override
    public void reject(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede rechazar un cr\u00e9dito ya desembolsado.");
    }

    @Override
    public void disburse(LoanApplication loan) {
        loan.addLogEntry("\u26a0 Los fondos ya fueron desembolsados anteriormente.");
    }

    @Override
    public void complete(LoanApplication loan) {
        loan.addLogEntry("\u2705 Cr\u00e9dito liquidado en su totalidad. \u00a1Felicidades! Estado: 'Liquidado'.");
        loan.setState(new CompletedState());
    }

    @Override
    public void cancel(LoanApplication loan) {
        loan.addLogEntry("\u26a0 No se puede cancelar un cr\u00e9dito ya desembolsado.");
    }

    @Override
    public String getStateName() {
        return "DISBURSED";
    }

    @Override
    public String getDisplayName() {
        return "Desembolsado";
    }

    @Override
    public Color getStateColor() {
        return new Color(0x7E, 0x57, 0xC2);
    }
}
