require("dotenv").config();

const express = require("express");

const app = express();

const walletRoutes =
    require("./routes/walletRoutes");

const transactionRoutes =
    require("./routes/transactionRoutes");

const authRoutes =
    require("./routes/authRoutes");

app.use(express.json());

app.use(
    "/api/auth",
    authRoutes
);

app.use(
    "/api/wallet",
    walletRoutes
);

app.use(
    "/api/transactions",
    transactionRoutes
);

 app.use(
        "/api/admin",
        adminRoutes
    );

app.get("/", (req, res) => {

    res.send(
        "Payement Backend Running"
    );
});

app.listen(
    process.env.PORT,
    "0.0.0.0",
    () => {

        console.log(
            `Server running on port ${process.env.PORT}`
        );
    }
);

const adminRoutes =
    require("./routes/adminRoutes");

