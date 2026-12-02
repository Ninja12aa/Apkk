package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f6648e = new n0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f6649a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f6650b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f6651c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6652d;

    public n0(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f6649a = i6;
        this.f6650b = iArr;
        this.f6651c = objArr;
        this.f6652d = z3;
    }

    public static n0 a() {
        return new n0(0, new int[8], new Object[8], true);
    }

    public final void b(int i6, Object obj) {
        if (this.f6652d) {
            c(this.f6649a + 1);
            int[] iArr = this.f6650b;
            int i7 = this.f6649a;
            iArr[i7] = i6;
            this.f6651c[i7] = obj;
            this.f6649a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void c(int i6) {
        int[] iArr = this.f6650b;
        if (i6 > iArr.length) {
            int i7 = this.f6649a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f6650b = Arrays.copyOf(iArr, i6);
            this.f6651c = Arrays.copyOf(this.f6651c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        int i6 = this.f6649a;
        if (i6 == n0Var.f6649a) {
            int[] iArr = this.f6650b;
            int[] iArr2 = n0Var.f6650b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.f6651c;
                    Object[] objArr2 = n0Var.f6651c;
                    int i8 = this.f6649a;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (objArr[i9].equals(objArr2[i9])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f6649a;
        int i7 = i6 + 527;
        int[] iArr = this.f6650b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = (i7 * 31) + i9;
        Object[] objArr = this.f6651c;
        int i12 = this.f6649a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return (i11 * 31) + i8;
    }
}
