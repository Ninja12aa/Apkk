package V4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class d extends e implements Serializable {
    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return c.f3552S;
    }

    @Override // V4.e
    public final int a(int i5) {
        return e.f3554T.a(i5);
    }
}
