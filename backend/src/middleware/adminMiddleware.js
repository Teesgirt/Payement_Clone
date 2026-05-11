const adminMiddleware =

    (req, res, next) => {

        try {

            const user = req.user;

            if (
                user.phone !==
                "+919999999999"
            ) {

                return res.status(403).json({

                    success: false,

                    message:
                        "Admin Access Denied"
                });
            }

            next();

        } catch (error) {

            return res.status(500).json({

                success: false,

                message:
                    error.message
            });
        }
    };

module.exports =
    adminMiddleware;