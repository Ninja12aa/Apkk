package io.sentry.android.replay;

import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.SentryOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.replay.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1139b implements SentryOptions.BeforeBreadcrumbCallback {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions.BeforeBreadcrumbCallback f9518a;

    public C1139b(d dVar, SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback) {
        this.f9518a = beforeBreadcrumbCallback;
    }

    @Override // io.sentry.SentryOptions.BeforeBreadcrumbCallback
    public final Breadcrumb execute(Breadcrumb breadcrumb, Hint hint) {
        G5.i.f("breadcrumb", breadcrumb);
        G5.i.f("hint", hint);
        SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback = this.f9518a;
        if (beforeBreadcrumbCallback != null) {
            breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
        }
        if (breadcrumb != null && (G5.i.a(breadcrumb.getType(), "http") || G5.i.a(breadcrumb.getCategory(), "http"))) {
            hint.get("sentry:replayNetworkDetails");
        }
        return breadcrumb;
    }
}
