package com.google.protobuf;

/* renamed from: com.google.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0625h extends AbstractC0624g {
    private static final long serialVersionUID = 1;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f11358d;

    public C0625h(byte[] bArr) {
        this.f11361a = 0;
        bArr.getClass();
        this.f11358d = bArr;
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
        int i9 = this.f11361a;
        int i10 = c0625h.f11361a;
        if (i9 != 0 && i10 != 0 && i9 != i10) {
            return false;
        }
        int size = size();
        if (size > c0625h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0625h.size()) {
            StringBuilder k2 = U4.e.k("Ran off end of other: 0, ", size, ", ");
            k2.append(c0625h.size());
            throw new IllegalArgumentException(k2.toString());
        }
        int y8 = y() + size;
        int y9 = y();
        int y10 = c0625h.y();
        while (y9 < y8) {
            if (this.f11358d[y9] != c0625h.f11358d[y10]) {
                return false;
            }
            y9++;
            y10++;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC0626i
    public byte i(int i9) {
        return this.f11358d[i9];
    }

    @Override // com.google.protobuf.AbstractC0626i
    public int size() {
        return this.f11358d.length;
    }

    @Override // com.google.protobuf.AbstractC0626i
    public byte x(int i9) {
        return this.f11358d[i9];
    }

    public int y() {
        return 0;
    }
}
