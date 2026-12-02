package v5;

import O2.AbstractC0273l8;
import P5.C0596p;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a implements h {

    /* renamed from: H, reason: collision with root package name */
    public final i f13843H;

    public a(i iVar) {
        this.f13843H = iVar;
    }

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // v5.j
    public final j H(j jVar) {
        G5.i.f("context", jVar);
        if (jVar == k.f13850H) {
            return this;
        }
        return (j) jVar.E(this, new C0596p(9));
    }

    @Override // v5.j
    public h c(i iVar) {
        return AbstractC0273l8.a(this, iVar);
    }

    @Override // v5.h
    public final i getKey() {
        return this.f13843H;
    }

    @Override // v5.j
    public j t(i iVar) {
        return AbstractC0273l8.b(this, iVar);
    }
}
