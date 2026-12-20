package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class F implements E {
    @Override // androidx.datastore.preferences.protobuf.E
    public final C1463z.d a(long j10, Object obj) {
        C1463z.d dVar = (C1463z.d) p0.f14797c.h(j10, obj);
        if (dVar.r()) {
            return dVar;
        }
        int size = dVar.size();
        C1463z.d dVarM = dVar.m(size == 0 ? 10 : size * 2);
        p0.o(j10, obj, dVarM);
        return dVarM;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j10, Object obj, Object obj2) {
        p0.e eVar = p0.f14797c;
        C1463z.d dVarM = (C1463z.d) eVar.h(j10, obj);
        C1463z.d dVar = (C1463z.d) eVar.h(j10, obj2);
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
        p0.o(j10, obj, dVar);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void c(long j10, Object obj) {
        ((C1463z.d) p0.f14797c.h(j10, obj)).k();
    }
}
