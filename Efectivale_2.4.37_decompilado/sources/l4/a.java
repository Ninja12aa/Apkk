package l4;

import com.google.gson.TypeAdapterFactory;
import j4.o;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends o {

    /* renamed from: c, reason: collision with root package name */
    public static final TypeAdapterFactory f13540c = new C0151a();

    /* renamed from: a, reason: collision with root package name */
    private final Class f13541a;

    /* renamed from: b, reason: collision with root package name */
    private final o f13542b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: l4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0151a implements TypeAdapterFactory {
        C0151a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            Type d6 = aVar.d();
            if (!(d6 instanceof GenericArrayType) && (!(d6 instanceof Class) || !((Class) d6).isArray())) {
                return null;
            }
            Type g6 = k4.b.g(d6);
            return new a(cVar, cVar.l(p4.a.b(g6)), k4.b.k(g6));
        }
    }

    public a(j4.c cVar, o oVar, Class cls) {
        this.f13542b = new l(cVar, oVar, cls);
        this.f13541a = cls;
    }

    @Override // j4.o
    public Object b(q4.a aVar) {
        if (aVar.B0() == q4.b.NULL) {
            aVar.x0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.T()) {
            arrayList.add(this.f13542b.b(aVar));
        }
        aVar.B();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f13541a, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(newInstance, i6, arrayList.get(i6));
        }
        return newInstance;
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        if (obj == null) {
            cVar.f0();
            return;
        }
        cVar.j();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f13542b.d(cVar, Array.get(obj, i6));
        }
        cVar.B();
    }
}
