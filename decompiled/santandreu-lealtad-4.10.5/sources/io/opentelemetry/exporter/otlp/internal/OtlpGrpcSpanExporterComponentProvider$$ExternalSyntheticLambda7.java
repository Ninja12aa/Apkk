package io.opentelemetry.exporter.otlp.internal;

import io.opentelemetry.exporter.otlp.trace.OtlpGrpcSpanExporterBuilder;
import io.opentelemetry.sdk.common.export.RetryPolicy;
import java.util.function.Consumer;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class OtlpGrpcSpanExporterComponentProvider$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ OtlpGrpcSpanExporterBuilder f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.setRetryPolicy((RetryPolicy) obj);
    }
}
