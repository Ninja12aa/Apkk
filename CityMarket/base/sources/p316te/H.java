package p316te;

import J5.w5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C3391d;
import p395ye.y;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H {
    @NotNull
    public static final C3391d a(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.j(InterfaceC3301r0.f36340i3) == null) {
            coroutineContext = coroutineContext.k(J.a());
        }
        return new C3391d(coroutineContext);
    }

    public static void b(G g10) {
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) g10.getF26649a().j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null) {
            interfaceC3301r0.b(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + g10).toString());
        }
    }

    @Nullable
    public static final <R> Object c(@NotNull Function2<? super G, ? super b<? super R>, ? extends Object> function2, @NotNull b<? super R> frame) throws Throwable {
        y yVar = new y(frame.getF36282c(), frame);
        Object objF = w5.f(yVar, true, yVar, function2);
        if (objF == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objF;
    }

    public static final boolean d(@NotNull G g10) {
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) g10.getF26649a().j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null) {
            return interfaceC3301r0.a();
        }
        return true;
    }
}
