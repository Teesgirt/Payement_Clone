const express = require("express");

const router = express.Router();

const authMiddleware =
    require("../middleware/authMiddleware");

const FraudDetectionService =
    require("../services/fraudDetectionService");

const {
    logFraudEvent
} = require("../services/fraudLogger");

router.get(
    "/",

    authMiddleware,

    async (req, res) => {

        return res.json({

            success: true,

            data: [

                {
                    id: "TXN1001",
                    receiverId: "rahul@upi",
                    amount: 500,
                    note: "Dinner"
                }
            ]
        });
    }
);

router.post(
    "/send-money",

    authMiddleware,

    async (req, res) => {

        try {

            const transaction =
                req.body;

            const userStats = {

                dailyTransactions: 5,

                dailyAmount: 12000
            };

            const fraudResult =

                FraudDetectionService
                    .analyzeTransaction(

                        {
                            amount:
                                parseFloat(
                                    transaction.amount
                                )
                        },

                        userStats
                    );

            if (!fraudResult.safe) {

                logFraudEvent(

                    transaction,

                    fraudResult.flags
                );

                return res.status(403).json({

                    success: false,

                    message:
                        "Transaction Blocked",

                    flags:
                        fraudResult.flags
                });
            }

            return res.json({

                success: true,

                message:
                    "Transaction Successful"
            });

        } catch (error) {

            return res.status(500).json({

                success: false,

                message:
                    error.message
            });
        }
    }
);

module.exports = router;