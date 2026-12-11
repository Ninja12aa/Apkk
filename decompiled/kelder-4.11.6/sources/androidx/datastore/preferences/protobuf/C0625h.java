package androidx.datastore.preferences.protobuf;

import u.AbstractC1781v;

/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0625h extends AbstractC0624g {
    private static final long serialVersionUID = 1;

    /* renamed from: V, reason: collision with root package name */
    public final byte[] f5736V;

    public C0625h(byte[] bArr) {
        this.f5739S = 0;
        bArr.getClass();
        this.f5736V = bArr;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0626i
    public byte a(int i5) {
        return this.f5736V[i5];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0626i) || size() != ((AbstractC0626i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0625h)) {
            return obj.equals(this);
        }
        C0625h c0625h = (C0625h) obj;
        int i5 = this.f5739S;
        int i6 = c0625h.f5739S;
        if (i5 != 0 && i6 != 0 && i5 != i6) {
            return false;
        }
        int size = size();
        if (size > c0625h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0625h.size()) {
            StringBuilder g2 = AbstractC1781v.g(size, "Ran off end of other: 0, ", ", ");
            g2.append(c0625h.size());
            throw new IllegalArgumentException(g2.toString());
        }
        int j = j() + size;
        int j6 = j();
        int j7 = c0625h.j();
        while (j6 < j) {
            if (this.f5736V[j6] != c0625h.f5736V[j7]) {
                return false;
            }
            j6++;
            j7++;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0626i
    public void f(byte[] bArr, int i5) {
        System.arraycopy(this.f5736V, 0, bArr, 0, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0626i
    public byte i(int i5) {
        return this.f5736V[i5];
    }

    public int j() {
        return 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0626i
    public int size() {
        return this.f5736V.length;
    }
}
