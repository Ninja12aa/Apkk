package l4;

import j4.o;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import l4.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends o {

    /* renamed from: a, reason: collision with root package name */
    private final j4.c f13598a;

    /* renamed from: b, reason: collision with root package name */
    private final o f13599b;

    /* renamed from: c, reason: collision with root package name */
    private final Type f13600c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(j4.c cVar, o oVar, Type type) {
        this.f13598a = cVar;
        this.f13599b = oVar;
        this.f13600c = type;
    }

    private Type e(Type type, Object obj) {
        if (obj != null) {
            if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }

    @Override // j4.o
    public Object b(q4.a aVar) {
        return this.f13599b.b(aVar);
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        o oVar = this.f13599b;
        Type e6 = e(this.f13600c, obj);
        if (e6 != this.f13600c) {
            oVar = this.f13598a.l(p4.a.b(e6));
            if (oVar instanceof j.b) {
                o oVar2 = this.f13599b;
                if (!(oVar2 instanceof j.b)) {
                    oVar = oVar2;
                }
            }
        }
        oVar.d(cVar, obj);
    }
}
