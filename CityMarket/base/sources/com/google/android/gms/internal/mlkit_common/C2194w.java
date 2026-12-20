package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2194w implements B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzbb f19086c;

    public C2194w(int i10, zzbb zzbbVar) {
        this.f19085b = i10;
        this.f19086c = zzbbVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return B.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return this.f19085b == ((C2194w) b10).f19085b && this.f19086c.equals(((C2194w) b10).f19086c);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f19085b ^ 14552422) + (this.f19086c.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f19085b + "intEncoding=" + this.f19086c + ')';
    }
}
