package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryEnvelope {

    /* renamed from: a, reason: collision with root package name */
    public final R0 f8665a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterable f8666b;

    public SentryEnvelope(R0 r02, List list) {
        io.sentry.util.a.s("SentryEnvelopeHeader is required.", r02);
        this.f8665a = r02;
        io.sentry.util.a.s("SentryEnvelope items are required.", list);
        this.f8666b = list;
    }

    public SentryEnvelope(SentryId sentryId, SdkVersion sdkVersion, W0 w02) {
        this.f8665a = new R0(sentryId, sdkVersion, null);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(w02);
        this.f8666b = arrayList;
    }
}
