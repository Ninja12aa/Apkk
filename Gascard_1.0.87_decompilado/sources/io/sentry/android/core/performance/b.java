package io.sentry.android.core.performance;

import android.os.Looper;
import io.sentry.ISpan;
import io.sentry.Instrumenter;
import io.sentry.P0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f9358a;

    /* renamed from: b, reason: collision with root package name */
    public P0 f9359b = null;

    /* renamed from: c, reason: collision with root package name */
    public P0 f9360c = null;

    /* renamed from: d, reason: collision with root package name */
    public ISpan f9361d = null;

    /* renamed from: e, reason: collision with root package name */
    public ISpan f9362e = null;

    public b(String str) {
        this.f9358a = str;
    }

    public static ISpan a(ISpan iSpan, String str, P0 p02) {
        ISpan h6 = iSpan.h(str, p02, Instrumenter.SENTRY);
        h6.g("thread.id", Long.valueOf(io.sentry.android.core.internal.util.e.d(Looper.getMainLooper().getThread())));
        h6.g("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        h6.g("ui.contributes_to_ttid", bool);
        h6.g("ui.contributes_to_ttfd", bool);
        return h6;
    }
}
