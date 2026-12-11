package io.opentelemetry.sdk.autoconfigure.spi;

import io.opentelemetry.context.propagation.TextMapPropagator;

/* loaded from: classes4.dex */
public interface ConfigurablePropagatorProvider {
    String getName();

    TextMapPropagator getPropagator(ConfigProperties configProperties);
}
