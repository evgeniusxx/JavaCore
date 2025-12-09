package javaCore.nestedInnerAnonymous.inner;

public class Account {
    private double amount;
    private final String number;
    private final String owner;

    public Account(final String number, final String owner) {
        this.number = number;
        this.owner = owner;
    }

    public double getAmount() {
        return amount;
    }
    public String getNumber() {
        return number;
    }
    public String getOwner() {
        return owner;
    }

    private synchronized double withdraw(final double amountToWithdraw) {
        if (amountToWithdraw > getAmount()) {
            final double amountToReturn = getAmount();
            this.amount = 0;
            return amountToReturn;
        }
        if (amountToWithdraw < 0) return .0;
        this.amount -= amountToWithdraw;
        return amountToWithdraw;
    }

    private synchronized double topup(final double amountToTopup) {
        this.amount += amountToTopup;
        return this.amount;
    }

    public class Card {
        private final String number;

        public Card(String number) {
            this.number = number;
        }

        public String getNumber() {
            return number;
        }

        public double withdraw(final double amountToWithdraw) {
            return Account.this.withdraw(amountToWithdraw);
        }

        public double topup(final double amoutToTopup) {
            return Account.this.topup(amoutToTopup);
        }
    }
}
