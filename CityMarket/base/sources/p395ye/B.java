package p395ye;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY;
import com.huawei.hms.framework.common.BundleUtil;
import kotlin.Result;
import kotlin.q;
import p077ed.a;

/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f38068a = 0;

    static {
        Object objA;
        Object objA2;
        new ArtificialStackFrames();
        Exception exc = new Exception();
        String simpleName = _BOUNDARY.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), BundleUtil.UNDERLINE_TAG, stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            Result.a aVar = Result.f10350b;
            objA = a.class.getCanonicalName();
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        if (Result.b(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objA2 = B.class.getCanonicalName();
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f10350b;
            objA2 = q.a(th2);
        }
        if (Result.b(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
