package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Q;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1440b<MessageType extends Q> implements a0<MessageType> {
    static {
        C1455q.a();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final GeneratedMessageLite a(C1455q c1455q, AbstractC1447i abstractC1447i) throws A {
        AbstractC1448j.b bVarG = abstractC1447i.g();
        GeneratedMessageLite generatedMessageLiteU = GeneratedMessageLite.u(((GeneratedMessageLite.b) this).f14638a, bVarG, c1455q);
        bVarG.a(0);
        if (GeneratedMessageLite.q(generatedMessageLiteU, true)) {
            return generatedMessageLiteU;
        }
        throw new A(new l0(generatedMessageLiteU).getMessage());
    }
}
