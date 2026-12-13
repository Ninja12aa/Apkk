package C7;

import U4.e;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.k;
import y7.AbstractC1547c;
import y7.f;

/* loaded from: classes.dex */
public final class b extends AbstractC1547c implements a, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Enum[] f1192a;

    public b(Enum[] entries) {
        k.f(entries, "entries");
        this.f1192a = entries;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new c(this.f1192a);
    }

    @Override // y7.AbstractC1547c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        k.f(element, "element");
        return ((Enum) f.F(element.ordinal(), this.f1192a)) == element;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        Enum[] enumArr = this.f1192a;
        int length = enumArr.length;
        if (i9 < 0 || i9 >= length) {
            throw new IndexOutOfBoundsException(e.f("index: ", i9, length, ", size: "));
        }
        return enumArr[i9];
    }

    @Override // y7.AbstractC1547c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        k.f(element, "element");
        int ordinal = element.ordinal();
        if (((Enum) f.F(ordinal, this.f1192a)) == element) {
            return ordinal;
        }
        return -1;
    }

    @Override // y7.AbstractC1547c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        k.f(element, "element");
        int ordinal = element.ordinal();
        if (((Enum) f.F(ordinal, this.f1192a)) == element) {
            return ordinal;
        }
        return -1;
    }

    @Override // y7.AbstractC1547c
    public final int v() {
        return this.f1192a.length;
    }
}
