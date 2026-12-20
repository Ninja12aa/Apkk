package androidx.fragment.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements q1.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15127b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f15126a = i10;
        this.f15127b = obj;
    }

    @Override // q1.c.b
    public final Bundle a() {
        Pair[] pairArr;
        switch (this.f15126a) {
            case 0:
                return ((t) this.f15127b).X();
            default:
                p033c1.a aVar = (p033c1.a) this.f15127b;
                for (Map.Entry entry : p174kotlin.collections.I.o(aVar.f16450d).entrySet()) {
                    aVar.a(((p363we.F) entry.getValue()).getValue(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : p174kotlin.collections.I.o(aVar.f16448b).entrySet()) {
                    aVar.a(((q1.c.b) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = aVar.f16447a;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                Bundle source = A0.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                Intrinsics.checkNotNullParameter(source, "source");
                return source;
        }
    }
}
