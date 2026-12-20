package p173ke;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<K, T> extends AbstractC2973a<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public c<T> f31111a;

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        i iVar = i.f31123a;
        Intrinsics.d(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(iVar);
    }

    public e(@NotNull c<T> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.f31111a = arrayMap;
    }

    @Override // p173ke.AbstractC2973a
    @NotNull
    public final c<T> b() {
        return this.f31111a;
    }

    public final String d(c<T> cVar, int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("Type: ");
        sb3.append(cVar.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        ConcurrentHashMap<String, Integer> concurrentHashMap = c().f31172a;
        sb4.append("[\n");
        ArrayList arrayList = new ArrayList(q.m(cVar, 10));
        int i11 = 0;
        for (T t10 : cVar) {
            int i12 = i11 + 1;
            T t11 = null;
            if (i11 < 0) {
                p.l();
                throw null;
            }
            for (T t12 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) t12).getValue()).intValue() == i11) {
                    t11 = t12;
                    break;
                }
            }
            sb4.append("  " + ((Map.Entry) t11) + '[' + i11 + "]: " + t10);
            sb4.append('\n');
            arrayList.add(sb4);
            i11 = i12;
        }
        sb2.append("Content: " + h.h(sb4, "]", '\n'));
        sb2.append('\n');
        return sb2.toString();
    }
}
