package l4;

import j4.o;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import l4.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class l extends o {

    /* renamed from: a, reason: collision with root package name */
    private final j4.c f13595a;

    /* renamed from: b, reason: collision with root package name */
    private final o f13596b;

    /* renamed from: c, reason: collision with root package name */
    private final Type f13597c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(j4.c cVar, o oVar, Type type) {
        this.f13595a = cVar;
        this.f13596b = oVar;
        this.f13597c = type;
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
        return this.f13596b.b(aVar);
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        o oVar = this.f13596b;
        Type e6 = e(this.f13597c, obj);
        if (e6 != this.f13597c) {
            oVar = this.f13595a.l(p4.a.b(e6));
            if (oVar instanceof j.b) {
                o oVar2 = this.f13596b;
                if (!(oVar2 instanceof j.b)) {
                    oVar = oVar2;
                }
            }
        }
        oVar.d(cVar, obj);
    }
}
