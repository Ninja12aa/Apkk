package io.opentelemetry.api.logs;

/* loaded from: classes4.dex */
public interface LoggerBuilder {
    Logger build();

    LoggerBuilder setInstrumentationVersion(String str);

    LoggerBuilder setSchemaUrl(String str);
}
