const FraudRule =
    require("../models/FraudRule");

class FraudDetectionService {

    static analyzeTransaction(

        transaction,

        userStats
    ) {

        const flags = [];

        if (
            transaction.amount >
            FraudRule.MAX_TRANSACTION_AMOUNT
        ) {

            flags.push(
                "HIGH_AMOUNT_TRANSACTION"
            );
        }

        if (
            userStats.dailyTransactions >
            FraudRule.MAX_DAILY_TRANSACTIONS
        ) {

            flags.push(
                "HIGH_TRANSACTION_VELOCITY"
            );
        }

        if (
            userStats.dailyAmount >
            FraudRule.MAX_DAILY_AMOUNT
        ) {

            flags.push(
                "HIGH_DAILY_VOLUME"
            );
        }

        return {

            safe:
                flags.length === 0,

            flags
        };
    }
}

module.exports =
    FraudDetectionService;