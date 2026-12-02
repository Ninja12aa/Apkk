package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0826c0 implements InterfaceC0868x0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C0826c0 f6818b = new C0826c0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6819a;

    public /* synthetic */ C0826c0(int i6) {
        this.f6819a = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r14[r12] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        if (r14[r12] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r14[r12] <= (-65)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(int i6, int i7, int i8, byte[] bArr) {
        int i9;
        int i10;
        if (i6 != 0) {
            if (i7 >= i8) {
                return i6;
            }
            byte b6 = (byte) i6;
            if (b6 < -32) {
                if (b6 >= -62) {
                    i10 = i7 + 1;
                }
                return -1;
            }
            int i11 = ~(i6 >> 8);
            if (b6 < -16) {
                byte b7 = (byte) i11;
                if (b7 == 0) {
                    int i12 = i7 + 1;
                    byte b8 = bArr[i7];
                    if (i12 < i8) {
                        i7 = i12;
                        b7 = b8;
                    } else {
                        return V0.d(b6, b8);
                    }
                }
                if (b7 <= -65 && ((b6 != -32 || b7 >= -96) && (b6 != -19 || b7 < -96))) {
                    i10 = i7 + 1;
                }
                return -1;
            }
            byte b9 = (byte) i11;
            if (b9 == 0) {
                int i13 = i7 + 1;
                b9 = bArr[i7];
                if (i13 < i8) {
                    i7 = i13;
                    i9 = 0;
                } else {
                    return V0.d(b6, b9);
                }
            } else {
                i9 = i6 >> 16;
            }
            if (i9 == 0) {
                int i14 = i7 + 1;
                byte b10 = bArr[i7];
                if (i14 < i8) {
                    i7 = i14;
                    i9 = b10;
                } else {
                    C0826c0 c0826c0 = V0.f6783a;
                    if (b6 > -12 || b9 > -65 || b10 > -65) {
                        return -1;
                    }
                    return ((b9 << 8) ^ b6) ^ (b10 << 16);
                }
            }
            if (b9 <= -65) {
                if ((((b9 + 112) + (b6 << 28)) >> 30) == 0 && i9 <= -65) {
                    i10 = i7 + 1;
                }
            }
            return -1;
        }
        while (i7 < i8 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 < i8) {
            while (i7 < i8) {
                int i15 = i7 + 1;
                byte b11 = bArr[i7];
                if (b11 < 0) {
                    if (b11 < -32) {
                        if (i15 >= i8) {
                            return b11;
                        }
                        if (b11 >= -62) {
                            i7 += 2;
                            if (bArr[i15] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b11 < -16) {
                        if (i15 >= i8 - 1) {
                            return V0.a(bArr, i15, i8);
                        }
                        int i16 = i7 + 2;
                        byte b12 = bArr[i15];
                        if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                            i7 += 3;
                            if (bArr[i16] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i15 >= i8 - 2) {
                        return V0.a(bArr, i15, i8);
                    }
                    int i17 = i7 + 2;
                    byte b13 = bArr[i15];
                    if (b13 <= -65) {
                        if ((((b13 + 112) + (b11 << 28)) >> 30) == 0) {
                            int i18 = i7 + 3;
                            if (bArr[i17] <= -65) {
                                i7 += 4;
                                if (bArr[i18] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i7 = i15;
            }
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.LinkedHashMap, com.google.android.gms.internal.mlkit_vision_barcode_bundled.v0] */
    public static final C0864v0 d(Object obj, Object obj2) {
        C0864v0 c0864v0 = (C0864v0) obj;
        C0864v0 c0864v02 = (C0864v0) obj2;
        if (!c0864v02.isEmpty()) {
            if (!c0864v0.f6911H) {
                if (c0864v0.isEmpty()) {
                    c0864v0 = new C0864v0();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(c0864v0);
                    linkedHashMap.f6911H = true;
                    c0864v0 = linkedHashMap;
                }
            }
            c0864v0.b();
            if (!c0864v02.isEmpty()) {
                c0864v0.putAll(c0864v02);
            }
        }
        return c0864v0;
    }

    public static void e(C0862u0 c0862u0, Map.Entry entry) {
        AbstractC0833f0 abstractC0833f0 = (AbstractC0833f0) entry.getKey();
        W0 w02 = W0.zza;
        abstractC0833f0.getClass();
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0868x0
    public F0 a(Class cls) {
        switch (this.f6819a) {
            case 0:
                if (AbstractC0837h0.class.isAssignableFrom(cls)) {
                    try {
                        return (F0) AbstractC0837h0.e(cls.asSubclass(AbstractC0837h0.class)).m(3, null);
                    } catch (Exception e5) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e5);
                    }
                }
                throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0868x0
    public boolean b(Class cls) {
        switch (this.f6819a) {
            case 0:
                return AbstractC0837h0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
