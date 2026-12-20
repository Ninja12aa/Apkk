package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.b8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2008b8 extends i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18771c;

    public /* synthetic */ C2008b8(String str, boolean z10, int i10, C1998a8 c1998a8) {
        this.f18769a = str;
        this.f18770b = z10;
        this.f18771c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_common.i8
    public final int a() {
        return this.f18771c;
    }

    @Override // com.google.android.gms.internal.mlkit_common.i8
    public final String b() {
        return this.f18769a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.i8
    public final boolean c() {
        return this.f18770b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i8) {
            i8 i8Var = (i8) obj;
            if (this.f18769a.equals(i8Var.b()) && this.f18770b == i8Var.c() && this.f18771c == i8Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18769a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f18770b ? 1237 : 1231)) * 1000003) ^ this.f18771c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb2.append(this.f18769a);
        sb2.append(", enableFirelog=");
        sb2.append(this.f18770b);
        sb2.append(", firelogEventType=");
        return p183l7.h.g(sb2, this.f18771c, "}");
    }
}
