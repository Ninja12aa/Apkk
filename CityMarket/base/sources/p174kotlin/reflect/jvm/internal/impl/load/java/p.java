package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.i;

/* JADX INFO: compiled from: FakePureImplementationsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f31682a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<c, c> f31684c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f31683b = linkedHashMap;
        i.f32411a.getClass();
        b(i.f32431u, a("java.util.ArrayList", "java.util.LinkedList"));
        b(i.f32432v, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(i.f32433w, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b.a aVar = b.f32384d;
        c cVar = new c("java.util.function.Function");
        aVar.getClass();
        b(b.a.b(cVar), a("java.util.function.UnaryOperator"));
        b(b.a.b(new c("java.util.function.BiFunction")), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((b) entry.getKey()).a(), ((b) entry.getValue()).a()));
        }
        f31684c = I.n(arrayList);
    }

    private p() {
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            b.a aVar = b.f32384d;
            c cVar = new c(str);
            aVar.getClass();
            arrayList.add(b.a.b(cVar));
        }
        return arrayList;
    }

    public static void b(b bVar, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f31683b.put(obj, bVar);
        }
    }
}
