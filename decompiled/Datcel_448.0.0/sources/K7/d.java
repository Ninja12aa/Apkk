package K7;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class d extends e implements Serializable {
    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return c.f4115a;
    }

    @Override // K7.e
    public final int a(int i9) {
        return e.f4117b.a(i9);
    }

    @Override // K7.e
    public final int b() {
        return e.f4117b.b();
    }

    @Override // K7.e
    public final int c(int i9, int i10) {
        return e.f4117b.c(i9, i10);
    }
}
