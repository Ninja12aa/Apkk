package p161k2;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p363we.C3327g;
import p363we.V;
import p363we.W;

/* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final V f31028a = W.a(null);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object a(@NotNull c cVar) {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f31026b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f31026b = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object objE = fVar.f31025a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f31026b;
        if (i11 == 0) {
            q.b(objE);
            V v10 = f31028a;
            g gVar = new g(null);
            fVar.f31026b = 1;
            objE = C3327g.e(v10, gVar, fVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objE);
        }
        WeakReference weakReference = (WeakReference) objE;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
