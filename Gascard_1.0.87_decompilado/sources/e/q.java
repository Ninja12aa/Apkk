package e;

import V4.C0628b;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f7241a = new Object();

    public final OnBackInvokedCallback a(Function0 function0) {
        G5.i.f("onBackInvoked", function0);
        return new C0628b(1, function0);
    }

    public final void b(Object obj, int i6, Object obj2) {
        G5.i.f("dispatcher", obj);
        G5.i.f("callback", obj2);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i6, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        G5.i.f("dispatcher", obj);
        G5.i.f("callback", obj2);
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
