package l4;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ObjectConstructor;
import j4.o;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements TypeAdapterFactory {

    /* renamed from: b, reason: collision with root package name */
    private final k4.c f13558b;

    /* renamed from: e, reason: collision with root package name */
    final boolean f13559e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private final class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private final o f13560a;

        /* renamed from: b, reason: collision with root package name */
        private final o f13561b;

        /* renamed from: c, reason: collision with root package name */
        private final ObjectConstructor f13562c;

        public a(j4.c cVar, Type type, o oVar, Type type2, o oVar2, ObjectConstructor objectConstructor) {
            this.f13560a = new l(cVar, oVar, type);
            this.f13561b = new l(cVar, oVar2, type2);
            this.f13562c = objectConstructor;
        }

        private String e(j4.f fVar) {
            if (fVar.g()) {
                j4.k c7 = fVar.c();
                if (c7.m()) {
                    return String.valueOf(c7.i());
                }
                if (c7.k()) {
                    return Boolean.toString(c7.h());
                }
                if (c7.n()) {
                    return c7.j();
                }
                throw new AssertionError();
            }
            if (fVar.e()) {
                return "null";
            }
            throw new AssertionError();
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(q4.a aVar) {
            q4.b B0 = aVar.B0();
            if (B0 == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            Map map = (Map) this.f13562c.a();
            if (B0 == q4.b.BEGIN_ARRAY) {
                aVar.b();
                while (aVar.T()) {
                    aVar.b();
                    Object b7 = this.f13560a.b(aVar);
                    if (map.put(b7, this.f13561b.b(aVar)) == null) {
                        aVar.B();
                    } else {
                        throw new j4.l("duplicate key: " + b7);
                    }
                }
                aVar.B();
                return map;
            }
            aVar.c();
            while (aVar.T()) {
                k4.f.f13267a.a(aVar);
                Object b8 = this.f13560a.b(aVar);
                if (map.put(b8, this.f13561b.b(aVar)) != null) {
                    throw new j4.l("duplicate key: " + b8);
                }
            }
            aVar.R();
            return map;
        }

        @Override // j4.o
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Map map) {
            boolean z6;
            if (map == null) {
                cVar.f0();
                return;
            }
            if (!g.this.f13559e) {
                cVar.m();
                for (Map.Entry entry : map.entrySet()) {
                    cVar.b0(String.valueOf(entry.getKey()));
                    this.f13561b.d(cVar, entry.getValue());
                }
                cVar.R();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i6 = 0;
            boolean z7 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                j4.f c7 = this.f13560a.c(entry2.getKey());
                arrayList.add(c7);
                arrayList2.add(entry2.getValue());
                if (!c7.d() && !c7.f()) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                z7 |= z6;
            }
            if (z7) {
                cVar.j();
                int size = arrayList.size();
                while (i6 < size) {
                    cVar.j();
                    k4.k.b((j4.f) arrayList.get(i6), cVar);
                    this.f13561b.d(cVar, arrayList2.get(i6));
                    cVar.B();
                    i6++;
                }
                cVar.B();
                return;
            }
            cVar.m();
            int size2 = arrayList.size();
            while (i6 < size2) {
                cVar.b0(e((j4.f) arrayList.get(i6)));
                this.f13561b.d(cVar, arrayList2.get(i6));
                i6++;
            }
            cVar.R();
        }
    }

    public g(k4.c cVar, boolean z6) {
        this.f13558b = cVar;
        this.f13559e = z6;
    }

    private o b(j4.c cVar, Type type) {
        if (type != Boolean.TYPE && type != Boolean.class) {
            return cVar.l(p4.a.b(type));
        }
        return m.f13606f;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public o a(j4.c cVar, p4.a aVar) {
        Type d6 = aVar.d();
        if (!Map.class.isAssignableFrom(aVar.c())) {
            return null;
        }
        Type[] j6 = k4.b.j(d6, k4.b.k(d6));
        return new a(cVar, j6[0], b(cVar, j6[0]), j6[1], cVar.l(p4.a.b(j6[1])), this.f13558b.a(aVar));
    }
}
