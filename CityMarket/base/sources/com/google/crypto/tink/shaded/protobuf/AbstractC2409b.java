package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Q;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2409b<MessageType extends Q> implements a0<MessageType> {
    static {
        C2424q.a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a0
    public final GeneratedMessageLite a(C2424q c2424q, AbstractC2416i abstractC2416i) throws A {
        AbstractC2417j.a aVarG = abstractC2416i.g();
        GeneratedMessageLite generatedMessageLiteE = GeneratedMessageLite.E(((GeneratedMessageLite.b) this).f21197a, aVarG, c2424q);
        aVarG.a(0);
        if (GeneratedMessageLite.w(generatedMessageLiteE, true)) {
            return generatedMessageLiteE;
        }
        throw new A(new k0(generatedMessageLiteE).getMessage());
    }
}
