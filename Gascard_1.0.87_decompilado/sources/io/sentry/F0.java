package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F0 implements IScopeObserver {
    @Override // io.sentry.IScopeObserver
    public void c() {
    }

    @Override // io.sentry.IScopeObserver
    public void a(Map map) {
    }

    @Override // io.sentry.IScopeObserver
    public void b(Collection collection) {
    }

    @Override // io.sentry.IScopeObserver
    public void d(Request request) {
    }

    @Override // io.sentry.IScopeObserver
    public void e(Map map) {
    }

    @Override // io.sentry.IScopeObserver
    public void f(Attachment attachment) {
    }

    @Override // io.sentry.IScopeObserver
    public void h(Contexts contexts) {
    }

    @Override // io.sentry.IScopeObserver
    public void removeExtra(String str) {
    }

    @Override // io.sentry.IScopeObserver
    public void removeTag(String str) {
    }

    @Override // io.sentry.IScopeObserver
    public void setFingerprint(List list) {
    }

    @Override // io.sentry.IScopeObserver
    public void setLevel(SentryLevel sentryLevel) {
    }

    @Override // io.sentry.IScopeObserver
    public void setReplayId(SentryId sentryId) {
    }

    @Override // io.sentry.IScopeObserver
    public void setTransaction(String str) {
    }

    @Override // io.sentry.IScopeObserver
    public void setExtra(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    public void setTag(String str, String str2) {
    }
}
