package e;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f7246a = new Object();

    public final OnBackInvokedCallback a(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
        G5.i.f("onBackStarted", function1);
        G5.i.f("onBackProgressed", function12);
        G5.i.f("onBackInvoked", function0);
        G5.i.f("onBackCancelled", function02);
        return new r(function1, function12, function0, function02);
    }
}
