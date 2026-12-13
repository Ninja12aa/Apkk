package x4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import u1.C1279b;

/* renamed from: x4.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1453N extends AbstractC1458T {
    private static final long serialVersionUID = 0;

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException(h.e.i(readInt, "Invalid key count "));
        }
        D0.k kVar = new D0.k(4, 14);
        int i9 = 0;
        for (int i10 = 0; i10 < readInt; i10++) {
            Object readObject = objectInputStream.readObject();
            Objects.requireNonNull(readObject);
            int readInt2 = objectInputStream.readInt();
            if (readInt2 <= 0) {
                throw new InvalidObjectException(h.e.i(readInt2, "Invalid value count "));
            }
            C1447H C8 = AbstractC1451L.C();
            for (int i11 = 0; i11 < readInt2; i11++) {
                Object readObject2 = objectInputStream.readObject();
                Objects.requireNonNull(readObject2);
                C8.a(readObject2);
            }
            kVar.o(readObject, C8.f());
            i9 += readInt2;
        }
        try {
            n0 f9 = kVar.f();
            C1279b c1279b = AbstractC1457S.f17509a;
            c1279b.getClass();
            try {
                ((Field) c1279b.f16337a).set(this, f9);
                C1279b c1279b2 = AbstractC1457S.f17510b;
                c1279b2.getClass();
                try {
                    ((Field) c1279b2.f16337a).set(this, Integer.valueOf(i9));
                } catch (IllegalAccessException e9) {
                    throw new AssertionError(e9);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(a().size());
        for (Map.Entry entry : a().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public final AbstractC1451L d(Object obj) {
        AbstractC1451L abstractC1451L = (AbstractC1451L) this.f17511d.get(obj);
        if (abstractC1451L != null) {
            return abstractC1451L;
        }
        C1448I c1448i = AbstractC1451L.f17499b;
        return i0.f17552e;
    }
}
