const express = require("express");

const router = express.Router();

const authMiddleware =
    require("../middleware/authMiddleware");

router.get(
    "/balance",

    authMiddleware,

    async (req, res) => {

        return res.json({

            success: true,

            message:
                "Wallet fetched",

            data: {

                balance: 12450,

                currency: "INR",

                user:
                    req.user.phone
            }
        });
    }
);

module.exports = router;