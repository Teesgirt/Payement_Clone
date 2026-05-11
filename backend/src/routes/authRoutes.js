const express = require("express");

const router = express.Router();

const {
    generateToken
} = require("../utils/jwt");

router.post(
    "/login",
    async (req, res) => {

        try {

            const { phone } = req.body;

            const user = {

                id: "USER123",

                phone
            };

            const token =
                generateToken(user);

            return res.json({

                success: true,

                message:
                    "Login Successful",

                data: {

                    token,

                    user
                }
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