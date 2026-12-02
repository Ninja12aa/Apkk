package P5;

import O2.AbstractC0273l8;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 implements v5.h, v5.i {

    /* renamed from: H, reason: collision with root package name */
    public static final n0 f3810H = new Object();

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // v5.j
    public final v5.j H(v5.j jVar) {
        G5.i.f("context", jVar);
        if (jVar == v5.k.f13850H) {
            return this;
        }
        return (v5.j) jVar.E(this, new C0596p(9));
    }

    @Override // v5.j
    public final v5.h c(v5.i iVar) {
        return AbstractC0273l8.a(this, iVar);
    }

    @Override // v5.j
    public final v5.j t(v5.i iVar) {
        return AbstractC0273l8.b(this, iVar);
    }

    @Override // v5.h
    public final v5.i getKey() {
        return this;
    }
}
