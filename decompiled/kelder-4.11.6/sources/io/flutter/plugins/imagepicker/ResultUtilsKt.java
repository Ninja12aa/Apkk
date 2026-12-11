package io.flutter.plugins.imagepicker;

import F4.j;
import R4.l;
import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class ResultUtilsKt {
    public static final <T> void completeWithError(l callback, Throwable failure) {
        kotlin.jvm.internal.l.f(callback, "callback");
        kotlin.jvm.internal.l.f(failure, "failure");
        android.support.v4.media.session.a.q(AbstractC0323t.a(failure), callback);
    }

    public static final <T> void completeWithValue(l callback, T t3) {
        kotlin.jvm.internal.l.f(callback, "callback");
        callback.invoke(new j(t3));
    }
}
