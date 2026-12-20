package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2408a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2408a<MessageType extends AbstractC2408a<MessageType, BuilderType>, BuilderType extends AbstractC0249a<MessageType, BuilderType>> implements Q {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0249a<MessageType extends AbstractC2408a<MessageType, BuilderType>, BuilderType extends AbstractC0249a<MessageType, BuilderType>> implements Q.a {
        @Override // 
        public abstract GeneratedMessageLite.a k();

        public abstract BuilderType l(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.Q.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType Q(AbstractC2417j abstractC2417j, C2424q c2424q);

        @Override // com.google.crypto.tink.shaded.protobuf.Q.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final BuilderType l0(Q q10) {
            if (g().getClass().isInstance(q10)) {
                return (BuilderType) l((AbstractC2408a) q10);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    public int e() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final AbstractC2416i.h h() {
        try {
            int iK = ((GeneratedMessageLite) this).k(null);
            AbstractC2416i.h hVar = AbstractC2416i.f21305b;
            AbstractC2416i.f fVar = new AbstractC2416i.f(iK, 0);
            AbstractC2419l.a aVar = fVar.f21310a;
            ((GeneratedMessageLite) this).j(aVar);
            if (aVar.U() == 0) {
                return new AbstractC2416i.h(fVar.f21311b);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(l("ByteString"), e10);
        }
    }

    public int k(e0 e0Var) {
        int iE = e();
        if (iE != -1) {
            return iE;
        }
        int iH = e0Var.h(this);
        m(iH);
        return iH;
    }

    public final String l(String str) {
        return androidx.camera.camera2.pipe.internal.j.n("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }

    public void m(int i10) {
        throw new UnsupportedOperationException();
    }

    public final byte[] n() {
        try {
            int iK = ((GeneratedMessageLite) this).k(null);
            byte[] bArr = new byte[iK];
            Logger logger = AbstractC2419l.f21345b;
            AbstractC2419l.a aVar = new AbstractC2419l.a(bArr, 0, iK);
            ((GeneratedMessageLite) this).j(aVar);
            if (aVar.U() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(l("byte array"), e10);
        }
    }
}
