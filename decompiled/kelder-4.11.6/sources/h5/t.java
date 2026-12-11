package h5;

import X2.AbstractC0323t;
import a.AbstractC0598a;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9952a = 0;

    static {
        Object a3;
        Object a6;
        Exception exc = new Exception();
        String simpleName = AbstractC0598a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            a3 = K4.a.class.getCanonicalName();
        } catch (Throwable th) {
            a3 = AbstractC0323t.a(th);
        }
        if (F4.j.a(a3) != null) {
            a3 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            a6 = t.class.getCanonicalName();
        } catch (Throwable th2) {
            a6 = AbstractC0323t.a(th2);
        }
        if (F4.j.a(a6) != null) {
            a6 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
