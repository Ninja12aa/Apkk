package io.flutter.plugins.googlemaps;

import F4.p;
import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class ResultUtilsKt {
    public static final <T> void completeWithError(R4.l callback, Throwable failure) {
        kotlin.jvm.internal.l.f(callback, "callback");
        kotlin.jvm.internal.l.f(failure, "failure");
        android.support.v4.media.session.a.q(AbstractC0323t.a(failure), callback);
    }

    public static final void completeWithUnitSuccess(R4.l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        android.support.v4.media.session.a.r(p.f1660a, callback);
    }

    public static final <T> void completeWithValue(R4.l callback, T t3) {
        kotlin.jvm.internal.l.f(callback, "callback");
        callback.invoke(new F4.j(t3));
    }
}
