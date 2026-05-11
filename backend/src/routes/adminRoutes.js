const express = require("express");

const router = express.Router();

const authMiddleware =
    require("../middleware/authMiddleware");

const adminMiddleware =
    require("../middleware/adminMiddleware");

router.get(

    "/dashboard",

    authMiddleware,

    adminMiddleware,

    async (req, res) => {

        return res.json({

            success: true,

            message:
                "Admin Dashboard",

            data: {

                totalUsers: 1540,

                totalTransactions: 24891,

                totalRevenue: 452000,

                flaggedTransactions: 12
            }
        });
    }
);

router.get(

    "/users",

    authMiddleware,

    adminMiddleware,

    async (req, res) => {

        return res.json({

            success: true,

            data: [

                {
                    id: "USER1",
                    phone: "+919999999999"
                },

                {
                    id: "USER2",
                    phone: "+918888888888"
                }
            ]
        });
    }
);

router.get(

    "/transactions",

    authMiddleware,

    adminMiddleware,

    async (req, res) => {

        return res.json({

            success: true,

            data: [

                {
                    id: "TXN1001",
                    amount: 500,
                    status: "SUCCESS"
                },

                {
                    id: "TXN1002",
                    amount: 15000,
                    status: "FLAGGED"
                }
            ]
        });
    }
);

module.exports = router;