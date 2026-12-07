package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class WalletResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(WalletResources)

    @Path("/wallet")
    static void wallet() {
        logger.info("Service wallet called")
    }
}
