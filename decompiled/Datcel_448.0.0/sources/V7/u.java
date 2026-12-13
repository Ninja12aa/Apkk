package V7;

import a.AbstractC0345a;
import x7.C1498g;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7153a = 0;

    static {
        Object e9;
        Object e10;
        Exception exc = new Exception();
        String simpleName = AbstractC0345a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            e9 = B7.a.class.getCanonicalName();
        } catch (Throwable th) {
            e9 = p8.a.e(th);
        }
        if (C1498g.a(e9) != null) {
            e9 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            e10 = u.class.getCanonicalName();
        } catch (Throwable th2) {
            e10 = p8.a.e(th2);
        }
        if (C1498g.a(e10) != null) {
            e10 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
