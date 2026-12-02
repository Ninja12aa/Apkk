package j$.time.format;

import j$.util.Spliterator;
import j$.util.stream.AbstractC1231c;
import j$.util.stream.EnumC1324u3;
import j$.util.stream.EnumC1329v3;
import j$.util.stream.H0;
import j$.util.stream.I0;
import j$.util.stream.J0;
import j$.util.stream.N1;
import j$.util.stream.b4;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class u implements b4 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10639a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10640b;

    public u(EnumC1329v3 enumC1329v3, I0 i02, Supplier supplier) {
        this.f10639a = i02;
        this.f10640b = supplier;
    }

    @Override // j$.util.stream.b4
    public int e() {
        return EnumC1324u3.f11296u | EnumC1324u3.f11293r;
    }

    @Override // j$.util.stream.b4
    public Object a(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        H0 h0 = (H0) ((Supplier) this.f10640b).get();
        abstractC1231c.M(spliterator, h0);
        return Boolean.valueOf(h0.f10951b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.util.stream.b4
    public Object d(N1 n12, Spliterator spliterator) {
        return (Boolean) new J0(this, (AbstractC1231c) n12, spliterator).invoke();
    }

    public u(Map map) {
        this.f10639a = map;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l4 = (Long) entry2.getKey();
                t tVar = a.f10589b;
                hashMap2.put(str, new AbstractMap.SimpleImmutableEntry(str2, l4));
            }
            ArrayList arrayList2 = new ArrayList(hashMap2.values());
            Collections.sort(arrayList2, a.f10589b);
            hashMap.put((z) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            hashMap.put(null, arrayList);
        }
        Collections.sort(arrayList, a.f10589b);
        this.f10640b = hashMap;
    }

    public String b(long j, z zVar) {
        Map map = (Map) ((Map) this.f10639a).get(zVar);
        if (map != null) {
            return (String) map.get(Long.valueOf(j));
        }
        return null;
    }
}
