package com.google.gson;

/* loaded from: classes.dex */
class Gson$3 extends l {
    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() != 9) {
            return Long.valueOf(bVar.q());
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            cVar.i();
        } else {
            cVar.p(number.toString());
        }
    }
}
