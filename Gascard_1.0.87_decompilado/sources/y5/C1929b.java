package y5;

import B.AbstractC0025m0;
import G5.i;
import java.io.Serializable;
import t5.AbstractC1724c;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1929b extends AbstractC1724c implements InterfaceC1928a, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Enum[] f14139H;

    public C1929b(Enum[] enumArr) {
        i.f("entries", enumArr);
        this.f14139H = enumArr;
    }

    private final Object writeReplace() {
        return new C1930c(this.f14139H);
    }

    @Override // t5.AbstractC1724c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r42 = (Enum) obj;
        if (((Enum) AbstractC1728g.h(r42.ordinal(), this.f14139H)) != r42) {
            return false;
        }
        return true;
    }

    @Override // t5.AbstractC1724c
    public final int d() {
        return this.f14139H.length;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Enum[] enumArr = this.f14139H;
        int length = enumArr.length;
        if (i6 >= 0 && i6 < length) {
            return enumArr[i6];
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, length, "index: ", ", size: "));
    }

    @Override // t5.AbstractC1724c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int ordinal = r42.ordinal();
        if (((Enum) AbstractC1728g.h(ordinal, this.f14139H)) != r42) {
            return -1;
        }
        return ordinal;
    }

    @Override // t5.AbstractC1724c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return indexOf((Enum) obj);
    }
}
