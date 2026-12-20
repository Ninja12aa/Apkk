package p364x;

import Cc.a;
import S.k;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p111h0.b;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3304t;
import p316te.InterfaceC3302s;
import p316te.M;
import p316te.V0;

/* JADX INFO: compiled from: CoroutineAdapters.kt */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static ListenableFuture a(C3304t c3304t) {
        Intrinsics.checkNotNullParameter(c3304t, "<this>");
        b.d dVarA = b.a(new a(9, c3304t, "Deferred.asListenableFuture"));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        return dVarA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object b(@NotNull M m10, long j10, @NotNull c cVar) {
        r rVar;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f37276b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f37276b = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(cVar);
            }
        } else {
            rVar = new r(cVar);
        }
        Object objC = rVar.f37275a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = rVar.f37276b;
        if (i11 == 0) {
            q.b(objC);
            s sVar = new s(m10, null);
            rVar.f37276b = 1;
            objC = V0.c(j10, sVar, rVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objC);
        }
        return Boolean.valueOf(objC != null);
    }

    public static final <T> void c(@NotNull M<? extends T> m10, @NotNull InterfaceC3302s<T> destination) {
        Intrinsics.checkNotNullParameter(m10, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        m10.L(new k(3, m10, destination));
    }
}
