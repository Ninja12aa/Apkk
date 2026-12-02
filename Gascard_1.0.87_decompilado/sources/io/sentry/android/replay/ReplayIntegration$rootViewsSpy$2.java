package io.sentry.android.replay;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$rootViewsSpy$2 extends G5.j implements Function0 {
    public static final ReplayIntegration$rootViewsSpy$2 INSTANCE = new ReplayIntegration$rootViewsSpy$2();

    public ReplayIntegration$rootViewsSpy$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final RootViewsSpy invoke() {
        RootViewsSpy rootViewsSpy = new RootViewsSpy();
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new m(rootViewsSpy, 1));
        return rootViewsSpy;
    }
}
