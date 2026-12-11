package L4;

import G4.e;
import G4.j;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b extends e implements a, RandomAccess, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Enum[] f2365S;

    public b(Enum[] entries) {
        l.f(entries, "entries");
        this.f2365S = entries;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new c(this.f2365S);
    }

    @Override // G4.e
    public final int a() {
        return this.f2365S.length;
    }

    @Override // G4.e, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        return ((Enum) j.i(element.ordinal(), this.f2365S)) == element;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Enum[] enumArr = this.f2365S;
        int length = enumArr.length;
        if (i5 < 0 || i5 >= length) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, length, "index: ", ", size: "));
        }
        return enumArr[i5];
    }

    @Override // G4.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        int ordinal = element.ordinal();
        if (((Enum) j.i(ordinal, this.f2365S)) == element) {
            return ordinal;
        }
        return -1;
    }

    @Override // G4.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        int ordinal = element.ordinal();
        if (((Enum) j.i(ordinal, this.f2365S)) == element) {
            return ordinal;
        }
        return -1;
    }
}
