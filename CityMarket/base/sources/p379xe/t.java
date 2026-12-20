package p379xe;

import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;
import p203md.n;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f37581a;

    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a extends C2986p implements n<InterfaceC3326f<? super Object>, Object, b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f37582a = new a();

        public a() {
            super(3, InterfaceC3326f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p203md.n
        public final Object a(InterfaceC3326f<? super Object> interfaceC3326f, Object obj, b<? super Unit> bVar) {
            return interfaceC3326f.emit(obj, bVar);
        }
    }

    static {
        a aVar = a.f37582a;
        Intrinsics.d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        P.e(3, aVar);
        f37581a = aVar;
    }
}
