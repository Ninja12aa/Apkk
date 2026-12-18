package l4;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ObjectConstructor;
import j4.o;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements TypeAdapterFactory {

    /* renamed from: b, reason: collision with root package name */
    private final k4.c f13540b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private final o f13541a;

        /* renamed from: b, reason: collision with root package name */
        private final ObjectConstructor f13542b;

        public a(j4.c cVar, Type type, o oVar, ObjectConstructor objectConstructor) {
            this.f13541a = new l(cVar, oVar, type);
            this.f13542b = objectConstructor;
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            Collection collection = (Collection) this.f13542b.a();
            aVar.b();
            while (aVar.T()) {
                collection.add(this.f13541a.b(aVar));
            }
            aVar.B();
            return collection;
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Collection collection) {
            if (collection == null) {
                cVar.f0();
                return;
            }
            cVar.j();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f13541a.d(cVar, it.next());
            }
            cVar.B();
        }
    }

    public b(k4.c cVar) {
        this.f13540b = cVar;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public o a(j4.c cVar, p4.a aVar) {
        Type d6 = aVar.d();
        Class c7 = aVar.c();
        if (!Collection.class.isAssignableFrom(c7)) {
            return null;
        }
        Type h6 = k4.b.h(d6, c7);
        return new a(cVar, h6, cVar.l(p4.a.b(h6)), this.f13540b.a(aVar));
    }
}
