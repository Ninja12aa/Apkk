package io.sentry.android.core.internal.profiling;

import io.sentry.P0;
import io.sentry.profiling.c;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f9189a;

    /* renamed from: b, reason: collision with root package name */
    public final P0 f9190b;

    /* renamed from: c, reason: collision with root package name */
    public volatile P0 f9191c = null;

    /* renamed from: d, reason: collision with root package name */
    public c f9192d = c.UNKNOWN;

    public a(SentryId sentryId, P0 p02) {
        this.f9189a = sentryId;
        this.f9190b = p02;
    }

    public final synchronized void a(c cVar) {
        if (this.f9192d == c.NOT_RECORDED) {
            return;
        }
        this.f9192d = cVar;
    }
}
