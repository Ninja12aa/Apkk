package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.p5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0926p5 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile m3.f f7490a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7491b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static Thread f7492c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile Handler f7493d;

    public static int a(int i5) {
        if (i5 == 0) {
            return 1;
        }
        if (i5 == 1) {
            return 2;
        }
        if (i5 == 2) {
            return 3;
        }
        if (i5 != 3) {
            return i5 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int b(byte[] bArr, int i5, P p6) {
        int i6 = i5 + 1;
        byte b2 = bArr[i5];
        if (b2 < 0) {
            return f(b2, bArr, i6, p6);
        }
        p6.f7061a = b2;
        return i6;
    }

    public static File c(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return filesDir;
        }
        SystemClock.sleep(100L);
        File filesDir2 = context.getFilesDir();
        if (filesDir2 != null) {
            return filesDir2;
        }
        throw new IllegalStateException("getFilesDir returned null twice.");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)(1:88)|23|24|25|26|27|28|29|(1:31)(1:80)|32|(9:34|35|36|37|38|(2:39|(3:41|(3:57|58|59)(7:43|44|(2:46|(1:49))|50|(1:52)(1:56)|53|54)|55)(1:60))|61|62|63)(1:79)|64|14) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x006f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0070, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r0);
        r5 = m3.C1581a.f10922S;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static m3.f d(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC0926p5.d(android.content.Context):m3.f");
    }

    public static boolean e(Thread thread) {
        if (f7492c == null) {
            f7492c = Looper.getMainLooper().getThread();
        }
        return thread == f7492c;
    }

    public static int f(int i5, byte[] bArr, int i6, P p6) {
        byte b2 = bArr[i6];
        int i7 = i6 + 1;
        int i8 = i5 & 127;
        if (b2 >= 0) {
            p6.f7061a = i8 | (b2 << 7);
            return i7;
        }
        int i9 = i8 | ((b2 & Byte.MAX_VALUE) << 7);
        int i10 = i6 + 2;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            p6.f7061a = i9 | (b4 << 14);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 14);
        int i12 = i6 + 3;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            p6.f7061a = i11 | (b6 << 21);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 21);
        int i14 = i6 + 4;
        byte b7 = bArr[i12];
        if (b7 >= 0) {
            p6.f7061a = i13 | (b7 << 28);
            return i14;
        }
        int i15 = i13 | ((b7 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                p6.f7061a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    public static Handler g() {
        if (f7493d == null) {
            synchronized (f7491b) {
                try {
                    if (f7493d == null) {
                        f7493d = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f7493d;
    }

    public static void h(W7 w7) {
        E7 e7;
        if (l(w7) || (e7 = ((C7) w7).f6770S) == null) {
            Trace.beginSection(((C7) w7).f6772U);
            n(w7);
        } else {
            h(e7);
            n(w7);
        }
    }

    public static int i(byte[] bArr, int i5, P p6) {
        long j = bArr[i5];
        int i6 = i5 + 1;
        if (j >= 0) {
            p6.f7062b = j;
            return i6;
        }
        int i7 = i5 + 2;
        byte b2 = bArr[i6];
        long j6 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i8 = 7;
        while (b2 < 0) {
            int i9 = i7 + 1;
            i8 += 7;
            j6 |= (r10 & Byte.MAX_VALUE) << i8;
            b2 = bArr[i7];
            i7 = i9;
        }
        p6.f7062b = j6;
        return i7;
    }

    public static void j(W7 w7) {
        if (!l(w7)) {
            C7 c7 = (C7) w7;
            if (c7.f6770S != null) {
                Trace.endSection();
                j(c7.f6770S);
                return;
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public static int k(byte[] bArr, int i5) {
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    public static boolean l(W7 w7) {
        return ((C7) w7).f6774W != Thread.currentThread();
    }

    public static long m(byte[] bArr, int i5) {
        return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48) | ((bArr[i5 + 7] & 255) << 56);
    }

    public static void n(W7 w7) {
        String str = ((C7) w7).f6773V;
        AtomicReference atomicReference = I7.f6891a;
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static int o(byte[] bArr, int i5, P p6) {
        int b2 = b(bArr, i5, p6);
        int i6 = p6.f7061a;
        if (i6 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i6 == 0) {
            p6.f7063c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            return b2;
        }
        p6.f7063c = AbstractC0774a1.d(bArr, b2, i6);
        return b2 + i6;
    }

    public static int p(byte[] bArr, int i5, P p6) {
        int b2 = b(bArr, i5, p6);
        int i6 = p6.f7061a;
        if (i6 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i6 > bArr.length - b2) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i6 == 0) {
            p6.f7063c = U.f7135T;
            return b2;
        }
        p6.f7063c = U.o(bArr, b2, i6);
        return b2 + i6;
    }

    public static int q(Object obj, N0 n02, byte[] bArr, int i5, int i6, P p6) {
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 < 0) {
            i7 = f(i8, bArr, i7, p6);
            i8 = p6.f7061a;
        }
        int i9 = i7;
        if (i8 < 0 || i8 > i6 - i9) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i10 = p6.f7064d + 1;
        p6.f7064d = i10;
        if (i10 >= 100) {
            throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i11 = i9 + i8;
        n02.a(obj, bArr, i9, i11, p6);
        p6.f7064d--;
        p6.f7063c = obj;
        return i11;
    }

    public static int r(Object obj, N0 n02, byte[] bArr, int i5, int i6, int i7, P p6) {
        F0 f02 = (F0) n02;
        int i8 = p6.f7064d + 1;
        p6.f7064d = i8;
        if (i8 >= 100) {
            throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int x6 = f02.x(obj, bArr, i5, i6, i7, p6);
        p6.f7064d--;
        p6.f7063c = obj;
        return x6;
    }

    public static int s(int i5, byte[] bArr, int i6, int i7, InterfaceC0956t0 interfaceC0956t0, P p6) {
        C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
        int b2 = b(bArr, i6, p6);
        c0873k0.f(p6.f7061a);
        while (b2 < i7) {
            int b4 = b(bArr, b2, p6);
            if (i5 != p6.f7061a) {
                break;
            }
            b2 = b(bArr, b4, p6);
            c0873k0.f(p6.f7061a);
        }
        return b2;
    }

    public static int t(byte[] bArr, int i5, InterfaceC0956t0 interfaceC0956t0, P p6) {
        C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
        int b2 = b(bArr, i5, p6);
        int i6 = p6.f7061a + b2;
        while (b2 < i6) {
            b2 = b(bArr, b2, p6);
            c0873k0.f(p6.f7061a);
        }
        if (b2 == i6) {
            return b2;
        }
        throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int u(N0 n02, int i5, byte[] bArr, int i6, int i7, InterfaceC0956t0 interfaceC0956t0, P p6) {
        AbstractC0863j0 zza = n02.zza();
        N0 n03 = n02;
        byte[] bArr2 = bArr;
        int i8 = i7;
        P p7 = p6;
        int q2 = q(zza, n03, bArr2, i6, i8, p7);
        n03.g(zza);
        p7.f7063c = zza;
        interfaceC0956t0.add(zza);
        while (q2 < i8) {
            P p8 = p7;
            int i9 = i8;
            int b2 = b(bArr2, q2, p8);
            if (i5 != p8.f7061a) {
                break;
            }
            byte[] bArr3 = bArr2;
            N0 n04 = n03;
            AbstractC0863j0 zza2 = n04.zza();
            q2 = q(zza2, n04, bArr3, b2, i9, p8);
            n03 = n04;
            bArr2 = bArr3;
            i8 = i9;
            p7 = p8;
            n03.g(zza2);
            p7.f7063c = zza2;
            interfaceC0956t0.add(zza2);
        }
        return q2;
    }

    public static int v(int i5, byte[] bArr, int i6, int i7, T0 t02, P p6) {
        if ((i5 >>> 3) == 0) {
            throw new C0974v0("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            int i9 = i(bArr, i6, p6);
            t02.d(i5, Long.valueOf(p6.f7062b));
            return i9;
        }
        if (i8 == 1) {
            t02.d(i5, Long.valueOf(m(bArr, i6)));
            return i6 + 8;
        }
        if (i8 == 2) {
            int b2 = b(bArr, i6, p6);
            int i10 = p6.f7061a;
            if (i10 < 0) {
                throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i10 > bArr.length - b2) {
                throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i10 == 0) {
                t02.d(i5, U.f7135T);
            } else {
                t02.d(i5, U.o(bArr, b2, i10));
            }
            return b2 + i10;
        }
        if (i8 != 3) {
            if (i8 != 5) {
                throw new C0974v0("Protocol message contained an invalid tag (zero).");
            }
            t02.d(i5, Integer.valueOf(k(bArr, i6)));
            return i6 + 4;
        }
        int i11 = (i5 & (-8)) | 4;
        T0 a3 = T0.a();
        int i12 = p6.f7064d + 1;
        p6.f7064d = i12;
        if (i12 >= 100) {
            throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i13 = 0;
        while (true) {
            if (i6 >= i7) {
                break;
            }
            int b4 = b(bArr, i6, p6);
            int i14 = p6.f7061a;
            if (i14 == i11) {
                i13 = i14;
                i6 = b4;
                break;
            }
            i6 = v(i14, bArr, b4, i7, a3, p6);
            i13 = i14;
        }
        p6.f7064d--;
        if (i6 > i7 || i13 != i11) {
            throw new C0974v0("Failed to parse the message.");
        }
        t02.d(i5, a3);
        return i6;
    }

    public static int w(int i5, byte[] bArr, int i6, int i7, P p6) {
        if ((i5 >>> 3) == 0) {
            throw new C0974v0("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            return i(bArr, i6, p6);
        }
        if (i8 == 1) {
            return i6 + 8;
        }
        if (i8 == 2) {
            return b(bArr, i6, p6) + p6.f7061a;
        }
        if (i8 != 3) {
            if (i8 == 5) {
                return i6 + 4;
            }
            throw new C0974v0("Protocol message contained an invalid tag (zero).");
        }
        int i9 = (i5 & (-8)) | 4;
        int i10 = 0;
        while (i6 < i7) {
            i6 = b(bArr, i6, p6);
            i10 = p6.f7061a;
            if (i10 == i9) {
                break;
            }
            i6 = w(i10, bArr, i6, i7, p6);
        }
        if (i6 > i7 || i10 != i9) {
            throw new C0974v0("Failed to parse the message.");
        }
        return i6;
    }
}
