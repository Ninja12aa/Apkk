package u2;

import I7.p;
import J5.B;
import Q7.C0242v;
import Q7.E;
import V7.s;
import Z6.n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import c0.C0488e;
import c0.C0492g;
import c0.C0500k;
import i.C0790c;
import i.C0791d;
import i.C0792e;
import i.InterfaceC0793f;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.v;
import r2.AbstractC1198l;
import r2.C1200n;
import r2.EnumC1201o;
import u7.C1319i;
import w0.AbstractC1404c;
import x7.C1496e;
import x7.C1502k;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static E4.g f16520a;

    public static void C(Z6.f binaryMessenger, final C1319i c1319i) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        n fVar = (c1319i == null || (kVar = c1319i.f16671a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.D
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    switch (i9) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                c1319i2.getClass();
                                K8 = AbstractC1198l.m(dName.getCName());
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                c1319i3.getClass();
                                K9 = AbstractC1198l.m(dName2.getDName());
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(dName3.getOName());
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        default:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                c1319i5.getClass();
                                K11 = AbstractC1198l.m(dName4.getUName());
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.D
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    switch (i10) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                c1319i2.getClass();
                                K8 = AbstractC1198l.m(dName.getCName());
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                c1319i3.getClass();
                                K9 = AbstractC1198l.m(dName2.getDName());
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(dName3.getOName());
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        default:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                c1319i5.getClass();
                                K11 = AbstractC1198l.m(dName4.getUName());
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.D
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    switch (i11) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                c1319i2.getClass();
                                K8 = AbstractC1198l.m(dName.getCName());
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                c1319i3.getClass();
                                K9 = AbstractC1198l.m(dName2.getDName());
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(dName3.getOName());
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        default:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                c1319i5.getClass();
                                K11 = AbstractC1198l.m(dName4.getUName());
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", (Object) fVar, obj, 16);
        if (c1319i == null) {
            b12.F(null);
        } else {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: u7.D
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    switch (i12) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                c1319i2.getClass();
                                K8 = AbstractC1198l.m(dName.getCName());
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                c1319i3.getClass();
                                K9 = AbstractC1198l.m(dName2.getDName());
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(dName3.getOName());
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        default:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                c1319i5.getClass();
                                K11 = AbstractC1198l.m(dName4.getUName());
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                    }
                }
            });
        }
    }

    public static final Object D(s sVar, s sVar2, p pVar) {
        Object c0242v;
        Object D8;
        try {
            v.b(2, pVar);
            c0242v = pVar.invoke(sVar2, sVar);
        } catch (Throwable th) {
            c0242v = new C0242v(th, false);
        }
        A7.a aVar = A7.a.f168a;
        if (c0242v == aVar || (D8 = sVar.D(c0242v)) == E.f5514e) {
            return aVar;
        }
        if (D8 instanceof C0242v) {
            throw ((C0242v) D8).f5616a;
        }
        return E.v(D8);
    }

    public static final void E(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i9) {
        if (i9 < 0 || byteBuffer2.remaining() < i9 || byteBuffer3.remaining() < i9 || byteBuffer.remaining() < i9) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static final byte[] F(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) {
        if (i11 < 0 || bArr.length - i11 < i9 || bArr2.length - i11 < i10) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr3[i12] = (byte) (bArr[i12 + i9] ^ bArr2[i12 + i10]);
        }
        return bArr3;
    }

    public static final byte[] G(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return F(bArr, 0, bArr2, 0, bArr.length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0085 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(List list, C0500k c0500k, B7.c cVar) {
        C0488e c0488e;
        int i9;
        List list2;
        r rVar;
        Iterator it;
        Throwable th;
        if (cVar instanceof C0488e) {
            c0488e = (C0488e) cVar;
            int i10 = c0488e.f9618d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0488e.f9618d = i10 - Integer.MIN_VALUE;
                Object obj = c0488e.f9617c;
                Object obj2 = A7.a.f168a;
                i9 = c0488e.f9618d;
                if (i9 != 0) {
                    p8.a.B(obj);
                    ArrayList arrayList = new ArrayList();
                    C0492g c0492g = new C0492g(list, arrayList, null);
                    c0488e.f9615a = arrayList;
                    c0488e.f9618d = 1;
                    if (c0500k.a(c0492g, c0488e) == obj2) {
                        return obj2;
                    }
                    list2 = arrayList;
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = c0488e.f9616b;
                        rVar = (r) c0488e.f9615a;
                        try {
                            p8.a.B(obj);
                        } catch (Throwable th2) {
                            Object obj3 = rVar.f13730a;
                            if (obj3 == null) {
                                rVar.f13730a = th2;
                            } else {
                                android.support.v4.media.session.b.a((Throwable) obj3, th2);
                            }
                        }
                        while (it.hasNext()) {
                            I7.l lVar = (I7.l) it.next();
                            c0488e.f9615a = rVar;
                            c0488e.f9616b = it;
                            c0488e.f9618d = 2;
                            if (lVar.invoke(c0488e) == obj2) {
                                return obj2;
                            }
                        }
                        th = (Throwable) rVar.f13730a;
                        if (th == null) {
                            return C1502k.f17666a;
                        }
                        throw th;
                    }
                    list2 = (List) c0488e.f9615a;
                    p8.a.B(obj);
                }
                rVar = new r();
                it = list2.iterator();
                while (it.hasNext()) {
                }
                th = (Throwable) rVar.f13730a;
                if (th == null) {
                }
            }
        }
        c0488e = new C0488e(cVar);
        Object obj4 = c0488e.f9617c;
        Object obj22 = A7.a.f168a;
        i9 = c0488e.f9618d;
        if (i9 != 0) {
        }
        rVar = new r();
        it = list2.iterator();
        while (it.hasNext()) {
        }
        th = (Throwable) rVar.f13730a;
        if (th == null) {
        }
    }

    public static void b(String key, String value, Bundle bundle, C1200n c1200n) {
        EnumC1201o enumC1201o = EnumC1201o.f15704a;
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        int d4 = B.j.d(t(key));
        if (d4 == 0) {
            bundle.putCharSequence(key, value);
            return;
        }
        if (d4 == 1) {
            c1200n.a(enumC1201o, key, value);
        } else {
            if (d4 != 2) {
                return;
            }
            c1200n.a(enumC1201o, key, value);
            bundle.putCharSequence(key, value);
        }
    }

    public static C1496e c(String str, String str2, Bundle bundle, C1200n c1200n) {
        EnumC1201o enumC1201o = EnumC1201o.f15704a;
        int d4 = B.j.d(t(str));
        if (d4 == 0) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence(str, str2);
        } else if (d4 == 1) {
            if (c1200n == null) {
                c1200n = new C1200n();
            }
            c1200n.a(enumC1201o, str, str2);
        } else if (d4 == 2) {
            if (c1200n == null) {
                c1200n = new C1200n();
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            c1200n.a(enumC1201o, str, str2);
            bundle.putCharSequence(str, str2);
        }
        return new C1496e(bundle, c1200n);
    }

    public static Bitmap d(Bitmap bitmap, int i9) {
        if (bitmap != null) {
            switch (i9) {
                case 1:
                case 3:
                case 6:
                case 8:
                    break;
                case 2:
                case 4:
                case 5:
                case 7:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i9 == 2) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else if (i9 == 7) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else if (i9 == 4) {
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    } else if (i9 == 5) {
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (createBitmap != bitmap) {
                        bitmap.recycle();
                        break;
                    }
                    break;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i9);
                    break;
            }
            return bitmap;
        }
        return bitmap;
    }

    public static String e(int i9, int i10, String str) {
        if (i9 < 0) {
            return AbstractC1404c.r("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return AbstractC1404c.r("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(h.e.i(i10, "negative size: "));
    }

    public static void i(boolean z8, String str, long j9) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1404c.r(str, Long.valueOf(j9)));
        }
    }

    public static void j(int i9, int i10) {
        String r9;
        if (i9 < 0 || i9 >= i10) {
            if (i9 < 0) {
                r9 = AbstractC1404c.r("%s (%s) must not be negative", "index", Integer.valueOf(i9));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(h.e.i(i10, "negative size: "));
                }
                r9 = AbstractC1404c.r("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(r9);
        }
    }

    public static void k(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(e(i9, i10, "index"));
        }
    }

    public static void l(int i9, int i10, int i11) {
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            throw new IndexOutOfBoundsException((i9 < 0 || i9 > i11) ? e(i9, i11, "start index") : (i10 < 0 || i10 > i11) ? e(i10, i11, "end index") : AbstractC1404c.r("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9)));
        }
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] n(byte[]... bArr) {
        int i9 = 0;
        for (byte[] bArr2 : bArr) {
            if (i9 > com.google.android.gms.common.api.f.API_PRIORITY_OTHER - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i9 += bArr2.length;
        }
        byte[] bArr3 = new byte[i9];
        int i10 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, i10, bArr4.length);
            i10 += bArr4.length;
        }
        return bArr3;
    }

    public static final long o(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        long j9 = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j9 += read;
            read = inputStream.read(bArr);
        }
        return j9;
    }

    public static boolean p(File file, Resources resources, int i9) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i9);
            try {
                boolean q4 = q(file, inputStream);
                m(inputStream);
                return q4;
            } catch (Throwable th) {
                th = th;
                m(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public static boolean q(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e9) {
                e = e9;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    m(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            m(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            m(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    public static void r(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i9 = 0;
            if (!it.hasNext()) {
                Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (Z4.f fVar : (Set) it2.next()) {
                        for (Z4.h hVar : fVar.f8144a.f8128c) {
                            if (hVar.f8151c == 0) {
                                Set<Z4.f> set = (Set) hashMap.get(new Z4.g(hVar.f8149a, hVar.f8150b == 2));
                                if (set != null) {
                                    for (Z4.f fVar2 : set) {
                                        fVar.f8145b.add(fVar2);
                                        fVar2.f8146c.add(fVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    Z4.f fVar3 = (Z4.f) it4.next();
                    if (fVar3.f8146c.isEmpty()) {
                        hashSet2.add(fVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    Z4.f fVar4 = (Z4.f) hashSet2.iterator().next();
                    hashSet2.remove(fVar4);
                    i9++;
                    Iterator it5 = fVar4.f8145b.iterator();
                    while (it5.hasNext()) {
                        Z4.f fVar5 = (Z4.f) it5.next();
                        fVar5.f8146c.remove(fVar4);
                        if (fVar5.f8146c.isEmpty()) {
                            hashSet2.add(fVar5);
                        }
                    }
                }
                if (i9 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    Z4.f fVar6 = (Z4.f) it6.next();
                    if (!fVar6.f8146c.isEmpty() && !fVar6.f8145b.isEmpty()) {
                        arrayList2.add(fVar6.f8144a);
                    }
                }
                throw new Z4.i("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            Z4.a aVar = (Z4.a) it.next();
            Z4.f fVar7 = new Z4.f(aVar);
            for (Z4.p pVar : aVar.f8127b) {
                boolean z8 = aVar.f8130e == 0;
                Z4.g gVar = new Z4.g(pVar, !z8);
                if (!hashMap.containsKey(gVar)) {
                    hashMap.put(gVar, new HashSet());
                }
                Set set2 = (Set) hashMap.get(gVar);
                if (!set2.isEmpty() && z8) {
                    throw new IllegalArgumentException("Multiple components provide " + pVar + ".");
                }
                set2.add(fVar7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object s(String key, Bundle bundle, C1200n c1200n) {
        Object obj;
        Map map;
        EnumC1201o enumC1201o = EnumC1201o.f15704a;
        kotlin.jvm.internal.k.f(key, "key");
        if (c1200n != null) {
            LinkedHashMap linkedHashMap = c1200n.f15703a;
            if (linkedHashMap.containsKey(enumC1201o) && (map = (Map) linkedHashMap.get(enumC1201o)) != null) {
                obj = map.get(key);
                return obj != null ? bundle != null ? bundle.getCharSequence(key) : null : obj;
            }
        }
        obj = null;
        if (obj != null) {
        }
    }

    public static int t(String parameter) {
        EnumC1201o enumC1201o = EnumC1201o.f15704a;
        kotlin.jvm.internal.k.f(parameter, "parameter");
        Map map = C1200n.f15702b;
        C1496e c1496e = (C1496e) map.get(enumC1201o);
        Set set = c1496e != null ? (Set) c1496e.f17658a : null;
        C1496e c1496e2 = (C1496e) map.get(enumC1201o);
        Set set2 = c1496e2 != null ? (Set) c1496e2.f17659b : null;
        if (set == null || !set.contains(parameter)) {
            return (set2 == null || !set2.contains(parameter)) ? 1 : 3;
        }
        return 2;
    }

    public static ResolveInfo u(Activity context) {
        kotlin.jvm.internal.k.f(context, "context");
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static File v(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i9 = 0; i9 < 100; i9++) {
            File file = new File(cacheDir, str + i9);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static String w(InterfaceC0793f input) {
        kotlin.jvm.internal.k.f(input, "input");
        if (input instanceof C0791d) {
            return "image/*";
        }
        if (input instanceof C0792e) {
            return "video/*";
        }
        if (input instanceof C0790c) {
            return null;
        }
        throw new B6.b();
    }

    public static void x(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void y(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static MappedByteBuffer z(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public abstract void A(z.g gVar, z.g gVar2);

    public abstract void B(z.g gVar, Thread thread);

    public abstract boolean f(z.h hVar, z.d dVar, z.d dVar2);

    public abstract boolean g(z.h hVar, Object obj, Object obj2);

    public abstract boolean h(z.h hVar, z.g gVar, z.g gVar2);
}
