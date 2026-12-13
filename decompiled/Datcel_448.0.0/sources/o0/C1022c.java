package o0;

import B.j;
import B2.v;
import C0.C0010c;
import J5.B;
import R2.C;
import T7.d;
import T7.l;
import Z6.f;
import a.AbstractC0345a;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC0404o;
import androidx.lifecycle.P;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.linn.datcel.R;
import e3.g;
import f0.C0714d;
import h.e;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import l0.AbstractActivityC0918A;
import o0.C1022c;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import p0.C1054b;
import p7.C1071I;
import q7.C1173a;
import q7.C1174b;
import q7.C1175c;
import q7.C1177e;
import r2.AbstractC1192f;
import t.D;
import t.E;
import t.p;
import t.q;
import u3.k;
import u5.C1290b;
import u5.InterfaceC1292d;
import u7.AbstractC1330t;
import w5.C1420a;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: o0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1022c implements d {

    /* renamed from: a, reason: collision with root package name */
    public Object f14494a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14495b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14496c;

    public /* synthetic */ C1022c(Object obj, Object obj2, Object obj3) {
        this.f14494a = obj;
        this.f14495b = obj2;
        this.f14496c = obj3;
    }

    public static Bundle e(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    public static void j(f fVar, final C1022c c1022c) {
        C1175c c1175c = C1175c.f15636d;
        Object obj = null;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", (Object) c1175c, obj, 16);
        if (c1022c != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c1022c) { // from class: q7.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1022c f15638b;

                {
                    this.f15638b = c1022c;
                }

                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    switch (i9) {
                        case 0:
                            C1022c c1022c2 = this.f15638b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1022c2.c((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.x(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1022c c1022c3 = this.f15638b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, c1022c3.h((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.x(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1022c c1022c4 = this.f15638b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, c1022c4.i((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1177e) arrayList5.get(2), (C1173a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1192f.x(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1022c c1022c5 = this.f15638b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1022c5.k());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1192f.x(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1022c c1022c6 = this.f15638b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1022c6.getClass();
                                ((Context) c1022c6.f14494a).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC1192f.x(th5);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", (Object) c1175c, obj, 16);
        if (c1022c != null) {
            final int i10 = 1;
            b10.F(new Z6.b(c1022c) { // from class: q7.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1022c f15638b;

                {
                    this.f15638b = c1022c;
                }

                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    switch (i10) {
                        case 0:
                            C1022c c1022c2 = this.f15638b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1022c2.c((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.x(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1022c c1022c3 = this.f15638b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, c1022c3.h((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.x(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1022c c1022c4 = this.f15638b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, c1022c4.i((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1177e) arrayList5.get(2), (C1173a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1192f.x(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1022c c1022c5 = this.f15638b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1022c5.k());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1192f.x(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1022c c1022c6 = this.f15638b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1022c6.getClass();
                                ((Context) c1022c6.f14494a).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC1192f.x(th5);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", (Object) c1175c, obj, 16);
        if (c1022c != null) {
            final int i11 = 2;
            b11.F(new Z6.b(c1022c) { // from class: q7.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1022c f15638b;

                {
                    this.f15638b = c1022c;
                }

                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    switch (i11) {
                        case 0:
                            C1022c c1022c2 = this.f15638b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1022c2.c((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.x(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1022c c1022c3 = this.f15638b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, c1022c3.h((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.x(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1022c c1022c4 = this.f15638b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, c1022c4.i((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1177e) arrayList5.get(2), (C1173a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1192f.x(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1022c c1022c5 = this.f15638b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1022c5.k());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1192f.x(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1022c c1022c6 = this.f15638b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1022c6.getClass();
                                ((Context) c1022c6.f14494a).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC1192f.x(th5);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", (Object) c1175c, obj, 16);
        if (c1022c != null) {
            final int i12 = 3;
            b12.F(new Z6.b(c1022c) { // from class: q7.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1022c f15638b;

                {
                    this.f15638b = c1022c;
                }

                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    switch (i12) {
                        case 0:
                            C1022c c1022c2 = this.f15638b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1022c2.c((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.x(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1022c c1022c3 = this.f15638b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, c1022c3.h((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.x(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1022c c1022c4 = this.f15638b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, c1022c4.i((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1177e) arrayList5.get(2), (C1173a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1192f.x(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1022c c1022c5 = this.f15638b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1022c5.k());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1192f.x(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1022c c1022c6 = this.f15638b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1022c6.getClass();
                                ((Context) c1022c6.f14494a).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC1192f.x(th5);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", (Object) c1175c, obj, 16);
        if (c1022c == null) {
            b13.F(null);
        } else {
            final int i13 = 4;
            b13.F(new Z6.b(c1022c) { // from class: q7.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1022c f15638b;

                {
                    this.f15638b = c1022c;
                }

                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    switch (i13) {
                        case 0:
                            C1022c c1022c2 = this.f15638b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1022c2.c((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.x(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1022c c1022c3 = this.f15638b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, c1022c3.h((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.x(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1022c c1022c4 = this.f15638b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, c1022c4.i((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1177e) arrayList5.get(2), (C1173a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1192f.x(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1022c c1022c5 = this.f15638b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1022c5.k());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1192f.x(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1022c c1022c6 = this.f15638b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1022c6.getClass();
                                ((Context) c1022c6.f14494a).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC1192f.x(th5);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        }
    }

    public static void l(HashMap hashMap) {
        if (!"websocket".equals(hashMap.get("upgrade"))) {
            throw new p5.d("connection failed: missing header field in server handshake: Upgrade");
        }
        if (!"upgrade".equals(hashMap.get("connection"))) {
            throw new p5.d("connection failed: missing header field in server handshake: Connection");
        }
    }

    public static void m(String str) {
        int parseInt = Integer.parseInt(str.substring(9, 12));
        if (parseInt == 407) {
            throw new p5.d("connection failed: proxy authentication not supported");
        }
        if (parseInt == 404) {
            throw new p5.d("connection failed: 404 not found");
        }
        if (parseInt != 101) {
            throw new p5.d(e.i(parseInt, "connection failed: unknown status code "));
        }
    }

    @Override // T7.d
    public Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        Object E8 = ((d) this.f14494a).E(new l(eVar, (C0714d) this.f14495b, (C1071I) this.f14496c), interfaceC1572f);
        return E8 == A7.a.f168a ? E8 : C1502k.f17666a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int a(int i9) {
        BiometricManager biometricManager;
        int a2;
        BiometricPrompt.CryptoObject O5;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            BiometricManager biometricManager2 = (BiometricManager) this.f14495b;
            if (biometricManager2 != null) {
                return q.a(biometricManager2, i9);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!D2.e.r(i9)) {
            return -2;
        }
        if (i9 == 0) {
            return 12;
        }
        k kVar = (k) this.f14494a;
        Context context = kVar.f16552a;
        if (D.a(context) == null) {
            return 12;
        }
        int i11 = 0;
        if (D2.e.p(i9)) {
            KeyguardManager a4 = D.a(context);
            return a4 == null ? false : D.b(a4) ? 0 : 11;
        }
        if (i10 != 29) {
            if (i10 != 28) {
                return b();
            }
            if (!((context == null || context.getPackageManager() == null || !E.a(context.getPackageManager())) ? false : true)) {
                return 12;
            }
            KeyguardManager a6 = D.a(kVar.f16552a);
            return !(a6 == null ? false : D.b(a6)) ? b() : b() == 0 ? 0 : -1;
        }
        if ((i9 & 255) == 255) {
            BiometricManager biometricManager3 = (BiometricManager) this.f14495b;
            if (biometricManager3 != null) {
                return p.a(biometricManager3);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        Method c3 = p.c();
        if (c3 != null && (O5 = E2.e.O(E2.e.h())) != null) {
            try {
                Object invoke = c3.invoke((BiometricManager) this.f14495b, O5);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException e9) {
                e = e9;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                biometricManager = (BiometricManager) this.f14495b;
                if (biometricManager != null) {
                }
                String str = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30) {
                    while (r4 < r3) {
                    }
                }
                r2 = false;
                return r2 ? a2 : a2;
            } catch (IllegalArgumentException e10) {
                e = e10;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                biometricManager = (BiometricManager) this.f14495b;
                if (biometricManager != null) {
                }
                String str2 = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30) {
                }
                r2 = false;
                if (r2) {
                }
            } catch (InvocationTargetException e11) {
                e = e11;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                biometricManager = (BiometricManager) this.f14495b;
                if (biometricManager != null) {
                }
                String str22 = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30) {
                }
                r2 = false;
                if (r2) {
                }
            }
        }
        biometricManager = (BiometricManager) this.f14495b;
        if (biometricManager != null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            a2 = 1;
        } else {
            a2 = p.a(biometricManager);
        }
        String str222 = Build.MODEL;
        if (Build.VERSION.SDK_INT < 30 && str222 != null) {
            for (String str3 : context.getResources().getStringArray(R.array.assume_strong_biometrics_models)) {
                if (str222.equals(str3)) {
                    break;
                }
            }
        }
        r2 = false;
        if (r2 && a2 == 0) {
            KeyguardManager a9 = D.a(kVar.f16552a);
            if (!(a9 == null ? false : D.b(a9))) {
                i11 = b();
            } else if (b() != 0) {
                i11 = -1;
            }
            return i11;
        }
    }

    public int b() {
        k kVar = (k) this.f14496c;
        if (kVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = kVar.f16552a;
        FingerprintManager d4 = k.d(context);
        if (d4 == null || !d4.isHardwareDetected()) {
            return 12;
        }
        FingerprintManager d7 = k.d(context);
        return (d7 == null || !d7.hasEnrolledFingerprints()) ? 11 : 0;
    }

    public Boolean c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName resolveActivity = intent.resolveActivity(((Context) ((g) this.f14495b).f11555b).getPackageManager());
        return (resolveActivity == null ? null : resolveActivity.toShortString()) == null ? Boolean.FALSE : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(r3));
    }

    public void d(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        HashMap hashMap = (HashMap) this.f14495b;
        HashMap hashMap2 = (HashMap) this.f14494a;
        x5.f fVar = new x5.f(byteArrayOutputStream, hashMap2, hashMap, (C1420a) this.f14496c);
        InterfaceC1292d interfaceC1292d = (InterfaceC1292d) hashMap2.get(obj.getClass());
        if (interfaceC1292d != null) {
            interfaceC1292d.a(obj, fVar);
        } else {
            throw new C1290b("No encoder for " + obj.getClass());
        }
    }

    public byte[] f() {
        URI uri = (URI) this.f14494a;
        String path = uri.getPath();
        String query = uri.getQuery();
        StringBuilder b9 = j.b(path);
        b9.append(query == null ? StringUtils.EMPTY : "?".concat(query));
        String sb = b9.toString();
        String host = uri.getHost();
        if (uri.getPort() != -1) {
            StringBuilder c3 = j.c(host, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            c3.append(uri.getPort());
            host = c3.toString();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", host);
        linkedHashMap.put("Upgrade", "websocket");
        linkedHashMap.put("Connection", "Upgrade");
        linkedHashMap.put("Sec-WebSocket-Version", "13");
        linkedHashMap.put("Sec-WebSocket-Key", (String) this.f14495b);
        HashMap hashMap = (HashMap) this.f14496c;
        for (String str : hashMap.keySet()) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, (String) hashMap.get(str));
            }
        }
        StringBuilder b10 = j.b(v.k("GET ", sb, " HTTP/1.1\r\n"));
        String str2 = new String();
        for (String str3 : linkedHashMap.keySet()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(str3);
            sb2.append(": ");
            str2 = v.n(sb2, (String) linkedHashMap.get(str3), "\r\n");
        }
        b10.append(str2);
        byte[] bytes = AbstractC1330t.c(b10.toString(), "\r\n").getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    public V g(kotlin.jvm.internal.e eVar, String key) {
        V viewModel;
        kotlin.jvm.internal.k.f(key, "key");
        Z z8 = (Z) this.f14494a;
        z8.getClass();
        LinkedHashMap linkedHashMap = z8.f9091a;
        V v9 = (V) linkedHashMap.get(key);
        boolean d4 = eVar.d(v9);
        X factory = (X) this.f14495b;
        if (d4) {
            if (factory instanceof T) {
                T t5 = (T) factory;
                kotlin.jvm.internal.k.c(v9);
                t5.getClass();
                AbstractC0404o abstractC0404o = t5.f9082d;
                if (abstractC0404o != null) {
                    O1.e eVar2 = t5.f9083e;
                    kotlin.jvm.internal.k.c(eVar2);
                    P.a(v9, eVar2, abstractC0404o);
                }
            }
            kotlin.jvm.internal.k.d(v9, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return v9;
        }
        C1021b c1021b = new C1021b((com.google.crypto.tink.internal.g) this.f14496c);
        ((LinkedHashMap) c1021b.f10757a).put(C1054b.f14896a, key);
        kotlin.jvm.internal.k.f(factory, "factory");
        try {
            try {
                viewModel = factory.c(eVar, c1021b);
            } catch (AbstractMethodError unused) {
                viewModel = factory.b(AbstractC0345a.h(eVar), c1021b);
            }
        } catch (AbstractMethodError unused2) {
            viewModel = factory.a(AbstractC0345a.h(eVar));
        }
        kotlin.jvm.internal.k.f(viewModel, "viewModel");
        V v10 = (V) linkedHashMap.put(key, viewModel);
        if (v10 != null) {
            v10.a();
        }
        return viewModel;
    }

    public Boolean h(String str, Map map, Boolean bool) {
        if (((AbstractActivityC0918A) this.f14496c) == null) {
            throw new C1174b();
        }
        Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", e(map));
        if (bool.booleanValue() && Build.VERSION.SDK_INT >= 30) {
            putExtra.addFlags(1024);
        }
        try {
            ((AbstractActivityC0918A) this.f14496c).startActivity(putExtra);
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    public Boolean i(String str, Boolean bool, C1177e c1177e, C1173a c1173a) {
        if (((AbstractActivityC0918A) this.f14496c) == null) {
            throw new C1174b();
        }
        Bundle e9 = e(c1177e.f15641c);
        if (bool.booleanValue()) {
            Iterator it = c1177e.f15641c.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                    lowerCase.getClass();
                    switch (lowerCase) {
                    }
                } else {
                    Uri parse = Uri.parse(str);
                    AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f14496c;
                    C0010c c0010c = new C0010c();
                    ((Intent) c0010c.f819b).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", c1173a.f15634a.booleanValue() ? 1 : 0);
                    l5.g b9 = c0010c.b();
                    Intent intent = (Intent) b9.f14178b;
                    intent.putExtra("com.android.browser.headers", e9);
                    try {
                        intent.setData(parse);
                        abstractActivityC0918A.startActivity(intent, (Bundle) b9.f14179c);
                        return Boolean.TRUE;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
            }
        }
        AbstractActivityC0918A abstractActivityC0918A2 = (AbstractActivityC0918A) this.f14496c;
        boolean booleanValue = c1177e.f15639a.booleanValue();
        boolean booleanValue2 = c1177e.f15640b.booleanValue();
        int i9 = WebViewActivity.f12875e;
        try {
            ((AbstractActivityC0918A) this.f14496c).startActivity(new Intent(abstractActivityC0918A2, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", booleanValue).putExtra("enableDomStorage", booleanValue2).putExtra("com.android.browser.headers", e9));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused2) {
            return Boolean.FALSE;
        }
    }

    public Boolean k() {
        String str;
        List list = Collections.EMPTY_LIST;
        PackageManager packageManager = ((Context) this.f14494a).getPackageManager();
        List arrayList = list == null ? new ArrayList() : list;
        ResolveInfo resolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveActivity != null) {
            String str2 = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str2);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                str = (String) it.next();
                intent.setPackage(str);
                if (packageManager.resolveService(intent, 0) != null) {
                    break;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 30) {
                    Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
                }
                str = null;
            }
        }
        return Boolean.valueOf(str != null);
    }

    public C1022c(Z store, X factory, com.google.crypto.tink.internal.g extras) {
        kotlin.jvm.internal.k.f(store, "store");
        kotlin.jvm.internal.k.f(factory, "factory");
        kotlin.jvm.internal.k.f(extras, "extras");
        this.f14494a = store;
        this.f14495b = factory;
        this.f14496c = extras;
    }

    public C1022c(k kVar) {
        this.f14494a = kVar;
        int i9 = Build.VERSION.SDK_INT;
        Context context = kVar.f16552a;
        this.f14495b = i9 >= 29 ? p.b(context) : null;
        this.f14496c = i9 <= 29 ? new k(context, (byte) 0) : null;
    }
}
