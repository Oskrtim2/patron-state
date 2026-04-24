package model;

import state.DraftState;
import state.LoanState;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LoanApplication {

    private static final DateTimeFormatter TIME_FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    private final String applicationId;
    private final String applicantName;
    private final String loanType;
    private final double requestedAmount;
    private final double interestRate;
    private final int termMonths;
    private final LocalDateTime applicationDate;
    private LoanState currentState;
    private final List<TransitionRecord> transitionHistory;
    private final List<String> logEntries;
    private final List<LoanObserver> observers;

    public LoanApplication(String applicationId, String applicantName,
                           String loanType, double requestedAmount,
                           double interestRate, int termMonths) {
        this.applicationId = applicationId;
        this.applicantName = applicantName;
        this.loanType = loanType;
        this.requestedAmount = requestedAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.applicationDate = LocalDateTime.now();
        this.currentState = new DraftState();
        this.transitionHistory = new ArrayList<>();
        this.logEntries = new ArrayList<>();
        this.observers = new ArrayList<>();

        addLogEntry("Solicitud #" + applicationId + " creada. Tipo: " + loanType
                + ". Estado inicial: Borrador.");
        transitionHistory.add(new TransitionRecord(null, currentState, applicationDate));
    }

    public void submit() {
        currentState.submit(this);
    }

    public void review() {
        currentState.review(this);
    }

    public void approve() {
        currentState.approve(this);
    }

    public void reject() {
        currentState.reject(this);
    }

    public void disburse() {
        currentState.disburse(this);
    }

    public void complete() {
        currentState.complete(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public void setState(LoanState newState) {
        LoanState oldState = this.currentState;
        this.currentState = newState;
        transitionHistory.add(new TransitionRecord(oldState, newState, LocalDateTime.now()));
        notifyObservers();
    }

    public void addLogEntry(String message) {
        String timestamp = LocalDateTime.now().format(TIME_FMT);
        logEntries.add("[" + timestamp + "] " + message);
        notifyObservers();
    }

    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(LoanObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (LoanObserver observer : observers) {
            observer.onLoanUpdated(this);
        }
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public double getMonthlyPayment() {
        double monthlyRate = interestRate / 100.0 / 12.0;
        if (monthlyRate == 0) return requestedAmount / termMonths;
        return requestedAmount * monthlyRate * Math.pow(1 + monthlyRate, termMonths)
                / (Math.pow(1 + monthlyRate, termMonths) - 1);
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public LoanState getCurrentState() {
        return currentState;
    }

    public List<TransitionRecord> getTransitionHistory() {
        return new ArrayList<>(transitionHistory);
    }

    public List<String> getLogEntries() {
        return new ArrayList<>(logEntries);
    }

    public static class TransitionRecord {
        private final LoanState fromState;
        private final LoanState toState;
        private final LocalDateTime timestamp;

        public TransitionRecord(LoanState fromState, LoanState toState,
                                LocalDateTime timestamp) {
            this.fromState = fromState;
            this.toState = toState;
            this.timestamp = timestamp;
        }

        public LoanState getFromState() { return fromState; }
        public LoanState getToState() { return toState; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }

    public interface LoanObserver {
        void onLoanUpdated(LoanApplication loan);
    }
}
