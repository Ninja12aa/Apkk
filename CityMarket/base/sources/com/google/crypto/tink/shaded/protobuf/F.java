package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class F implements E {
    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final C2432z.d a(long j10, Object obj) {
        C2432z.d dVar = (C2432z.d) o0.f21363c.i(j10, obj);
        if (dVar.r()) {
            return dVar;
        }
        int size = dVar.size();
        C2432z.d dVarM = dVar.m(size == 0 ? 10 : size * 2);
        o0.s(j10, obj, dVarM);
        return dVarM;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void b(long j10, Object obj, Object obj2) {
        o0.e eVar = o0.f21363c;
        C2432z.d dVarM = (C2432z.d) eVar.i(j10, obj);
        C2432z.d dVar = (C2432z.d) eVar.i(j10, obj2);
        int size = dVarM.size();
        int size2 = dVar.size();
        if (size > 0 && size2 > 0) {
            if (!dVarM.r()) {
                dVarM = dVarM.m(size2 + size);
            }
            dVarM.addAll(dVar);
        }
        if (size > 0) {
            dVar = dVarM;
        }
        o0.s(j10, obj, dVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void c(long j10, Object obj) {
        ((C2432z.d) o0.f21363c.i(j10, obj)).k();
    }
}
