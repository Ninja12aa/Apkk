package com.google.gson;

/* loaded from: classes.dex */
class Gson$2 extends l {
    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() != 9) {
            return Float.valueOf((float) bVar.o());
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
        float floatValue = number.floatValue();
        a.a(floatValue);
        if (!(number instanceof Float)) {
            number = Float.valueOf(floatValue);
        }
        cVar.o(number);
    }
}
