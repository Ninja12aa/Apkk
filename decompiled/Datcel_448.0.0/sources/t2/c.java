package t2;

import G0.m;
import I7.p;
import J2.B;
import Q7.AbstractC0213a;
import X4.A;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0305e;
import X4.C0306f;
import X4.C0316p;
import X4.C0317q;
import X4.D;
import X4.K;
import X4.r;
import X4.t;
import X4.u;
import X4.z;
import Y4.C0326d;
import Y4.C0329g;
import Y4.C0330h;
import Y4.W;
import Z6.n;
import a.AbstractC0345a;
import a7.C0363a;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.V;
import com.google.android.gms.internal.p002firebaseauthapi.zzait;
import e7.C0692d;
import e7.F;
import e7.H;
import e7.I;
import e7.N;
import e7.O;
import e7.P;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;
import q2.E;
import r2.AbstractC1198l;
import r2.C1206t;
import u7.C1323m;
import x.C1427e;
import x4.n0;
import x7.C1502k;
import y0.AbstractC1506a;
import y7.q;
import y7.s;
import z5.C1563d;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f16196a;

    /* renamed from: b, reason: collision with root package name */
    public static Field f16197b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f16198c;

    /* renamed from: d, reason: collision with root package name */
    public static Class f16199d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f16200e;

    /* renamed from: f, reason: collision with root package name */
    public static Field f16201f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f16202g;

    /* renamed from: h, reason: collision with root package name */
    public static Field f16203h;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f16204i;

    public c() {
        new ConcurrentHashMap();
    }

    public static Set A(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return q.f17861a;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s.D(objArr.length));
            y7.f.H(objArr, linkedHashSet);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(objArr[0]);
        k.e(singleton, "singleton(...)");
        return singleton;
    }

    public static void B(HashMap hashMap) {
        SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        Object obj = hashMap.get("dataset_id");
        Object obj2 = hashMap.get("endpoint");
        Object obj3 = hashMap.get("access_key");
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("dataset_id", obj.toString());
        edit.putString("endpoint", obj2.toString());
        edit.putString("access_key", obj3.toString());
        edit.apply();
        i4.e eVar = B.f3472c;
        i4.e.m(E.f15452c, "t2.c".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static void C(Z6.f binaryMessenger, final C1323m c1323m) {
        C4.k kVar;
        k.f(binaryMessenger, "binaryMessenger");
        n fVar = (c1323m == null || (kVar = c1323m.f16684a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        J5.B b9 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.C
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    X509Certificate x509Certificate;
                    switch (i9) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                c1323m2.getClass();
                                K8 = AbstractC1198l.m(sslCertificate.getIssuedBy());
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
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                c1323m3.getClass();
                                K9 = AbstractC1198l.m(sslCertificate2.getIssuedTo());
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
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                c1323m4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                K10 = AbstractC1198l.m(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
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
                        case 3:
                            C1323m c1323m5 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                c1323m5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                K11 = AbstractC1198l.m(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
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
                        default:
                            C1323m c1323m6 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj7;
                            try {
                                c1323m6.f16684a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                K12 = AbstractC1198l.m(x509Certificate);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.C
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    X509Certificate x509Certificate;
                    switch (i10) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                c1323m2.getClass();
                                K8 = AbstractC1198l.m(sslCertificate.getIssuedBy());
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
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                c1323m3.getClass();
                                K9 = AbstractC1198l.m(sslCertificate2.getIssuedTo());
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
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                c1323m4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                K10 = AbstractC1198l.m(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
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
                        case 3:
                            C1323m c1323m5 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                c1323m5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                K11 = AbstractC1198l.m(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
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
                        default:
                            C1323m c1323m6 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj7;
                            try {
                                c1323m6.f16684a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                K12 = AbstractC1198l.m(x509Certificate);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.C
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    X509Certificate x509Certificate;
                    switch (i11) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                c1323m2.getClass();
                                K8 = AbstractC1198l.m(sslCertificate.getIssuedBy());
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
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                c1323m3.getClass();
                                K9 = AbstractC1198l.m(sslCertificate2.getIssuedTo());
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
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                c1323m4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                K10 = AbstractC1198l.m(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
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
                        case 3:
                            C1323m c1323m5 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                c1323m5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                K11 = AbstractC1198l.m(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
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
                        default:
                            C1323m c1323m6 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj7;
                            try {
                                c1323m6.f16684a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                K12 = AbstractC1198l.m(x509Certificate);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: u7.C
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    X509Certificate x509Certificate;
                    switch (i12) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                c1323m2.getClass();
                                K8 = AbstractC1198l.m(sslCertificate.getIssuedBy());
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
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                c1323m3.getClass();
                                K9 = AbstractC1198l.m(sslCertificate2.getIssuedTo());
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
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                c1323m4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                K10 = AbstractC1198l.m(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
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
                        case 3:
                            C1323m c1323m5 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                c1323m5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                K11 = AbstractC1198l.m(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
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
                        default:
                            C1323m c1323m6 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj7;
                            try {
                                c1323m6.f16684a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                K12 = AbstractC1198l.m(x509Certificate);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", (Object) fVar, obj, 16);
        if (c1323m == null) {
            b13.F(null);
        } else {
            final int i13 = 4;
            b13.F(new Z6.b() { // from class: u7.C
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    X509Certificate x509Certificate;
                    switch (i13) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                c1323m2.getClass();
                                K8 = AbstractC1198l.m(sslCertificate.getIssuedBy());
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
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                c1323m3.getClass();
                                K9 = AbstractC1198l.m(sslCertificate2.getIssuedTo());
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
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                c1323m4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                K10 = AbstractC1198l.m(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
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
                        case 3:
                            C1323m c1323m5 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                c1323m5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                K11 = AbstractC1198l.m(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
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
                        default:
                            C1323m c1323m6 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj7;
                            try {
                                c1323m6.f16684a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                K12 = AbstractC1198l.m(x509Certificate);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                    }
                }
            });
        }
    }

    public static void D(p pVar, AbstractC0213a abstractC0213a, AbstractC0213a abstractC0213a2) {
        try {
            V7.a.g(C1502k.f17666a, AbstractC0345a.m(AbstractC0345a.e(pVar, abstractC0213a, abstractC0213a2)));
        } catch (Throwable th) {
            abstractC0213a2.resumeWith(p8.a.e(th));
            throw th;
        }
    }

    public static void E(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static zzait F(AbstractC0304d abstractC0304d, String str) {
        if (r.class.isAssignableFrom(abstractC0304d.getClass())) {
            r rVar = (r) abstractC0304d;
            return new zzait(rVar.f7566a, rVar.f7567b, "google.com", null, null, null, str, null, null);
        }
        if (C0306f.class.isAssignableFrom(abstractC0304d.getClass())) {
            return new zzait(null, ((C0306f) abstractC0304d).f7554a, "facebook.com", null, null, null, str, null, null);
        }
        if (D.class.isAssignableFrom(abstractC0304d.getClass())) {
            D d4 = (D) abstractC0304d;
            return new zzait(null, d4.f7485a, "twitter.com", null, d4.f7486b, null, str, null, null);
        }
        if (C0317q.class.isAssignableFrom(abstractC0304d.getClass())) {
            return new zzait(null, ((C0317q) abstractC0304d).f7565a, "github.com", null, null, null, str, null, null);
        }
        if (A.class.isAssignableFrom(abstractC0304d.getClass())) {
            return new zzait(null, null, "playgames.google.com", null, null, ((A) abstractC0304d).f7477a, str, null, null);
        }
        if (!K.class.isAssignableFrom(abstractC0304d.getClass())) {
            throw new IllegalArgumentException("Unsupported credential type.");
        }
        K k2 = (K) abstractC0304d;
        zzait zzaitVar = k2.f7509d;
        if (zzaitVar != null) {
            return zzaitVar;
        }
        return new zzait(k2.f7507b, k2.f7508c, k2.f7506a, null, k2.f7511f, null, str, k2.f7510e, k2.f7512t);
    }

    public static A0.k a(m mVar, String str, G0.j jVar, int i9) {
        n0 n0Var = n0.f17576t;
        Map map = Collections.EMPTY_MAP;
        Uri y8 = AbstractC1506a.y(str, jVar.f2346c);
        String a2 = mVar.a();
        if (a2 == null) {
            a2 = AbstractC1506a.y(((G0.b) mVar.f2352b.get(0)).f2299a, jVar.f2346c).toString();
        }
        String str2 = a2;
        AbstractC1506a.k(y8, "The uri must be set.");
        return new A0.k(y8, 1, null, n0Var, jVar.f2344a, jVar.f2345b, str2, i9);
    }

    public static V h(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            k.e(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (V) newInstance;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        }
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static C0302b l(e7.D d4) {
        D.e eVar = new D.e();
        eVar.f1207c = d4.f11681a;
        String str = d4.f11682b;
        if (str != null) {
            eVar.f1211g = str;
        }
        String str2 = d4.f11688h;
        if (str2 != null) {
            eVar.f1212h = str2;
        }
        eVar.f1206b = d4.f11683c.booleanValue();
        String str3 = d4.f11685e;
        if (str3 != null) {
            boolean booleanValue = d4.f11686f.booleanValue();
            String str4 = d4.f11687g;
            eVar.f1209e = str3;
            eVar.f1205a = booleanValue;
            eVar.f1210f = str4;
        }
        String str5 = d4.f11684d;
        if (str5 != null) {
            eVar.f1208d = str5;
        }
        if (((String) eVar.f1207c) != null) {
            return new C0302b(eVar);
        }
        throw new IllegalArgumentException("Cannot build ActionCodeSettings with null URL. Call #setUrl(String) before calling build()");
    }

    public static AbstractC0304d n(Map map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (map.get("token") != null) {
            Integer num = (Integer) map.get("token");
            num.getClass();
            AbstractC0304d abstractC0304d = (AbstractC0304d) C0692d.f11775v.get(num);
            if (abstractC0304d != null) {
                return abstractC0304d;
            }
            throw AbstractC1198l.k();
        }
        Object obj = map.get("signInMethod");
        Objects.requireNonNull(obj);
        String str6 = (String) obj;
        str = (String) map.get("secret");
        str2 = (String) map.get("idToken");
        str3 = (String) map.get("accessToken");
        str4 = (String) map.get("rawNonce");
        switch (str6) {
            case "twitter.com":
                Objects.requireNonNull(str3);
                Objects.requireNonNull(str);
                return new D(str3, str);
            case "playgames.google.com":
                Object obj2 = map.get("serverAuthCode");
                Objects.requireNonNull(obj2);
                return new A((String) obj2);
            case "google.com":
                return new r(str2, str3);
            case "facebook.com":
                Objects.requireNonNull(str3);
                return new C0306f(str3);
            case "oauth":
                Object obj3 = map.get("providerId");
                Objects.requireNonNull(obj3);
                String str7 = (String) obj3;
                com.google.android.gms.common.internal.D.d(str7);
                String str8 = str3 != null ? str3 : null;
                if (str4 == null) {
                    Objects.requireNonNull(str2);
                    str5 = null;
                } else {
                    Objects.requireNonNull(str2);
                    str5 = str4;
                }
                com.google.android.gms.common.internal.D.e(str7, "Must specify a non-empty providerId");
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str8)) {
                    throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
                }
                return new K(str7, str2, str8, null, null, null, str5);
            case "phone":
                Object obj4 = map.get("verificationId");
                Objects.requireNonNull(obj4);
                Object obj5 = map.get("smsCode");
                Objects.requireNonNull(obj5);
                return u.k((String) obj4, (String) obj5);
            case "password":
                Object obj6 = map.get("email");
                Objects.requireNonNull(obj6);
                String str9 = (String) obj6;
                Objects.requireNonNull(str);
                com.google.android.gms.common.internal.D.d(str9);
                com.google.android.gms.common.internal.D.d(str);
                return new C0305e(str9, str, null, null, false);
            case "github.com":
                Objects.requireNonNull(str3);
                return new C0317q(str3);
            case "emailLink":
                Object obj7 = map.get("email");
                Objects.requireNonNull(obj7);
                Object obj8 = map.get("emailLink");
                Objects.requireNonNull(obj8);
                return D3.c.H((String) obj7, (String) obj8);
            default:
                return null;
        }
    }

    public static HashSet q(Object... objArr) {
        HashSet hashSet = new HashSet(s.D(objArr.length));
        y7.f.H(objArr, hashSet);
        return hashSet;
    }

    public static ArrayList s(O o8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(o8.f11729a.b());
        arrayList.add(o8.f11730b);
        return arrayList;
    }

    public static ArrayList t(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            if (tVar instanceof z) {
                String str = ((z) tVar).f7588d;
                z zVar = (z) tVar;
                String str2 = zVar.f7586b;
                Double valueOf = Double.valueOf(zVar.f7587c);
                I i9 = new I();
                i9.f11710a = str2;
                i9.f11711b = valueOf;
                i9.f11712c = "phone";
                String str3 = zVar.f7585a;
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"uid\" is null.");
                }
                i9.f11713d = str3;
                i9.f11714e = str;
                arrayList2.add(i9);
            } else {
                String f9 = tVar.f();
                Double valueOf2 = Double.valueOf(tVar.h());
                String a2 = tVar.a();
                String i10 = tVar.i();
                I i11 = new I();
                i11.f11710a = f9;
                i11.f11711b = valueOf2;
                i11.f11712c = i10;
                if (a2 == null) {
                    throw new IllegalStateException("Nonnull field \"uid\" is null.");
                }
                i11.f11713d = a2;
                i11.f11714e = null;
                arrayList2.add(i11);
            }
        }
        return arrayList2;
    }

    public static F u(AbstractC0304d abstractC0304d) {
        if (abstractC0304d == null) {
            return null;
        }
        int hashCode = abstractC0304d.hashCode();
        C0692d.f11775v.put(Integer.valueOf(hashCode), abstractC0304d);
        String h9 = abstractC0304d.h();
        String i9 = abstractC0304d.i();
        Long valueOf = Long.valueOf(hashCode);
        String str = abstractC0304d instanceof K ? ((K) abstractC0304d).f7508c : null;
        F f9 = new F();
        if (h9 == null) {
            throw new IllegalStateException("Nonnull field \"providerId\" is null.");
        }
        f9.f11694a = h9;
        if (i9 == null) {
            throw new IllegalStateException("Nonnull field \"signInMethod\" is null.");
        }
        f9.f11695b = i9;
        f9.f11696c = valueOf;
        f9.f11697d = str;
        return f9;
    }

    public static N v(W w9) {
        Y4.V v9 = w9.f7941b;
        e7.E e9 = null;
        if (v9 != null) {
            Boolean valueOf = Boolean.valueOf(v9.f7939d);
            String str = v9.f7936a;
            boolean equals = "github.com".equals(str);
            C1427e c1427e = v9.f7938c;
            String str2 = equals ? (String) c1427e.get("login") : "twitter.com".equals(str) ? (String) c1427e.get("screen_name") : null;
            e7.E e10 = new e7.E();
            e10.f11689a = valueOf;
            e10.f11690b = str;
            e10.f11691c = str2;
            e10.f11692d = null;
            e10.f11693e = c1427e;
            e9 = e10;
        }
        F u6 = u(w9.f7942c);
        O w10 = w(w9.f7940a);
        N n2 = new N();
        n2.f11726a = w10;
        n2.f11727b = e9;
        n2.f11728c = u6;
        return n2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        if (org.apache.tika.utils.StringUtils.EMPTY.equals(r4) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0046, code lost:
    
        if (org.apache.tika.utils.StringUtils.EMPTY.equals(r8) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static O w(AbstractC0315o abstractC0315o) {
        Long l;
        Long l8;
        String uri;
        String uri2;
        ArrayList arrayList = null;
        if (abstractC0315o == null) {
            return null;
        }
        C0329g c0329g = (C0329g) abstractC0315o;
        C0326d c0326d = c0329g.f7966b;
        String str = c0326d.f7954c;
        String str2 = c0326d.f7957f;
        Boolean valueOf = Boolean.valueOf(c0326d.f7959u);
        Boolean valueOf2 = Boolean.valueOf(abstractC0315o.i());
        C0330h c0330h = c0329g.f7973v;
        if (c0330h != null) {
            l = Long.valueOf(c0330h.f7979b);
            l8 = Long.valueOf(c0329g.f7973v.f7978a);
        } else {
            l = null;
            l8 = null;
        }
        C0326d c0326d2 = c0329g.f7966b;
        String str3 = c0326d2.f7958t;
        Uri b9 = c0326d2.b();
        if (b9 != null) {
            uri = b9.toString();
        }
        uri = null;
        String str4 = c0329g.f7966b.f7952a;
        String h9 = abstractC0315o.h();
        P p9 = new P();
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"uid\" is null.");
        }
        p9.f11731a = str4;
        p9.f11732b = str2;
        p9.f11733c = str;
        p9.f11734d = uri;
        p9.f11735e = str3;
        p9.f11736f = valueOf2;
        p9.f11737g = valueOf;
        p9.f11738h = null;
        p9.f11739i = h9;
        p9.f11740j = null;
        p9.f11741k = l;
        p9.l = l8;
        ArrayList arrayList2 = c0329g.f7969e;
        ArrayList arrayList3 = new ArrayList();
        if (arrayList2 != null) {
            Iterator it = new ArrayList(arrayList2).iterator();
            while (it.hasNext()) {
                X4.E e9 = (X4.E) it.next();
                if (e9 != null && !"firebase".equals(e9.g())) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("displayName", e9.f());
                    hashMap.put("email", e9.e());
                    hashMap.put("isEmailVerified", Boolean.valueOf(e9.c()));
                    hashMap.put("phoneNumber", e9.d());
                    Uri b10 = e9.b();
                    if (b10 != null) {
                        uri2 = b10.toString();
                    }
                    uri2 = null;
                    hashMap.put("photoUrl", uri2);
                    hashMap.put("uid", e9.a() == null ? StringUtils.EMPTY : e9.a());
                    hashMap.put("providerId", e9.g());
                    hashMap.put("isAnonymous", Boolean.FALSE);
                    arrayList3.add(hashMap);
                }
            }
            arrayList = arrayList3;
        }
        O o8 = new O();
        o8.f11729a = p9;
        if (arrayList == null) {
            throw new IllegalStateException("Nonnull field \"providerData\" is null.");
        }
        o8.f11730b = arrayList;
        return o8;
    }

    public static H y(C0316p c0316p) {
        String str = c0316p.f7563a;
        Map map = (Map) c0316p.f7564b.get("firebase");
        String str2 = map != null ? (String) map.get("sign_in_provider") : null;
        Integer num = (Integer) c0316p.f7564b.get("auth_time");
        Long valueOf = Long.valueOf((num == null ? 0L : num.longValue()) * 1000);
        Integer num2 = (Integer) c0316p.f7564b.get("exp");
        Long valueOf2 = Long.valueOf((num2 == null ? 0L : num2.longValue()) * 1000);
        Integer num3 = (Integer) c0316p.f7564b.get("iat");
        Long valueOf3 = Long.valueOf((num3 != null ? num3.longValue() : 0L) * 1000);
        Map map2 = c0316p.f7564b;
        Map map3 = (Map) map2.get("firebase");
        String str3 = map3 != null ? (String) map3.get("sign_in_second_factor") : null;
        H h9 = new H();
        h9.f11703a = str;
        h9.f11704b = valueOf2;
        h9.f11705c = valueOf;
        h9.f11706d = valueOf3;
        h9.f11707e = str2;
        h9.f11708f = map2;
        h9.f11709g = str3;
        return h9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e5, code lost:
    
        if (r9 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0144, code lost:
    
        r14 = J2.N.G(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014c, code lost:
    
        if (O2.a.b(r4) == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014f, code lost:
    
        q2.s.c().execute(new r2.RunnableC1205s(r14, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015c, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015d, code lost:
    
        O2.a.a(r14, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void z(HashMap hashMap) {
        String[] strArr;
        List list;
        int i9 = 0;
        C1206t c1206t = C1206t.f15715a;
        if (O2.a.b(C1206t.class)) {
            return;
        }
        try {
            boolean z8 = C1206t.f15717c.get();
            C1206t c1206t2 = C1206t.f15715a;
            if (!z8) {
                c1206t2.b();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                ConcurrentHashMap concurrentHashMap = C1206t.f15719e;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z9 = false;
                while (i10 <= length) {
                    boolean z10 = k.h(str2.charAt(!z9 ? i10 : length), 32) <= 0;
                    if (z9) {
                        if (!z10) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z10) {
                        i10++;
                    } else {
                        z9 = true;
                    }
                }
                String N8 = J2.N.N(c1206t2.c(str, str2.subSequence(i10, length + 1).toString()));
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 != null) {
                        Pattern compile = Pattern.compile(",");
                        k.e(compile, "compile(...)");
                        P7.h.M(0);
                        Matcher matcher = compile.matcher(str3);
                        if (matcher.find()) {
                            ArrayList arrayList = new ArrayList(10);
                            int i11 = 0;
                            do {
                                arrayList.add(str3.subSequence(i11, matcher.start()).toString());
                                i11 = matcher.end();
                            } while (matcher.find());
                            arrayList.add(str3.subSequence(i11, str3.length()).toString());
                            list = arrayList;
                        } else {
                            list = AbstractC1198l.m(str3.toString());
                        }
                        strArr = (String[]) list.toArray(new String[0]);
                    }
                    strArr = new String[0];
                    Object[] elements = Arrays.copyOf(strArr, strArr.length);
                    k.f(elements, "elements");
                    LinkedHashSet linkedHashSet = new LinkedHashSet(s.D(elements.length));
                    y7.f.H(elements, linkedHashSet);
                    if (linkedHashSet.contains(N8)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (strArr.length == 0) {
                        sb.append(N8);
                    } else if (strArr.length < 5) {
                        sb.append(str3);
                        sb.append(",");
                        sb.append(N8);
                    } else {
                        for (int i12 = 1; i12 < 5; i12++) {
                            sb.append(strArr[i12]);
                            sb.append(",");
                        }
                        sb.append(N8);
                        linkedHashSet.remove(strArr[0]);
                    }
                    concurrentHashMap.put(str, sb.toString());
                } else {
                    concurrentHashMap.put(str, N8);
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, C1206t.class);
        }
    }

    public abstract Typeface b(Context context, K.e eVar, Resources resources, int i9);

    public abstract Typeface c(Context context, R.i[] iVarArr, int i9);

    public Typeface d(Context context, List list, int i9) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface e(Context context, InputStream inputStream) {
        File v9 = u2.i.v(context);
        if (v9 == null) {
            return null;
        }
        try {
            if (u2.i.q(v9, inputStream)) {
                return Typeface.createFromFile(v9.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            v9.delete();
        }
    }

    public Typeface f(Context context, Resources resources, int i9, String str, int i10) {
        File v9 = u2.i.v(context);
        if (v9 == null) {
            return null;
        }
        try {
            if (u2.i.p(v9, resources, i9)) {
                return Typeface.createFromFile(v9.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            v9.delete();
        }
    }

    public abstract Intent g(AbstractActivityC0918A abstractActivityC0918A, Object obj);

    public R.i j(R.i[] iVarArr, int i9) {
        new C1563d(8);
        int i10 = (i9 & 1) == 0 ? 400 : 700;
        boolean z8 = (i9 & 2) != 0;
        R.i iVar = null;
        int i11 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        for (R.i iVar2 : iVarArr) {
            int abs = (Math.abs(iVar2.f5654c - i10) * 2) + (iVar2.f5655d == z8 ? 0 : 1);
            if (iVar == null || i11 > abs) {
                iVar = iVar2;
                i11 = abs;
            }
        }
        return iVar;
    }

    public abstract Method k(Class cls, Field field);

    public abstract Constructor m(Class cls);

    public abstract String[] o(Class cls);

    public C0363a p(AbstractActivityC0918A abstractActivityC0918A, Object obj) {
        return null;
    }

    public abstract boolean r(Class cls);

    public abstract Object x(Intent intent, int i9);
}
