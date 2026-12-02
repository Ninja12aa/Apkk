package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0816x implements InterfaceC0814v {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ C0816x f6679H = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(byte[] bArr, int i6, int i7) {
        int i8;
        while (i6 < i7 && bArr[i6] >= 0) {
            i6++;
        }
        if (i6 < i7) {
            while (i6 < i7) {
                int i9 = i6 + 1;
                i8 = bArr[i6];
                if (i8 < 0) {
                    if (i8 < -32) {
                        if (i9 >= i7) {
                            break;
                        }
                        if (i8 >= -62) {
                            i6 += 2;
                            if (bArr[i9] > -65) {
                            }
                        }
                        i8 = -1;
                        break;
                    }
                    if (i8 < -16) {
                        if (i9 >= i7 - 1) {
                            i8 = x0.a(bArr, i9, i7);
                            break;
                        }
                        int i10 = i6 + 2;
                        char c6 = bArr[i9];
                        if (c6 <= -65 && ((i8 != -32 || c6 >= -96) && (i8 != -19 || c6 < -96))) {
                            i6 += 3;
                            if (bArr[i10] > -65) {
                            }
                        }
                        i8 = -1;
                        break;
                    }
                    if (i9 >= i7 - 2) {
                        i8 = x0.a(bArr, i9, i7);
                        break;
                    }
                    int i11 = i6 + 2;
                    int i12 = bArr[i9];
                    if (i12 <= -65) {
                        if ((((i12 + 112) + (i8 << 28)) >> 30) == 0) {
                            int i13 = i6 + 3;
                            if (bArr[i11] <= -65) {
                                i6 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                    }
                    i8 = -1;
                    break;
                }
                i6 = i9;
            }
        }
        i8 = 0;
        if (i8 != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0814v
    public Object a() {
        throw new IllegalStateException();
    }
}
