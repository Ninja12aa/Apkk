package androidx.camera.camera2.pipe.internal;

import G.C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: GraphSessionLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/internal/q;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ce.d f13257a = Ce.e.a();

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [G.C, G.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [G.C] */
    /* JADX WARN: Type inference failed for: r5v2, types: [G.C] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.camera.camera2.pipe.internal.p$a] */
    public static final Object a(q qVar, G.j jVar, p.a aVar, p077ed.c cVar) {
        o oVar;
        qVar.getClass();
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f13247d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f13247d = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(qVar, cVar);
            }
        } else {
            oVar = new o(qVar, cVar);
        }
        Object objInvoke = oVar.f13245b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f13247d;
        try {
            if (i11 == 0) {
                kotlin.q.b(objInvoke);
                oVar.f13244a = jVar;
                oVar.f13247d = 1;
                objInvoke = aVar.invoke(jVar, oVar);
                jVar = jVar;
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C c10 = oVar.f13244a;
                kotlin.q.b(objInvoke);
                jVar = c10;
            }
            jVar.release();
            return objInvoke;
        } catch (Throwable th) {
            jVar.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull p077ed.c cVar) {
        m mVar;
        Ce.d dVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f13240d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f13240d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f13238b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f13240d;
        if (i11 == 0) {
            kotlin.q.b(obj);
            Ce.d dVar2 = this.f13257a;
            mVar.f13237a = dVar2;
            mVar.f13240d = 1;
            if (dVar2.a(mVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            dVar = dVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = mVar.f13237a;
            kotlin.q.b(obj);
        }
        return new G.j(dVar);
    }
}
