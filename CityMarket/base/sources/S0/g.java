package S0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LR0/d;", "sharedPrefs", "LT0/f;", "currentData", "<anonymous>", "(LR0/d;LT0/f;)LT0/f;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
public final class g extends p077ed.i implements n<R0.d, T0.f, p045cd.b<? super T0.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ R0.d f6730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ T0.f f6731b;

    public g(p045cd.b<? super g> bVar) {
        super(3, bVar);
    }

    @Override // p203md.n
    public final Object a(R0.d dVar, T0.f fVar, p045cd.b<? super T0.f> bVar) {
        g gVar = new g(bVar);
        gVar.f6730a = dVar;
        gVar.f6731b = fVar;
        return gVar.invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        R0.d dVar = this.f6730a;
        T0.f fVar = this.f6731b;
        Set<T0.f.a<?>> setKeySet = fVar.a().keySet();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((T0.f.a) it.next()).f7915a);
        }
        Map<String, ?> all = dVar.f6457a.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set<String> set = dVar.f6458b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = CollectionsKt.l0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        T0.b bVar = new T0.b(I.q(fVar.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String name = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                T0.f.a<Boolean> key3 = T0.h.a(name);
                Intrinsics.checkNotNullParameter(key3, "key");
                bVar.f(key3, value2);
            } else if (value2 instanceof Float) {
                Intrinsics.checkNotNullParameter(name, "name");
                T0.f.a<?> key4 = new T0.f.a<>(name);
                Intrinsics.checkNotNullParameter(key4, "key");
                bVar.f(key4, value2);
            } else if (value2 instanceof Integer) {
                Intrinsics.checkNotNullParameter(name, "name");
                T0.f.a<?> key5 = new T0.f.a<>(name);
                Intrinsics.checkNotNullParameter(key5, "key");
                bVar.f(key5, value2);
            } else if (value2 instanceof Long) {
                T0.f.a<Long> key6 = T0.h.b(name);
                Intrinsics.checkNotNullParameter(key6, "key");
                bVar.f(key6, value2);
            } else if (value2 instanceof String) {
                T0.f.a<String> key7 = T0.h.c(name);
                Intrinsics.checkNotNullParameter(key7, "key");
                bVar.f(key7, value2);
            } else if (value2 instanceof Set) {
                T0.f.a<Set<String>> key8 = T0.h.d(name);
                Intrinsics.d(value2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                Intrinsics.checkNotNullParameter(key8, "key");
                bVar.f(key8, (Set) value2);
            }
        }
        return new T0.b(I.q(bVar.a()), true);
    }
}
