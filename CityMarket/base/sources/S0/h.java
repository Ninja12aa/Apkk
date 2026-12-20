package S0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT0/f;", "prefs", "", "<anonymous>", "(LT0/f;)Z"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
public final class h extends p077ed.i implements Function2<T0.f, p045cd.b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set<String> f6733b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Set<String> set, p045cd.b<? super h> bVar) {
        super(2, bVar);
        this.f6733b = set;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        h hVar = new h(this.f6733b, bVar);
        hVar.f6732a = obj;
        return hVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(T0.f fVar, p045cd.b<? super Boolean> bVar) {
        return ((h) create(fVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        Set<T0.f.a<?>> setKeySet = ((T0.f) this.f6732a).a().keySet();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((T0.f.a) it.next()).f7915a);
        }
        LinkedHashSet linkedHashSet = i.f6734a;
        boolean z10 = true;
        Set<String> set = this.f6733b;
        if (set != linkedHashSet) {
            if (set == null || !set.isEmpty()) {
                Iterator<T> it2 = set.iterator();
                while (it2.hasNext()) {
                    if (!arrayList.contains((String) it2.next())) {
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
