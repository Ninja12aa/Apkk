package io.opentelemetry.proto.trace.v1.internal;

import io.opentelemetry.exporter.internal.marshal.ProtoFieldInfo;
import io.sentry.protocol.SentryTransaction;

/* loaded from: classes4.dex */
public final class ScopeSpans {
    public static final ProtoFieldInfo SCOPE = ProtoFieldInfo.create(1, 10, "scope");
    public static final ProtoFieldInfo SPANS = ProtoFieldInfo.create(2, 18, SentryTransaction.JsonKeys.SPANS);
    public static final ProtoFieldInfo SCHEMA_URL = ProtoFieldInfo.create(3, 26, "schemaUrl");
}
