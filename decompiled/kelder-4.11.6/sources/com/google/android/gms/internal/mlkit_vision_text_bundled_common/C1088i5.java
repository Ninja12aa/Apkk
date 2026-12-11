package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.i5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1088i5 extends AbstractC1096j5 {

    /* renamed from: U, reason: collision with root package name */
    public final byte[] f7885U;

    public C1088i5(byte[] bArr) {
        this.f7894S = 0;
        bArr.getClass();
        this.f7885U = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public byte a(int i5) {
        return this.f7885U[i5];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public byte b(int i5) {
        return this.f7885U[i5];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public int c() {
        return this.f7885U.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1096j5) && c() == ((AbstractC1096j5) obj).c()) {
            if (c() == 0) {
                return true;
            }
            if (!(obj instanceof C1088i5)) {
                return obj.equals(this);
            }
            C1088i5 c1088i5 = (C1088i5) obj;
            int i5 = this.f7894S;
            int i6 = c1088i5.f7894S;
            if (i5 == 0 || i6 == 0 || i5 == i6) {
                int c6 = c();
                if (c6 > c1088i5.c()) {
                    throw new IllegalArgumentException("Length too large: " + c6 + c());
                }
                if (c6 > c1088i5.c()) {
                    throw new IllegalArgumentException(android.support.v4.media.session.a.k(c6, c1088i5.c(), "Ran off end of other: 0, ", ", "));
                }
                int i7 = 0;
                int i8 = 0;
                while (i7 < c6) {
                    if (this.f7885U[i7] == c1088i5.f7885U[i8]) {
                        i7++;
                        i8++;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
