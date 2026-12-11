package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.g5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1072g5 extends C1088i5 {

    /* renamed from: V, reason: collision with root package name */
    public final int f7882V;

    public C1072g5(byte[] bArr, int i5) {
        super(bArr);
        AbstractC1096j5.f(0, i5, bArr.length);
        this.f7882V = i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1088i5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public final byte a(int i5) {
        int i6 = this.f7882V;
        if (((i6 - (i5 + 1)) | i5) >= 0) {
            return this.f7885U[i5];
        }
        if (i5 < 0) {
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.l(i5, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1088i5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public final byte b(int i5) {
        return this.f7885U[i5];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1088i5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5
    public final int c() {
        return this.f7882V;
    }
}
