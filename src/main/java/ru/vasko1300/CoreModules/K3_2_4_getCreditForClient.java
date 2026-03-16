package ru.vasko1300.CoreModules;

public class K3_2_4_getCreditForClient {
    public static void main(String[] args) {
        BankClient client1 = new BankClient(false, false);
        BankClient client2 = new BankClient(true, false);
        BankClient client3 = new BankClient(false, true);
        BankClient client4 = new BankClient(true, true);

        BankWorker bankWorker = new BankWorkerC();

        Check check = new Check();

        System.out.println(check.getCreditForClient(bankWorker, client1));
        System.out.println(check.getCreditForClient(bankWorker, client2));
        System.out.println(check.getCreditForClient(bankWorker, client3));
        System.out.println(check.getCreditForClient(bankWorker, client4));
    }
}

class Check {
    public boolean getCreditForClient(BankWorker bankWorker, BankClient bankClient) {
        try {
            if (bankWorker.checkClientForCredit(bankClient)) {
                return true;
            } else {
                return false;
            }
        } catch (BadCreditHistoryException | ProblemWithLawException e) {
            if (e.getClass().equals(BadCreditHistoryException.class)) {
                System.out.println("Проблемы с банковской историей");
            }
            return false;
        }
    }
}

class BankClient {
    private boolean badCreditHistory;
    private boolean problemWithLaw;
    BankClient(boolean badCreditHistory, boolean problemWithLaw) {
        this.badCreditHistory = badCreditHistory;
        this.problemWithLaw = problemWithLaw;
    }
    boolean isBadCreditHistory() {
        return badCreditHistory;
    }
    boolean isProblemWithLaw() {
        return problemWithLaw;
    }
}

interface BankWorker {
    boolean checkClientForCredit(BankClient client) throws ProblemWithLawException, BadCreditHistoryException;
}

class BankWorkerC implements BankWorker {
    @Override
    public boolean checkClientForCredit(BankClient client) throws ProblemWithLawException, BadCreditHistoryException {
        if (client.isBadCreditHistory()) {
            throw new BadCreditHistoryException("Неудовлетворительная кредитная история");
        } else if (client.isProblemWithLaw()) {
            throw new ProblemWithLawException("Есть проблемы с законом");
        } else {
            return true;
        }
    }
}

class BadCreditHistoryException extends Exception {
    private String message;
    BadCreditHistoryException(String message) {
        this.message = message;
    }
}

class ProblemWithLawException extends Exception {
    private String message;
    ProblemWithLawException(String message) {
        this.message = message;
    }
}
