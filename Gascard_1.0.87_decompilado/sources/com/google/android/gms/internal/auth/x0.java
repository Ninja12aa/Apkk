package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0816x f6680a;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.auth.x, java.lang.Object] */
    static {
        if (w0.f6677e && w0.f6676d) {
            int i6 = C.f6552a;
        }
        f6680a = new Object();
    }

    public static /* bridge */ /* synthetic */ int a(byte[] bArr, int i6, int i7) {
        int i8 = i7 - i6;
        byte b6 = bArr[i6 - 1];
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    byte b7 = bArr[i6];
                    byte b8 = bArr[i6 + 1];
                    if (b6 > -12 || b7 > -65 || b8 > -65) {
                        return -1;
                    }
                    return (b8 << 16) ^ ((b7 << 8) ^ b6);
                }
                throw new AssertionError();
            }
            byte b9 = bArr[i6];
            if (b6 > -12 || b9 > -65) {
                return -1;
            }
            return (b9 << 8) ^ b6;
        }
        if (b6 > -12) {
            return -1;
        }
        return b6;
    }
}
