package com.google.gson;

/* loaded from: classes.dex */
class Gson$1 extends l {
    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() != 9) {
            return Double.valueOf(bVar.o());
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            cVar.i();
            return;
        }
        double doubleValue = number.doubleValue();
        a.a(doubleValue);
        cVar.l(doubleValue);
    }
}
