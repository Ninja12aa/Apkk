package p316te;

import Ae.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.a;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) coroutineContext.q0(bool, new a(1))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.q0(bool, new a(1))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.k(coroutineContext2);
        }
        final I i10 = new I();
        i10.f31220a = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f31215a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.q0(emptyCoroutineContext, new Function2() { // from class: te.z
            /* JADX WARN: Type inference failed for: r1v5, types: [T, kotlin.coroutines.CoroutineContext] */
            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineContext coroutineContext4 = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                if (!(element instanceof InterfaceC3314y)) {
                    return coroutineContext4.k(element);
                }
                I i11 = i10;
                if (((CoroutineContext) i11.f31220a).j(element.getKey()) != null) {
                    i11.f31220a = ((CoroutineContext) i11.f31220a).D(element.getKey());
                    return coroutineContext4.k(((InterfaceC3314y) element).F0());
                }
                InterfaceC3314y interfaceC3314yM = (InterfaceC3314y) element;
                if (z10) {
                    interfaceC3314yM = interfaceC3314yM.M();
                }
                return coroutineContext4.k(interfaceC3314yM);
            }
        });
        if (zBooleanValue2) {
            i10.f31220a = ((CoroutineContext) i10.f31220a).q0(emptyCoroutineContext, new A(0));
        }
        return coroutineContext3.k((CoroutineContext) i10.f31220a);
    }

    @NotNull
    public static final CoroutineContext b(@NotNull G g10, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(g10.getF15310b(), coroutineContext, true);
        b bVar = X.f36277a;
        return (coroutineContextA == bVar || coroutineContextA.j(d.f31213f3) != null) ? coroutineContextA : coroutineContextA.k(bVar);
    }

    @Nullable
    public static final X0<?> c(@NotNull p045cd.b<?> bVar, @NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        X0<?> x10 = null;
        if (!(bVar instanceof p077ed.d)) {
            return null;
        }
        if (coroutineContext.j(Y0.f36281a) != null) {
            p077ed.d callerFrame = (p077ed.d) bVar;
            while (!(callerFrame instanceof T) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof X0) {
                    x10 = (X0) callerFrame;
                    break;
                }
            }
            if (x10 != null) {
                x10.w0(coroutineContext, obj);
            }
        }
        return x10;
    }
}
