package T9;

import Ca.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.O;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: FileLogStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lte/G;", "", "LCa/t;", "<anonymous>", "(Lte/G;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.debug.internal.logging.logger.android.FileLogStore$listReadable$2", f = "FileLogStore.kt", l = {}, m = "invokeSuspend")
public final class h extends p077ed.i implements Function2<G, p045cd.b<? super List<? extends t>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f7992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7993b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e eVar, long j10, p045cd.b<? super h> bVar) {
        super(2, bVar);
        this.f7992a = eVar;
        this.f7993b = j10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new h(this.f7992a, this.f7993b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super List<? extends t>> bVar) {
        return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ea.d dVar;
        int i10;
        Ea.d dVar2;
        long j10;
        int i11;
        e eVar = this.f7992a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i12 = e.f7984c;
            List listJ = e.j(eVar.i());
            Set setF = e.f(eVar, listJ, jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listJ) {
                if (!setF.contains(((Ea.a) obj2).f1687a)) {
                    arrayList.add(obj2);
                }
            }
            Set setG = e.g(eVar, arrayList, jCurrentTimeMillis);
            LinkedHashSet linkedHashSetF = O.f(setF, setG);
            ArrayList<Ea.a> arrayList2 = new ArrayList();
            Iterator it = listJ.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                dVar = eVar.f7986b;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                Ea.a aVar = (Ea.a) next;
                Ea.c cVar = Ea.c.f1692a;
                String str = aVar.f1687a;
                cVar.getClass();
                if (Ea.c.c(str, dVar) && !linkedHashSetF.contains(aVar.f1687a)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(arrayList2, 10));
            for (Ea.a aVar2 : arrayList2) {
                Ea.c.f1692a.getClass();
                arrayList3.add(new Pair(aVar2, Ea.c.a(aVar2, dVar)));
            }
            if (arrayList3.isEmpty()) {
                i10 = 0;
            } else {
                Iterator it2 = arrayList3.iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    if (((Long) ((Pair) it2.next()).f31175b) == null && (i10 = i10 + 1) < 0) {
                        p174kotlin.collections.p.k();
                        throw null;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (true) {
                boolean zHasNext2 = it3.hasNext();
                dVar2 = dVar;
                j10 = this.f7993b;
                if (!zHasNext2) {
                    break;
                }
                Object next2 = it3.next();
                Long l9 = (Long) ((Pair) next2).f31175b;
                if (l9 != null && jCurrentTimeMillis - l9.longValue() >= j10) {
                    arrayList4.add(next2);
                }
                dVar = dVar2;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                t tVarE = e.e(eVar, new File(eVar.i(), ((Ea.a) ((Pair) it4.next()).f31174a).f1687a));
                if (tVarE != null) {
                    arrayList5.add(tVarE);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FileLogStore: listReadable minAgeMs=");
            sb2.append(j10);
            sb2.append(" total=");
            sb2.append(listJ.size());
            sb2.append(" suffix=");
            sb2.append(arrayList2.size());
            sb2.append(" readable=");
            sb2.append(arrayList5.size());
            sb2.append(" expired=");
            sb2.append(setF.size());
            sb2.append(" overCap=");
            sb2.append(setG.size());
            sb2.append(" undatable=");
            sb2.append(i10);
            sb2.append(" legacy=");
            List<Ea.a> list = listJ;
            if ((list instanceof Collection) && list.isEmpty()) {
                i11 = 0;
            } else {
                i11 = 0;
                for (Ea.a aVar3 : list) {
                    Ea.c cVar2 = Ea.c.f1692a;
                    String str2 = aVar3.f1687a;
                    cVar2.getClass();
                    Ea.d dVar3 = dVar2;
                    if (!Ea.c.c(str2, dVar3) && (i11 = i11 + 1) < 0) {
                        p174kotlin.collections.p.k();
                        throw null;
                    }
                    dVar2 = dVar3;
                }
            }
            sb2.append(i11);
            S9.a.b(sb2.toString());
            return arrayList5;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("FileLogStore: listReadable failed: "), null);
            return EmptyList.f31207a;
        }
    }
}
