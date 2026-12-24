package com.project.ledgerpay.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "LedgerPay API",
        version = "1.0",
        description = "P2P payments API with a double-entry ledger. All amounts are in paise."
))
public class OpenApiConfig { }