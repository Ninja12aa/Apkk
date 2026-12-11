package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class U1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f7776a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7777b;

    public U1(int i5, int i6) {
        if (i5 >= 32767 || i5 < 0) {
            throw new IllegalArgumentException();
        }
        if (i6 >= 32767 || i6 < 0) {
            throw new IllegalArgumentException();
        }
        this.f7776a = i5;
        this.f7777b = i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof U1) {
            U1 u1 = (U1) obj;
            if (this.f7776a == u1.f7776a && this.f7777b == u1.f7777b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f7776a << 16) | this.f7777b;
    }

    public final String toString() {
        return this.f7776a + "x" + this.f7777b;
    }
}
