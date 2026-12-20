package J5;

import com.google.android.gms.internal.mlkit_vision_common.zzah;

/* JADX INFO: renamed from: J5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0697c implements InterfaceC0725g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzah f3532c;

    public C0697c(int i10, zzah zzahVar) {
        this.f3531b = i10;
        this.f3532c = zzahVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0725g.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0725g)) {
            return false;
        }
        InterfaceC0725g interfaceC0725g = (InterfaceC0725g) obj;
        return this.f3531b == ((C0697c) interfaceC0725g).f3531b && this.f3532c.equals(((C0697c) interfaceC0725g).f3532c);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f3531b ^ 14552422) + (this.f3532c.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f3531b + "intEncoding=" + this.f3532c + ')';
    }
}
