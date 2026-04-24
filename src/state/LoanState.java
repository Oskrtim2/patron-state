package state;

import model.LoanApplication;
import java.awt.Color;

public interface LoanState {

    void submit(LoanApplication loan);

    void review(LoanApplication loan);

    void approve(LoanApplication loan);

    void reject(LoanApplication loan);

    void disburse(LoanApplication loan);

    void complete(LoanApplication loan);

    void cancel(LoanApplication loan);

    String getStateName();

    String getDisplayName();

    Color getStateColor();
}
