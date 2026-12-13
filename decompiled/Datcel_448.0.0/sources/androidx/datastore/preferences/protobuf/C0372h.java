package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0372h extends AbstractC0371g {
    private static final long serialVersionUID = 1;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f8954d;

    public C0372h(byte[] bArr) {
        this.f8958a = 0;
        bArr.getClass();
        this.f8954d = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0373i) || size() != ((AbstractC0373i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0372h)) {
            return obj.equals(this);
        }
        C0372h c0372h = (C0372h) obj;
        int i9 = this.f8958a;
        int i10 = c0372h.f8958a;
        if (i9 != 0 && i10 != 0 && i9 != i10) {
            return false;
        }
        int size = size();
        if (size > c0372h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0372h.size()) {
            StringBuilder k2 = U4.e.k("Ran off end of other: 0, ", size, ", ");
            k2.append(c0372h.size());
            throw new IllegalArgumentException(k2.toString());
        }
        int z8 = z() + size;
        int z9 = z();
        int z10 = c0372h.z();
        while (z9 < z8) {
            if (this.f8954d[z9] != c0372h.f8954d[z10]) {
                return false;
            }
            z9++;
            z10++;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0373i
    public byte i(int i9) {
        return this.f8954d[i9];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0373i
    public int size() {
        return this.f8954d.length;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0373i
    public void x(byte[] bArr, int i9) {
        System.arraycopy(this.f8954d, 0, bArr, 0, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0373i
    public byte y(int i9) {
        return this.f8954d[i9];
    }

    public int z() {
        return 0;
    }
}
