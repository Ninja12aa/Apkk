package p316te;

import java.util.Collection;
import java.util.Iterator;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: te.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3273d {

    /* JADX INFO: renamed from: te.d$a */
    /* JADX INFO: compiled from: Await.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", l = {58}, m = "joinAll", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator f36296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f36298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36299d;

        public a(b<? super a> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36298c = obj;
            this.f36299d |= Integer.MIN_VALUE;
            return C3273d.b(null, this);
        }
    }

    @Nullable
    public static final Object a(@NotNull Collection collection, @NotNull c frame) throws Throwable {
        if (collection.isEmpty()) {
            return EmptyList.f31207a;
        }
        C3271c c3271c = new C3271c((M[]) collection.toArray(new M[0]));
        C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.t();
        InterfaceC3301r0[] interfaceC3301r0Arr = c3271c.f36289a;
        int length = interfaceC3301r0Arr.length;
        C3271c.a[] aVarArr = new C3271c.a[length];
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC3301r0 interfaceC3301r0 = interfaceC3301r0Arr[i10];
            interfaceC3301r0.start();
            C3271c.a aVar = new C3271c.a(c3289l);
            aVar.f36292f = J.f(interfaceC3301r0, true, aVar);
            Unit unit = Unit.f31176a;
            aVarArr[i10] = aVar;
        }
        C3271c.b bVar = new C3271c.b(c3271c, aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            C3271c.a aVar2 = aVarArr[i11];
            aVar2.getClass();
            C3271c.a.f36290h.set(aVar2, bVar);
        }
        if (C3289l.f36325g.get(c3289l) instanceof G0) {
            c3289l.x(bVar);
        } else {
            bVar.a();
        }
        Object objR = c3289l.r();
        if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object b(@NotNull Collection<? extends InterfaceC3301r0> collection, @NotNull b<? super Unit> bVar) {
        a aVar;
        Iterator it;
        int i10;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f36299d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f36299d = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f36298c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f36299d;
        if (i12 == 0) {
            q.b(obj);
            it = collection.iterator();
            i10 = 0;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = aVar.f36297b;
            it = aVar.f36296a;
            q.b(obj);
        }
        while (it.hasNext()) {
            InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) it.next();
            aVar.f36296a = it;
            aVar.f36297b = i10;
            aVar.f36299d = 1;
            if (interfaceC3301r0.n(aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
