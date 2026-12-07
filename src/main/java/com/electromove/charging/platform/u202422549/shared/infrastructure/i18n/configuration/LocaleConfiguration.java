package com.electromove.charging.platform.u202422549.shared.infrastructure.i18n.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

/**
 * Locale configuration that resolves the language from the Accept-Language header.
 *
 * @author Jorge Mateo León Naupari
 */
@Configuration
public class LocaleConfiguration {

    /**
     * Creates the locale resolver with English by default and support for English and Spanish.
     *
     * @return the {@link LocaleResolver} based on the Accept-Language header
     */
    @Bean
    public LocaleResolver localeResolver() {
        var localeResolver = new AcceptHeaderLocaleResolver();
        localeResolver.setDefaultLocale(Locale.ENGLISH);
        localeResolver.setSupportedLocales(List.of(
                Locale.ENGLISH,
                Locale.forLanguageTag("en-US"),
                Locale.forLanguageTag("es"),
                Locale.forLanguageTag("es-PE")));
        return localeResolver;
    }
}
