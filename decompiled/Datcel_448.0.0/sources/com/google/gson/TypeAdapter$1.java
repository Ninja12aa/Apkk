package com.google.gson;

/* loaded from: classes.dex */
class TypeAdapter$1 extends l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f11098a;

    public TypeAdapter$1(l lVar) {
        this.f11098a = lVar;
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() != 9) {
            return this.f11098a.b(bVar);
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        if (obj == null) {
            cVar.i();
        } else {
            this.f11098a.c(cVar, obj);
        }
    }
}
