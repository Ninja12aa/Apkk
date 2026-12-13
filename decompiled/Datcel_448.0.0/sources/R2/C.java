package R2;

import J2.T;
import S0.f0;
import S0.i0;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0316p;
import Y0.C0320c;
import Y4.C0329g;
import Y4.O;
import a1.I;
import a3.InterfaceC0361b;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import b2.C0423b;
import b2.InterfaceC0429h;
import c0.C0505n;
import c0.C0506o;
import c0.C0507p;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzaeu;
import com.google.android.gms.internal.p002firebaseauthapi.zzahk;
import com.google.android.gms.internal.p002firebaseauthapi.zzv;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import p7.C1089m;
import u7.AbstractC1330t;
import x7.C1502k;
import y0.AbstractC1506a;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class C implements T, T7.d, Continuation, Z6.p, Z6.c, InterfaceC0361b, Z6.d, InterfaceC0429h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5716a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5717b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5718c;

    public /* synthetic */ C(int i9, Object obj, Object obj2) {
        this.f5716a = i9;
        this.f5717b = obj;
        this.f5718c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0083 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(C c3, JSONArray jSONArray) {
        String str;
        c3.getClass();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            String string = jSONArray.getString(i11);
            for (int i12 : B.j.e(4)) {
                if (i12 == 1) {
                    str = "DeviceOrientation.portraitUp";
                } else if (i12 == 2) {
                    str = "DeviceOrientation.portraitDown";
                } else if (i12 == 3) {
                    str = "DeviceOrientation.landscapeLeft";
                } else {
                    if (i12 != 4) {
                        throw null;
                    }
                    str = "DeviceOrientation.landscapeRight";
                }
                if (str.equals(string)) {
                    int d4 = B.j.d(i12);
                    if (d4 == 0) {
                        i9 |= 1;
                    } else if (d4 == 1) {
                        i9 |= 4;
                    } else if (d4 == 2) {
                        i9 |= 2;
                    } else if (d4 == 3) {
                        i9 |= 8;
                    }
                    if (i10 == 0) {
                        i10 = i9;
                    }
                }
            }
            throw new NoSuchFieldException(U4.e.h("No such DeviceOrientation: ", string));
        }
        if (i9 == 0) {
            return -1;
        }
        switch (i9) {
            case 2:
                return 0;
            case 3:
            case 6:
            case 7:
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            case 12:
            case 13:
            case 14:
                if (i10 == 2) {
                    return 0;
                }
                if (i10 != 4) {
                    return i10 != 8 ? 1 : 8;
                }
                return 9;
            case 4:
                return 9;
            case 5:
                return 12;
            case 10:
                return 11;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return 2;
            case 15:
                return 13;
        }
    }

    public static ArrayList c(C c3, JSONArray jSONArray) {
        c3.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            String string = jSONArray.getString(i9);
            for (Y6.b bVar : Y6.b.values()) {
                if (bVar.f8039a.equals(string)) {
                    int ordinal = bVar.ordinal();
                    if (ordinal == 0) {
                        arrayList.add(Y6.b.TOP_OVERLAYS);
                    } else if (ordinal == 1) {
                        arrayList.add(Y6.b.BOTTOM_OVERLAYS);
                    }
                }
            }
            throw new NoSuchFieldException(U4.e.h("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    public static int d(C c3, String str) {
        String str2;
        c3.getClass();
        for (int i9 : B.j.e(4)) {
            if (i9 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i9 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i9 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i9 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int d4 = B.j.d(i9);
                if (d4 == 0) {
                    return 1;
                }
                if (d4 != 1) {
                    return d4 != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(U4.e.h("No such SystemUiMode: ", str));
    }

    public static D6.i e(C c3, JSONObject jSONObject) {
        c3.getClass();
        return new D6.i(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? U4.e.a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, jSONObject.isNull("systemNavigationBarIconBrightness") ? 0 : U4.e.a(jSONObject.getString("systemNavigationBarIconBrightness")), !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    public static HashMap g(String str, int i9, int i10, int i11, int i12) {
        HashMap hashMap = new HashMap();
        hashMap.put("text", str);
        AbstractC1330t.h(i9, hashMap, "selectionBase", i10, "selectionExtent");
        AbstractC1330t.h(i11, hashMap, "composingBase", i12, "composingExtent");
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    @Override // T7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        T7.j jVar;
        int i9;
        Throwable th;
        U7.m mVar;
        C c3;
        T7.e eVar2;
        T7.m mVar2;
        int i10;
        C1089m c1089m;
        switch (this.f5716a) {
            case 2:
                if (interfaceC1572f instanceof T7.j) {
                    jVar = (T7.j) interfaceC1572f;
                    int i11 = jVar.f6570b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        jVar.f6570b = i11 - Integer.MIN_VALUE;
                        Object obj = jVar.f6569a;
                        A7.a aVar = A7.a.f168a;
                        i9 = jVar.f6570b;
                        if (i9 != 0) {
                            p8.a.B(obj);
                            U7.m mVar3 = new U7.m(eVar, jVar.getContext());
                            try {
                                C0505n c0505n = (C0505n) this.f5717b;
                                jVar.f6572d = this;
                                jVar.f6573e = eVar;
                                jVar.f6574f = mVar3;
                                jVar.f6570b = 1;
                                if (c0505n.invoke(mVar3, jVar) == aVar) {
                                    return aVar;
                                }
                                c3 = this;
                                eVar2 = eVar;
                                mVar = mVar3;
                            } catch (Throwable th2) {
                                th = th2;
                                mVar = mVar3;
                                mVar.releaseIntercepted();
                                throw th;
                            }
                        } else {
                            if (i9 != 1) {
                                if (i9 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                p8.a.B(obj);
                                return C1502k.f17666a;
                            }
                            mVar = jVar.f6574f;
                            eVar2 = jVar.f6573e;
                            c3 = jVar.f6572d;
                            try {
                                p8.a.B(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                mVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        mVar.releaseIntercepted();
                        T7.s sVar = (T7.s) c3.f5718c;
                        jVar.f6572d = null;
                        jVar.f6573e = null;
                        jVar.f6574f = null;
                        jVar.f6570b = 2;
                        sVar.E(eVar2, jVar);
                        return aVar;
                    }
                }
                jVar = new T7.j(this, interfaceC1572f);
                Object obj2 = jVar.f6569a;
                A7.a aVar2 = A7.a.f168a;
                i9 = jVar.f6570b;
                if (i9 != 0) {
                }
                mVar.releaseIntercepted();
                T7.s sVar2 = (T7.s) c3.f5718c;
                jVar.f6572d = null;
                jVar.f6573e = null;
                jVar.f6574f = null;
                jVar.f6570b = 2;
                sVar2.E(eVar2, jVar);
                return aVar2;
            case 3:
                Object E8 = ((C) this.f5717b).E(new T7.l(new kotlin.jvm.internal.p(), eVar, (C0507p) this.f5718c), interfaceC1572f);
                return E8 == A7.a.f168a ? E8 : C1502k.f17666a;
            default:
                if (interfaceC1572f instanceof T7.m) {
                    mVar2 = (T7.m) interfaceC1572f;
                    int i12 = mVar2.f6585b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        mVar2.f6585b = i12 - Integer.MIN_VALUE;
                        Object obj3 = mVar2.f6584a;
                        A7.a aVar3 = A7.a.f168a;
                        i10 = mVar2.f6585b;
                        if (i10 != 0) {
                            p8.a.B(obj3);
                            C c9 = (C) this.f5717b;
                            C1089m c1089m2 = new C1089m((C0506o) this.f5718c, eVar);
                            try {
                                mVar2.f6587d = c1089m2;
                                mVar2.f6585b = 1;
                                if (c9.E(c1089m2, mVar2) == aVar3) {
                                    return aVar3;
                                }
                            } catch (U7.a e9) {
                                e = e9;
                                c1089m = c1089m2;
                                if (e.f6847a != c1089m) {
                                    throw e;
                                }
                                return C1502k.f17666a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c1089m = mVar2.f6587d;
                            try {
                                p8.a.B(obj3);
                            } catch (U7.a e10) {
                                e = e10;
                                if (e.f6847a != c1089m) {
                                }
                                return C1502k.f17666a;
                            }
                        }
                        return C1502k.f17666a;
                    }
                }
                mVar2 = new T7.m(this, interfaceC1572f);
                Object obj32 = mVar2.f6584a;
                A7.a aVar32 = A7.a.f168a;
                i10 = mVar2.f6585b;
                if (i10 != 0) {
                }
                return C1502k.f17666a;
        }
    }

    @Override // J2.T
    public void a(Bundle bundle, q2.m mVar) {
        D d4 = (D) this.f5717b;
        d4.getClass();
        o request = (o) this.f5718c;
        kotlin.jvm.internal.k.f(request, "request");
        d4.q(request, bundle, mVar);
    }

    public void f(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            ((Bundle) this.f5718c).putString((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // w7.a
    public Object get() {
        return new Z2.f((Context) ((H0.c) this.f5717b).f2484a, (Z2.d) ((Z2.e) this.f5718c).get());
    }

    @Override // Z6.c
    public void h(Object obj) {
        switch (this.f5716a) {
            case 19:
                p2.b bVar = (p2.b) this.f5718c;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) bVar.f14912b;
                Y6.j jVar = (Y6.j) this.f5717b;
                concurrentLinkedQueue.remove(jVar);
                if (!((ConcurrentLinkedQueue) bVar.f14912b).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + jVar.f8073a);
                    break;
                }
                break;
            default:
                ((Q6.g) this.f5717b).a(((Z6.n) ((J5.B) ((C) this.f5718c).f5718c).f3832d).a(obj));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CctBackendFactory i(String str) {
        Bundle bundle;
        Map map;
        PackageManager packageManager;
        if (((Map) this.f5718c) == null) {
            Context context = (Context) this.f5717b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.f5718c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.f5718c = map;
        }
        String str4 = (String) ((Map) this.f5718c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException e9) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e9);
            return null;
        } catch (IllegalAccessException e10) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e10);
            return null;
        } catch (InstantiationException e11) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e11);
            return null;
        } catch (NoSuchMethodException e12) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e12);
            return null;
        } catch (InvocationTargetException e13) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e13);
            return null;
        }
    }

    public Z5.b j() {
        int[] iArr;
        if (((Z5.b) this.f5718c) == null) {
            Z5.d dVar = (Z5.d) this.f5717b;
            Z5.b bVar = dVar.f8190d;
            if (bVar == null) {
                V5.g gVar = dVar.f8187a;
                int i9 = gVar.f7076a;
                int i10 = 0;
                boolean z8 = true;
                int i11 = gVar.f7077b;
                if (i9 < 40 || i11 < 40) {
                    Z5.b bVar2 = new Z5.b(i9, i11);
                    if (dVar.f8188b.length < i9) {
                        dVar.f8188b = new byte[i9];
                    }
                    int i12 = 0;
                    while (true) {
                        iArr = dVar.f8189c;
                        if (i12 >= 32) {
                            break;
                        }
                        iArr[i12] = 0;
                        i12++;
                    }
                    for (int i13 = 1; i13 < 5; i13++) {
                        byte[] b9 = gVar.b(dVar.f8188b, (i11 * i13) / 5);
                        int i14 = (i9 << 2) / 5;
                        for (int i15 = i9 / 5; i15 < i14; i15++) {
                            int i16 = (b9[i15] & ForkServer.ERROR) >> 3;
                            iArr[i16] = iArr[i16] + 1;
                        }
                    }
                    int a2 = Z5.d.a(iArr);
                    byte[] a4 = gVar.a();
                    for (int i17 = 0; i17 < i11; i17++) {
                        int i18 = i17 * i9;
                        for (int i19 = 0; i19 < i9; i19++) {
                            if ((a4[i18 + i19] & ForkServer.ERROR) < a2) {
                                bVar2.f(i19, i17);
                            }
                        }
                    }
                    dVar.f8190d = bVar2;
                } else {
                    byte[] a6 = gVar.a();
                    int i20 = i9 >> 3;
                    if ((i9 & 7) != 0) {
                        i20++;
                    }
                    int i21 = i11 >> 3;
                    if ((i11 & 7) != 0) {
                        i21++;
                    }
                    int i22 = i11 - 8;
                    int i23 = i9 - 8;
                    int i24 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i21, i20);
                    int i25 = 0;
                    while (true) {
                        int i26 = 8;
                        if (i25 >= i21) {
                            break;
                        }
                        int i27 = i10;
                        int i28 = i25 << 3;
                        if (i28 > i22) {
                            i28 = i22;
                        }
                        boolean z9 = z8;
                        int i29 = i27;
                        while (i29 < i20) {
                            int i30 = i24;
                            int i31 = i29 << 3;
                            if (i31 > i23) {
                                i31 = i23;
                            }
                            int i32 = (i28 * i9) + i31;
                            int i33 = i27;
                            int i34 = i33;
                            int i35 = i34;
                            int i36 = 255;
                            while (i33 < i26) {
                                byte[] bArr = a6;
                                int i37 = i28;
                                int i38 = i27;
                                int i39 = i35;
                                int i40 = i36;
                                while (i38 < i26) {
                                    int i41 = i38;
                                    int i42 = bArr[i32 + i38] & ForkServer.ERROR;
                                    i34 += i42;
                                    if (i42 < i40) {
                                        i40 = i42;
                                    }
                                    if (i42 > i39) {
                                        i39 = i42;
                                    }
                                    i38 = i41 + 1;
                                    i26 = 8;
                                }
                                if (i39 - i40 > 24) {
                                    while (true) {
                                        i33++;
                                        i32 += i9;
                                        if (i33 < 8) {
                                            int i43 = i27;
                                            for (int i44 = 8; i43 < i44; i44 = 8) {
                                                i34 += bArr[i32 + i43] & ForkServer.ERROR;
                                                i43++;
                                                i40 = i40;
                                            }
                                        }
                                    }
                                }
                                i33++;
                                i32 += i9;
                                i36 = i40;
                                a6 = bArr;
                                i28 = i37;
                                i26 = 8;
                                i35 = i39;
                            }
                            byte[] bArr2 = a6;
                            int i45 = i28;
                            int i46 = i34 >> 6;
                            int i47 = i36;
                            if (i35 - i47 <= 24) {
                                i46 = i47 / 2;
                                if (i25 > 0 && i29 > 0) {
                                    int[] iArr3 = iArr2[i25 - 1];
                                    int i48 = i29 - 1;
                                    int i49 = (((iArr2[i25][i48] * 2) + iArr3[i29]) + iArr3[i48]) / 4;
                                    if (i47 < i49) {
                                        i46 = i49;
                                    }
                                }
                            }
                            iArr2[i25][i29] = i46;
                            i29++;
                            i24 = i30;
                            a6 = bArr2;
                            i28 = i45;
                            i26 = 8;
                        }
                        i25++;
                        i10 = i27;
                        z8 = z9;
                    }
                    byte[] bArr3 = a6;
                    int i50 = i10;
                    int i51 = i24;
                    Z5.b bVar3 = new Z5.b(i9, i11);
                    int i52 = i50;
                    while (i52 < i21) {
                        int i53 = i52 << 3;
                        if (i53 > i22) {
                            i53 = i22;
                        }
                        int i54 = i21 - 3;
                        if (i52 < i51) {
                            i54 = 2;
                        } else if (i52 <= i54) {
                            i54 = i52;
                        }
                        int i55 = i50;
                        while (i55 < i20) {
                            int i56 = i55 << 3;
                            if (i56 > i23) {
                                i56 = i23;
                            }
                            int i57 = i20 - 3;
                            if (i55 < 2) {
                                i57 = 2;
                            } else if (i55 <= i57) {
                                i57 = i55;
                            }
                            int i58 = i52;
                            int i59 = -2;
                            int i60 = i50;
                            for (int i61 = 2; i59 <= i61; i61 = 2) {
                                int[] iArr4 = iArr2[i54 + i59];
                                i60 = iArr4[i57 - 2] + iArr4[i57 - 1] + iArr4[i57] + iArr4[i57 + 1] + iArr4[i57 + 2] + i60;
                                i59++;
                            }
                            int i62 = i60 / 25;
                            int i63 = (i53 * i9) + i56;
                            int i64 = i53;
                            int i65 = i50;
                            while (true) {
                                if (i65 < 8) {
                                    int i66 = i65;
                                    int i67 = i50;
                                    for (int i68 = 8; i67 < i68; i68 = 8) {
                                        int i69 = i67;
                                        if ((bArr3[i63 + i67] & ForkServer.ERROR) <= i62) {
                                            bVar3.f(i56 + i69, i64 + i66);
                                        }
                                        i67 = i69 + 1;
                                    }
                                    i65 = i66 + 1;
                                    i63 += i9;
                                }
                            }
                            i55++;
                            i53 = i64;
                            i52 = i58;
                        }
                        i51 = 2;
                        i52++;
                    }
                    dVar.f8190d = bVar3;
                }
                bVar = dVar.f8190d;
            }
            this.f5718c = bVar;
        }
        return (Z5.b) this.f5718c;
    }

    @Override // Z6.d
    public void k(ByteBuffer byteBuffer, Q6.g gVar) {
        switch (this.f5716a) {
            case 25:
                J5.B b9 = (J5.B) this.f5718c;
                try {
                    ((Z6.b) this.f5717b).t(((Z6.n) b9.f3832d).b(byteBuffer), new C(24, this, gVar, false));
                    break;
                } catch (RuntimeException e9) {
                    Log.e("BasicMessageChannel#" + ((String) b9.f3830b), "Failed to handle message", e9);
                    gVar.a(null);
                    return;
                }
            default:
                Z6.r rVar = (Z6.r) this.f5718c;
                try {
                    ((Z6.p) this.f5717b).onMethodCall(rVar.f8218c.e(byteBuffer), new Y6.i(1, this, gVar));
                    break;
                } catch (RuntimeException e10) {
                    Log.e("MethodChannel#" + rVar.f8217b, "Failed to handle method call", e10);
                    gVar.a(rVar.f8218c.b(e10.getMessage(), Log.getStackTraceString(e10)));
                }
        }
    }

    public Z5.a l(Z5.a aVar, int i9) {
        int[] iArr;
        Z5.d dVar = (Z5.d) this.f5717b;
        V5.g gVar = dVar.f8187a;
        int i10 = gVar.f7076a;
        if (aVar.f8176b < i10) {
            aVar = new Z5.a(i10);
        } else {
            int length = aVar.f8175a.length;
            for (int i11 = 0; i11 < length; i11++) {
                aVar.f8175a[i11] = 0;
            }
        }
        if (dVar.f8188b.length < i10) {
            dVar.f8188b = new byte[i10];
        }
        int i12 = 0;
        while (true) {
            iArr = dVar.f8189c;
            if (i12 >= 32) {
                break;
            }
            iArr[i12] = 0;
            i12++;
        }
        byte[] b9 = gVar.b(dVar.f8188b, i9);
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = (b9[i13] & ForkServer.ERROR) >> 3;
            iArr[i14] = iArr[i14] + 1;
        }
        int a2 = Z5.d.a(iArr);
        if (i10 < 3) {
            for (int i15 = 0; i15 < i10; i15++) {
                if ((b9[i15] & ForkServer.ERROR) < a2) {
                    aVar.j(i15);
                }
            }
        } else {
            int i16 = b9[0] & ForkServer.ERROR;
            int i17 = b9[1] & ForkServer.ERROR;
            int i18 = 1;
            while (i18 < i10 - 1) {
                int i19 = i18 + 1;
                int i20 = b9[i19] & ForkServer.ERROR;
                if ((((i17 << 2) - i16) - i20) / 2 < a2) {
                    aVar.j(i18);
                }
                i16 = i17;
                i18 = i19;
                i17 = i20;
            }
        }
        return aVar;
    }

    public a1.q m(Object... objArr) {
        Constructor f9;
        synchronized (((AtomicBoolean) this.f5718c)) {
            if (!((AtomicBoolean) this.f5718c).get()) {
                try {
                    f9 = ((f0) this.f5717b).f();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f5718c).set(true);
                } catch (Exception e9) {
                    throw new RuntimeException("Error instantiating extension", e9);
                }
            }
            f9 = null;
        }
        if (f9 == null) {
            return null;
        }
        try {
            return (a1.q) f9.newInstance(objArr);
        } catch (Exception e10) {
            throw new IllegalStateException("Unexpected error creating extractor", e10);
        }
    }

    public I n(int i9) {
        int i10 = 0;
        while (true) {
            int[] iArr = (int[]) this.f5717b;
            if (i10 >= iArr.length) {
                AbstractC1506a.m("BaseMediaChunkOutput", "Unmatched track of type: " + i9);
                return new a1.p();
            }
            if (i9 == iArr[i10]) {
                return ((i0[]) this.f5718c)[i10];
            }
            i10++;
        }
    }

    @Override // Z6.p
    public void onMethodCall(Z6.o oVar, Z6.q qVar) {
        L5.c cVar = (L5.c) this.f5718c;
        if (((p2.b) cVar.f4340a) == null) {
            ((Y6.i) qVar).c((Map) this.f5717b);
            return;
        }
        String str = oVar.f8214a;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            ((Y6.i) qVar).b();
            return;
        }
        try {
            this.f5717b = Collections.unmodifiableMap(((O6.A) ((O6.C[]) ((p2.b) cVar.f4340a).f14912b)[0]).f5042b);
        } catch (IllegalStateException e9) {
            ((Y6.i) qVar).a(null, "error", e9.getMessage());
        }
        ((Y6.i) qVar).c((Map) this.f5717b);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f5716a) {
            case 10:
                C0316p c0316p = (C0316p) task.getResult();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) ((AbstractC0315o) this.f5718c)).f7967c));
                String str = c0316p.f7563a;
                com.google.android.gms.common.internal.D.g(str);
                C0302b c0302b = (C0302b) this.f5717b;
                firebaseAuth.getClass();
                com.google.android.gms.common.internal.D.d(str);
                String str2 = firebaseAuth.f10930i;
                if (str2 != null) {
                    c0302b.f7541u = str2;
                }
                return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0302b, str);
            default:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    com.google.android.gms.common.internal.D.g(exception);
                    String message = exception.getMessage();
                    com.google.android.gms.common.internal.D.g(message);
                    return Tasks.forException(new Y4.A(message));
                }
                zzahk zzahkVar = (zzahk) task.getResult();
                String zza = zzahkVar.zza();
                if (zzae.zzc(zza)) {
                    return Tasks.forException(new Y4.A(U4.e.h("No Recaptcha Enterprise siteKey configured for tenant/project ", (String) this.f5717b)));
                }
                List<String> zza2 = zzv.zza('/').zza((CharSequence) zza);
                String str3 = zza2.size() != 4 ? null : zza2.get(3);
                if (TextUtils.isEmpty(str3)) {
                    return Tasks.forException(new Exception(U4.e.h("Invalid siteKey format ", zza)));
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + ((String) this.f5717b));
                }
                com.google.crypto.tink.internal.r rVar = (com.google.crypto.tink.internal.r) this.f5718c;
                O o8 = (O) rVar.f10781f;
                Q4.i iVar = (Q4.i) rVar.f10779d;
                iVar.b();
                Application application = (Application) iVar.f5448a;
                o8.getClass();
                Task<RecaptchaTasksClient> fetchTaskClient = Recaptcha.fetchTaskClient(application, str3);
                com.google.crypto.tink.internal.r rVar2 = (com.google.crypto.tink.internal.r) this.f5718c;
                String str4 = (String) this.f5717b;
                synchronized (rVar2.f10776a) {
                    rVar2.f10778c = zzahkVar;
                    ((HashMap) rVar2.f10777b).put(str4, fetchTaskClient);
                }
                return fetchTaskClient;
        }
    }

    public String toString() {
        switch (this.f5716a) {
            case 5:
                return "Bounds{lower=" + ((L.c) this.f5717b) + " upper=" + ((L.c) this.f5718c) + "}";
            case 8:
                try {
                    return j().toString();
                } catch (V5.i unused) {
                    return StringUtils.EMPTY;
                }
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C(int i9, Object obj, Object obj2, boolean z8) {
        this.f5716a = i9;
        this.f5717b = obj2;
        this.f5718c = obj;
    }

    public C(String str, FirebaseAuth firebaseAuth) {
        this.f5716a = 9;
        Bundle bundle = new Bundle();
        this.f5717b = bundle;
        Bundle bundle2 = new Bundle();
        this.f5718c = bundle2;
        Q4.i iVar = firebaseAuth.f10922a;
        iVar.b();
        bundle.putString("com.google.firebase.auth.KEY_API_KEY", iVar.f5450c.f5458a);
        bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", str);
        bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
        bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", zzaeu.zza().zzb());
        bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.b());
        Q4.i iVar2 = firebaseAuth.f10922a;
        iVar2.b();
        bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", iVar2.f5449b);
        bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.f10921B);
    }

    public C(L5.c cVar) {
        this.f5716a = 13;
        this.f5718c = cVar;
        this.f5717b = new HashMap();
    }

    public C(int i9) {
        this.f5716a = i9;
        switch (i9) {
            case 21:
                this.f5717b = new ReentrantLock();
                this.f5718c = new LinkedHashMap();
                break;
        }
    }

    public C(Z5.d dVar) {
        this.f5716a = 8;
        this.f5717b = dVar;
    }

    public C(C0423b c0423b) {
        this.f5716a = 29;
        C c3 = new C(21);
        this.f5717b = c0423b;
        this.f5718c = c3;
    }

    public C(U4.c cVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f5716a = 7;
        com.google.android.gms.common.internal.D.g(cVar);
        this.f5717b = executor;
        this.f5718c = scheduledExecutorService;
    }

    public C(Q6.b bVar, int i9) {
        this.f5716a = i9;
        switch (i9) {
            case 15:
                E0.x xVar = new E0.x(this, 24);
                Z6.r rVar = new Z6.r(bVar, "flutter/platform", Z6.m.f8213a, null);
                this.f5717b = rVar;
                rVar.b(xVar);
                break;
            case 16:
                D0.n nVar = new D0.n(this, 25);
                Z6.r rVar2 = new Z6.r(bVar, "flutter/platform_views_2", Z6.x.f8223b, null);
                this.f5717b = rVar2;
                rVar2.b(nVar);
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                Y6.f fVar = new Y6.f(this, 0);
                Z6.r rVar3 = new Z6.r(bVar, "flutter/platform_views", Z6.x.f8223b, null);
                this.f5717b = rVar3;
                rVar3.b(fVar);
                break;
            case 18:
            case 19:
            default:
                D0.n nVar2 = new D0.n(this, 23);
                Z6.r rVar4 = new Z6.r(bVar, "flutter/localization", Z6.m.f8213a, null);
                this.f5717b = rVar4;
                rVar4.b(nVar2);
                break;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                E0.x xVar2 = new E0.x(this, 28);
                Z6.r rVar5 = new Z6.r(bVar, "flutter/textinput", Z6.m.f8213a, null);
                this.f5717b = rVar5;
                rVar5.b(xVar2);
                break;
        }
    }

    public C(Q6.b bVar, PackageManager packageManager) {
        this.f5716a = 18;
        E0.x xVar = new E0.x(this, 25);
        this.f5717b = packageManager;
        new Z6.r(bVar, "flutter/processtext", Z6.x.f8223b, null).b(xVar);
    }

    public C(Context context) {
        this.f5716a = 22;
        this.f5718c = null;
        this.f5717b = context;
    }

    public C(C0320c c0320c) {
        this.f5716a = 11;
        this.f5718c = c0320c;
    }

    public C(f0 f0Var) {
        this.f5716a = 27;
        this.f5717b = f0Var;
        this.f5718c = new AtomicBoolean(false);
    }
}
