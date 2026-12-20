package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1439a;
import androidx.datastore.preferences.protobuf.AbstractC1439a.AbstractC0187a;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1439a<MessageType extends AbstractC1439a<MessageType, BuilderType>, BuilderType extends AbstractC0187a<MessageType, BuilderType>> implements Q {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0187a<MessageType extends AbstractC1439a<MessageType, BuilderType>, BuilderType extends AbstractC0187a<MessageType, BuilderType>> implements Q.a {
        @Override // 
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public abstract GeneratedMessageLite.a clone();

        public abstract GeneratedMessageLite.a l(AbstractC1439a abstractC1439a);
    }

    public int b() {
        throw new UnsupportedOperationException();
    }

    public int e(f0 f0Var) {
        int iB = b();
        if (iB != -1) {
            return iB;
        }
        int iE = f0Var.e(this);
        k(iE);
        return iE;
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final AbstractC1447i.h h() {
        try {
            int iE = ((GeneratedMessageLite) this).e(null);
            AbstractC1447i.h hVar = AbstractC1447i.f14717b;
            AbstractC1447i.f fVar = new AbstractC1447i.f(iE, null);
            AbstractC1450l.c cVar = fVar.f14722a;
            ((GeneratedMessageLite) this).j(cVar);
            if (cVar.f14781e - cVar.f14782f == 0) {
                return new AbstractC1447i.h(fVar.f14723b);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public void k(int i10) {
        throw new UnsupportedOperationException();
    }
}
