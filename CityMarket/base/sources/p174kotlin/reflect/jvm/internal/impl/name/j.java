package p174kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final b a(String str) {
        i.f32411a.getClass();
        c cVar = i.f32412b;
        f fVarJ = f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }

    public static final b b(String str) {
        i.f32411a.getClass();
        c cVar = i.f32414d;
        f fVarJ = f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iC = H.c(q.m(setEntrySet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.f31174a, pair.f31175b);
        }
        return linkedHashMap2;
    }

    public static final b d(f fVar) {
        i.f32411a.getClass();
        b bVar = i.f32422l;
        c cVar = bVar.f32385a;
        f fVarJ = f.j(fVar.d() + bVar.f().d());
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }

    public static final void e(String str) {
        i.f32411a.getClass();
        c cVar = i.f32415e;
        f fVarJ = f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        new b(cVar, fVarJ);
    }

    public static final b f(String str) {
        i.f32411a.getClass();
        c cVar = i.f32413c;
        f fVarJ = f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }

    public static final b g(b bVar) {
        i.f32411a.getClass();
        c cVar = i.f32412b;
        f fVarJ = f.j("U" + bVar.f().d());
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }
}
