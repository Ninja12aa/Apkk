package F9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$onJwtConfigHydrated$1", f = "OperationRepo.kt", l = {393}, m = "invokeSuspend")
public final class h extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f2167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2168c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(b bVar, boolean z10, p045cd.b<? super h> bVar2) {
        super(1, bVar2);
        this.f2167b = bVar;
        this.f2168c = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new h(this.f2167b, this.f2168c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((h) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ArrayList arrayList;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2166a;
        if (i10 == 0) {
            q.b(obj);
            b bVar = this.f2167b;
            this.f2166a = 1;
            if (bVar.e(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        if (this.f2168c) {
            b bVar2 = this.f2167b;
            synchronized (bVar2.f2118i) {
                try {
                    ArrayList arrayList2 = bVar2.f2118i;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((b.c) obj2).f2128a.getExternalId() == null) {
                            arrayList3.add(obj2);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((b.c) it.next()).b(new E9.g(false, null, null, null, 14, null));
                    }
                    bVar2.f2118i.removeAll(arrayList3);
                    Iterator it2 = bVar2.f2118i.iterator();
                    while (it2.hasNext()) {
                        E9.e eVar = ((b.c) it2.next()).f2128a;
                        if ((eVar instanceof Sb.f) && ((Sb.f) eVar).getExistingOnesignalId() != null) {
                            S9.a.b("OperationRepo: cleared existingOnesignalId on LoginUserOperation (was " + ((Sb.f) eVar).getExistingOnesignalId() + ')');
                            Sb.f fVar = (Sb.f) eVar;
                            fVar.getClass();
                            p136i9.g.e0(fVar, "existingOnesignalId", null, null, 12);
                        }
                    }
                    S9.a.b("OperationRepo: removeOperationsWithoutExternalId removed " + arrayList3.size() + " of " + (arrayList3.size() + bVar2.f2118i.size()) + " operations");
                    arrayList = new ArrayList(p174kotlin.collections.q.m(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((b.c) it3.next()).f2128a.getId());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                bVar2.f2110a.x((String) it4.next(), "NORMAL");
            }
        }
        this.f2167b.c();
        return Unit.f31176a;
    }
}
