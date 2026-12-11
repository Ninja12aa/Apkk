package io.opentelemetry.api.baggage;

/* loaded from: classes4.dex */
public interface BaggageEntry {
    BaggageEntryMetadata getMetadata();

    String getValue();
}
