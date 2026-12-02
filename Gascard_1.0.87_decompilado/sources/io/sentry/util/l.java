package io.sentry.util;

import io.sentry.ISentryLifecycleToken;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements ISentryLifecycleToken {
    @Override // java.lang.AutoCloseable
    public final void close() {
        ThreadLocal threadLocal = m.f10410a;
        Integer num = (Integer) threadLocal.get();
        if (num != null && num.intValue() > 1) {
            threadLocal.set(Integer.valueOf(num.intValue() - 1));
        } else {
            threadLocal.remove();
        }
    }
}
