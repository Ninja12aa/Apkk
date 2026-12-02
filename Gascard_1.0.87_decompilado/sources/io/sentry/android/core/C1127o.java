package io.sentry.android.core;

import android.os.Debug;
import io.sentry.C1186w0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1127o implements io.sentry.G {
    @Override // io.sentry.G
    public final void a(C1186w0 c1186w0) {
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        c1186w0.f10456c = freeMemory;
        c1186w0.f10457d = true;
        c1186w0.f10458e = nativeHeapSize;
        c1186w0.f10459f = true;
    }

    @Override // io.sentry.G
    public final void b() {
    }
}
