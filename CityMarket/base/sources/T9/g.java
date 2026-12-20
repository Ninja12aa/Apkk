package T9;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: FileLogStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)I"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.debug.internal.logging.logger.android.FileLogStore$deleteUnrecognizedEntries$2", f = "FileLogStore.kt", l = {}, m = "invokeSuspend")
public final class g extends p077ed.i implements Function2<G, p045cd.b<? super Integer>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f7990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar, long j10, p045cd.b<? super g> bVar) {
        super(2, bVar);
        this.f7990a = eVar;
        this.f7991b = j10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new g(this.f7990a, this.f7991b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Integer> bVar) {
        return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        e eVar = this.f7990a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        int i10 = 0;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i11 = e.f7984c;
            List listJ = e.j(eVar.i());
            Set setF = e.f(eVar, listJ, jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listJ) {
                if (!setF.contains(((Ea.a) obj2).f1687a)) {
                    arrayList.add(obj2);
                }
            }
            e.g(eVar, arrayList, jCurrentTimeMillis);
            Ea.c cVar = Ea.c.f1692a;
            long j10 = this.f7991b;
            Ea.d dVar = eVar.f7986b;
            cVar.getClass();
            ArrayList<Ea.a> arrayListG = Ea.c.g(listJ, jCurrentTimeMillis, j10, dVar);
            if (arrayListG.isEmpty()) {
                S9.a.b("FileLogStore: no unrecognized files to purge in " + eVar.i().getPath());
                return new Integer(0);
            }
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            for (Ea.a aVar : arrayListG) {
                boolean zDelete = new File(eVar.i(), aVar.f1687a).delete();
                String str = aVar.f1687a;
                if (zDelete) {
                    i12++;
                    arrayList2.add(str);
                } else {
                    S9.a.i("FileLogStore: failed to purge unrecognized file " + str, null);
                }
            }
            S9.a.d("FileLogStore: purged " + i12 + " unrecognized file(s) in " + eVar.i().getPath() + ": " + arrayList2, null);
            i10 = i12;
            return new Integer(i10);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("FileLogStore: deleteUnrecognizedEntries failed: "), null);
        }
    }
}
