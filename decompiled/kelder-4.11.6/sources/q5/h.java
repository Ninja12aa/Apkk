package q5;

import G4.v;
import java.util.LinkedHashMap;
import java.util.Map;
import n.C1610n;

/* loaded from: classes.dex */
public final class h implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public final m5.a f11561a;

    /* renamed from: b, reason: collision with root package name */
    public final g f11562b;

    public h(m5.a vSerializer) {
        q qVar = q.f11586a;
        kotlin.jvm.internal.l.f(vSerializer, "vSerializer");
        this.f11561a = vSerializer;
        this.f11562b = new g(q.f11587b, vSerializer.getDescriptor());
    }

    @Override // m5.a
    public Object deserialize(p5.b bVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.jvm.internal.l.f(linkedHashMap, "<this>");
        int size = linkedHashMap.size() * 2;
        C1610n a3 = bVar.a(getDescriptor());
        while (true) {
            int j = a3.j(getDescriptor());
            if (j == -1) {
                a3.p(getDescriptor());
                kotlin.jvm.internal.l.f(linkedHashMap, "<this>");
                return linkedHashMap;
            }
            int i5 = j + size;
            LinkedHashMap builder = linkedHashMap;
            kotlin.jvm.internal.l.f(builder, "builder");
            q qVar = q.f11586a;
            g gVar = this.f11562b;
            Object n4 = a3.n(gVar, i5, qVar, null);
            int j6 = a3.j(gVar);
            if (j6 != i5 + 1) {
                throw new IllegalArgumentException(android.support.v4.media.session.a.k(i5, j6, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
            boolean containsKey = builder.containsKey(n4);
            m5.a aVar = this.f11561a;
            builder.put(n4, (!containsKey || (aVar.getDescriptor().c() instanceof o5.c)) ? a3.n(gVar, j6, aVar, null) : a3.n(gVar, j6, aVar, v.a(builder, n4)));
        }
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return this.f11562b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.l.f(map, "<this>");
        map.size();
        g descriptor = this.f11562b;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        p5.a a3 = ((Y0.b) cVar).a(descriptor);
        Map map2 = (Map) obj;
        kotlin.jvm.internal.l.f(map2, "<this>");
        int i5 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i6 = i5 + 1;
            Y0.b bVar = (Y0.b) a3;
            bVar.n(descriptor, i5, q.f11586a, key);
            i5 += 2;
            bVar.n(descriptor, i6, this.f11561a, value);
        }
        a3.b(descriptor);
    }
}
