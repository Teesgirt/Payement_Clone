const logFraudEvent = (

    transaction,

    flags
) => {

    console.log(

        "FRAUD ALERT:",

        {

            transaction,

            flags,

            timestamp:
                new Date()
        }
    );
};

module.exports = {
    logFraudEvent
};