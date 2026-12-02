package Q3;

import B.C0031t;
import B.H0;
import B.n0;
import B0.U;
import B0.Y;
import E1.x;
import F2.f;
import H.G;
import H.InterfaceC0082j0;
import H.InterfaceC0096q0;
import H.K;
import J0.e;
import O3.y;
import O5.h;
import P.g;
import Q2.d;
import Q2.k;
import X2.D;
import a0.i;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.B;
import androidx.profileinstaller.ProfileInstallReceiver;
import b3.o;
import com.google.android.gms.location.LocationAvailability;
import d2.InterfaceC0907b;
import f5.C0967H;
import g.InterfaceC0998b;
import g5.C1016j;
import g5.C1017k;
import g5.C1025s;
import g5.InterfaceC1010d;
import g5.InterfaceC1011e;
import g5.InterfaceC1012f;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.u;
import j1.C1359a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.Set;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import n1.j;
import org.json.JSONArray;
import org.json.JSONException;
import q2.C1567k;
import r5.InterfaceC1637a;
import t1.s;
import t5.AbstractC1729h;
import t5.AbstractC1730i;
import t5.AbstractC1731j;
import t5.t;
import t5.v;
import u.C1753m;
import u1.C1776k;
import u2.InterfaceC1812k;
import u2.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements p, K.c, InterfaceC0998b, InterfaceC0096q0, e, InterfaceC1812k, u, U3.p, InterfaceC1012f, InterfaceC0907b, io.flutter.plugin.editing.b {

    /* renamed from: M, reason: collision with root package name */
    public static volatile c f3865M;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3866H;

    /* renamed from: L, reason: collision with root package name */
    public Object f3867L;

    public /* synthetic */ c(int i6, Object obj) {
        this.f3866H = i6;
        this.f3867L = obj;
    }

    public static String F(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    public static boolean z(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return false;
        }
        return true;
    }

    public void A(C1567k c1567k) {
        L4.a aVar = (L4.a) this.f3867L;
        aVar.f1918b = c1567k;
        Iterator it = ((LinkedList) aVar.f1920d).iterator();
        while (it.hasNext()) {
            ((f) it.next()).b();
        }
        ((LinkedList) aVar.f1920d).clear();
        aVar.f1919c = null;
    }

    @Override // K.c
    public void C(Throwable th) {
        switch (this.f3866H) {
            case 3:
                return;
            default:
                ((i) this.f3867L).b(th);
                return;
        }
    }

    public void D(int i6) {
        C1359a c1359a = (C1359a) this.f3867L;
        if (!R1.a.b(this)) {
            try {
                if (i6 != 0) {
                    if (i6 == 2) {
                        s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                    }
                } else {
                    try {
                        String string = c1359a.b().f6446a.getString("install_referrer");
                        if (string != null) {
                            if (!h.h(string, "fb", false)) {
                                if (h.h(string, "facebook", false)) {
                                }
                            }
                            String str = C1776k.f13454c;
                            s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("install_referrer", string).apply();
                        }
                        s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                    } catch (RemoteException | Exception unused) {
                        return;
                    }
                }
                c1359a.a();
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public Bundle E() {
        Bundle bundle = (Bundle) this.f3867L;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    @Override // u2.InterfaceC1812k
    public void G(Object obj) {
        boolean z3;
        InterfaceC1395a interfaceC1395a;
        n1.c cVar = (n1.c) obj;
        LocationAvailability locationAvailability = (LocationAvailability) this.f3867L;
        synchronized (cVar) {
            if (locationAvailability.f6920Q < 1000) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3 && !j.c(cVar.f12112b) && (interfaceC1395a = cVar.f12113c.f12121g) != null) {
                interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            }
        }
    }

    @Override // g5.InterfaceC1012f
    public void a(String str, InterfaceC1010d interfaceC1010d) {
        ((X4.h) this.f3867L).h(str, interfaceC1010d, null);
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        switch (this.f3866H) {
            case 2:
                A2.h hVar = new A2.h(0, (b3.j) obj2);
                A2.e eVar = (A2.e) ((A2.j) obj).q();
                A2.a aVar = (A2.a) this.f3867L;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(eVar.f1416g);
                int i6 = I2.a.f1469a;
                obtain.writeStrongBinder(hVar);
                I2.a.c(obtain, aVar);
                eVar.c(obtain, 1);
                return;
            default:
                D d6 = (D) this.f3867L;
                d dVar = (d) ((k) obj).q();
                Q2.f fVar = new Q2.f((b3.j) obj2);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(dVar.f1416g);
                int i7 = Q2.a.f3854a;
                obtain2.writeInt(1);
                d6.writeToParcel(obtain2, 0);
                obtain2.writeStrongBinder(fVar);
                dVar.q(obtain2, 2);
                return;
        }
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        switch (this.f3866H) {
            case 3:
                ((g) this.f3867L).run();
                return;
            default:
                i iVar = (i) this.f3867L;
                try {
                    iVar.a(obj);
                    return;
                } catch (Throwable th) {
                    iVar.b(th);
                    return;
                }
        }
    }

    @Override // g5.InterfaceC1012f
    public F3.f d(C1017k c1017k) {
        return ((X4.h) this.f3867L).d(c1017k);
    }

    @Override // g5.InterfaceC1012f
    public void f(String str, ByteBuffer byteBuffer) {
        ((X4.h) this.f3867L).j(str, byteBuffer, null);
    }

    @Override // J0.e
    public void g() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new i2.j(Integer.valueOf(i2.j.f7735Q).intValue(), (Context) ((InterfaceC1637a) this.f3867L).get(), "com.google.android.datatransport.events");
    }

    @Override // g5.InterfaceC1012f
    public void h(String str, InterfaceC1010d interfaceC1010d, F3.f fVar) {
        ((X4.h) this.f3867L).h(str, interfaceC1010d, fVar);
    }

    @Override // io.flutter.view.u
    public void i() {
        H0 h0 = (H0) this.f3867L;
        h0.b();
        h0.f133h.a(null);
    }

    @Override // g5.InterfaceC1012f
    public void j(String str, ByteBuffer byteBuffer, InterfaceC1011e interfaceC1011e) {
        ((X4.h) this.f3867L).j(str, byteBuffer, interfaceC1011e);
    }

    @Override // J0.e
    public void k(int i6, Object obj) {
        String str;
        switch (i6) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i6 != 6 && i6 != 7 && i6 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.f3867L).setResultCode(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[LOOP:1: B:13:0x0055->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.lang.Iterable] */
    @Override // H.InterfaceC0096q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(Object obj) {
        C1753m c1753m;
        t5.p pVar;
        ArrayList arrayList;
        List x6;
        List list = (List) obj;
        if (((G) this.f3867L).f1158h.get() && (c1753m = ((G) this.f3867L).f1153c) != null) {
            try {
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList(AbstractC1731j.f(list));
                    Iterator it = list.iterator();
                    while (true) {
                        pVar = arrayList2;
                        if (it.hasNext()) {
                            arrayList2.add(((C0031t) it.next()).a());
                        }
                    }
                    c1753m.e(pVar);
                    LinkedHashSet<String> a6 = c1753m.a();
                    arrayList = new ArrayList(AbstractC1731j.f(a6));
                    for (String str : a6) {
                        G5.i.c(str);
                        arrayList.add(new C0031t(AbstractC1730i.e(str), null));
                    }
                    G g6 = (G) this.f3867L;
                    x6 = AbstractC1729h.x(g6.f1157g);
                    if (arrayList.equals(x6)) {
                        Set A6 = AbstractC1729h.A(x6);
                        Set A7 = AbstractC1729h.A(arrayList);
                        Set b6 = v.b(A7, A6);
                        Set b7 = v.b(A6, A7);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList(AbstractC1731j.f(arrayList));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((C0031t) it2.next()).a());
                        }
                        try {
                            Iterator it3 = b7.iterator();
                            while (it3.hasNext()) {
                                g6.c(((C0031t) it3.next()).a());
                            }
                            K k6 = g6.f1154d;
                            if (k6 != null) {
                                x.a("CameraPresencePrvdr", "Updating CameraRepository...");
                                k6.a(arrayList4);
                                arrayList3.add(k6);
                                x.a("CameraPresencePrvdr", "CameraRepository updated successfully.");
                            }
                            if (!g6.f1159i.isEmpty()) {
                                x.a("CameraPresencePrvdr", "Updating " + g6.f1159i.size() + " dependent listeners...");
                                Iterator it4 = g6.f1159i.iterator();
                                while (it4.hasNext()) {
                                    InterfaceC0082j0 interfaceC0082j0 = (InterfaceC0082j0) it4.next();
                                    interfaceC0082j0.a(arrayList4);
                                    arrayList3.add(interfaceC0082j0);
                                }
                            }
                            g6.f1157g = arrayList;
                            Iterator it5 = b6.iterator();
                            while (it5.hasNext()) {
                                g6.a(((C0031t) it5.next()).a());
                            }
                            g6.b(b6, b7);
                            return;
                        } catch (Exception e5) {
                            x.d("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e5);
                            ArrayList arrayList5 = new ArrayList(AbstractC1731j.f(x6));
                            Iterator it6 = x6.iterator();
                            while (it6.hasNext()) {
                                arrayList5.add(((C0031t) it6.next()).a());
                            }
                            Iterator it7 = new t5.u(arrayList3).iterator();
                            while (true) {
                                t tVar = (t) it7;
                                if (!tVar.f13081H.hasPrevious()) {
                                    break;
                                }
                                InterfaceC0082j0 interfaceC0082j02 = (InterfaceC0082j0) tVar.f13081H.previous();
                                try {
                                    interfaceC0082j02.a(arrayList5);
                                } catch (Exception e6) {
                                    x.d("CameraPresencePrvdr", "Failed to rollback listener: " + interfaceC0082j02, e6);
                                }
                            }
                            Iterator it8 = b7.iterator();
                            while (it8.hasNext()) {
                                g6.a(((C0031t) it8.next()).a());
                            }
                            Iterator it9 = b6.iterator();
                            while (it9.hasNext()) {
                                g6.c(((C0031t) it9.next()).a());
                            }
                            return;
                        }
                    }
                    return;
                }
                pVar = t5.p.f13078H;
                c1753m.e(pVar);
                LinkedHashSet<String> a62 = c1753m.a();
                arrayList = new ArrayList(AbstractC1731j.f(a62));
                while (r10.hasNext()) {
                }
                G g62 = (G) this.f3867L;
                x6 = AbstractC1729h.x(g62.f1157g);
                if (arrayList.equals(x6)) {
                }
            } catch (Exception e7) {
                x.d("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e7);
                n0 n0Var = ((G) this.f3867L).f1155e;
                if (n0Var != null) {
                    n0Var.f();
                }
            }
        }
    }

    public void m() {
        ((o) ((c) this.f3867L).f3867L).r(null);
    }

    @Override // U3.p
    public Object n() {
        switch (this.f3866H) {
            case 18:
                Class cls = (Class) this.f3867L;
                try {
                    return U3.x.f4487a.a(cls);
                } catch (Exception e5) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e5);
                }
            default:
                Type type = (Type) this.f3867L;
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return EnumSet.noneOf((Class) type2);
                    }
                    throw new RuntimeException("Invalid EnumSet type: " + type.toString());
                }
                throw new RuntimeException("Invalid EnumSet type: " + type.toString());
        }
    }

    public boolean o(String str) {
        String x6 = x(str);
        if (!"1".equals(x6) && !Boolean.parseBoolean(x6)) {
            return false;
        }
        return true;
    }

    @Override // H.InterfaceC0096q0
    public void onError(Throwable th) {
        G5.i.f("t", th);
        G g6 = (G) this.f3867L;
        if (g6.f1158h.get()) {
            x.d("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
            n0 n0Var = g6.f1155e;
            if (n0Var != null) {
                n0Var.f();
            }
        }
    }

    @Override // g.InterfaceC0998b
    public void p(Object obj) {
        int i6;
        Map map = (Map) obj;
        Y y2 = (Y) this.f3867L;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            if (((Boolean) arrayList.get(i7)).booleanValue()) {
                i6 = 0;
            } else {
                i6 = -1;
            }
            iArr[i7] = i6;
        }
        U u6 = (U) y2.f444E.pollFirst();
        if (u6 == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = u6.f435H;
            if (y2.f457c.r(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    public Integer q(String str) {
        String x6 = x(str);
        if (!TextUtils.isEmpty(x6)) {
            try {
                return Integer.valueOf(Integer.parseInt(x6));
            } catch (NumberFormatException unused) {
                Log.w("NotificationParams", "Couldn't parse value of " + F(str) + "(" + x6 + ") into an int");
                return null;
            }
        }
        return null;
    }

    public JSONArray r(String str) {
        String x6 = x(str);
        if (!TextUtils.isEmpty(x6)) {
            try {
                return new JSONArray(x6);
            } catch (JSONException unused) {
                Log.w("NotificationParams", "Malformed JSON for key " + F(str) + ": " + x6 + ", falling back to default");
                return null;
            }
        }
        return null;
    }

    public int[] s() {
        JSONArray r6 = r("gcm.n.light_settings");
        if (r6 == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (r6.length() == 3) {
                int parseColor = Color.parseColor(r6.optString(0));
                if (parseColor != -16777216) {
                    iArr[0] = parseColor;
                    iArr[1] = r6.optInt(1);
                    iArr[2] = r6.optInt(2);
                    return iArr;
                }
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            throw new JSONException("lightSettings don't have all three fields");
        } catch (IllegalArgumentException e5) {
            Log.w("NotificationParams", "LightSettings is invalid: " + r6 + ". " + e5.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + r6 + ". Skipping setting LightSettings");
            return null;
        }
    }

    public Object[] t(String str) {
        JSONArray r6 = r(str.concat("_loc_args"));
        if (r6 == null) {
            return null;
        }
        int length = r6.length();
        String[] strArr = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            strArr[i6] = r6.optString(i6);
        }
        return strArr;
    }

    public String u(String str) {
        return x(str.concat("_loc_key"));
    }

    public Long v() {
        String x6 = x("gcm.n.event_time");
        if (!TextUtils.isEmpty(x6)) {
            try {
                return Long.valueOf(Long.parseLong(x6));
            } catch (NumberFormatException unused) {
                Log.w("NotificationParams", "Couldn't parse value of " + F("gcm.n.event_time") + "(" + x6 + ") into a long");
                return null;
            }
        }
        return null;
    }

    public String w(Resources resources, String str, String str2) {
        String x6 = x(str2);
        if (!TextUtils.isEmpty(x6)) {
            return x6;
        }
        String u6 = u(str2);
        if (TextUtils.isEmpty(u6)) {
            return null;
        }
        int identifier = resources.getIdentifier(u6, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", F(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] t6 = t(str2);
        if (t6 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, t6);
        } catch (MissingFormatArgumentException e5) {
            Log.w("NotificationParams", "Missing format argument for " + F(str2) + ": " + Arrays.toString(t6) + " Default value will be used.", e5);
            return null;
        }
    }

    public String x(String str) {
        String replace;
        Bundle bundle = (Bundle) this.f3867L;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            if (!str.startsWith("gcm.n.")) {
                replace = str;
            } else {
                replace = str.replace("gcm.n.", "gcm.notification.");
            }
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    public long[] y() {
        JSONArray r6 = r("gcm.n.vibrate_timings");
        if (r6 == null) {
            return null;
        }
        try {
            if (r6.length() > 1) {
                int length = r6.length();
                long[] jArr = new long[length];
                for (int i6 = 0; i6 < length; i6++) {
                    jArr[i6] = r6.optLong(i6);
                }
                return jArr;
            }
            throw new JSONException("vibrateTimings have invalid length");
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + r6 + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    public /* synthetic */ c(A2.i iVar, A2.a aVar) {
        this.f3866H = 2;
        this.f3867L = aVar;
    }

    public c(F2.a aVar) {
        this.f3866H = 17;
        v2.v.g(aVar);
        this.f3867L = aVar;
    }

    public c(int i6) {
        this.f3866H = i6;
        switch (i6) {
            case 1:
                return;
            case 8:
                this.f3867L = new B();
                new HashMap();
                return;
            case 24:
                this.f3867L = new c(25);
                return;
            case 25:
                this.f3867L = new o();
                return;
            default:
                this.f3867L = new HashSet();
                return;
        }
    }

    public c(C1359a c1359a, n1.h hVar) {
        this.f3866H = 13;
        this.f3867L = c1359a;
    }

    public c(InterfaceC1012f interfaceC1012f) {
        this.f3866H = 26;
        this.f3867L = new y((Object) interfaceC1012f, "flutter/keyevent", (Object) C1016j.f7645a, (Object) null);
    }

    public c(Bundle bundle) {
        this.f3866H = 14;
        if (bundle != null) {
            this.f3867L = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    public c(X4.b bVar) {
        this.f3866H = 27;
        new MethodChannel(bVar, "flutter/sensitivecontent", C1025s.f7650a, null).b(new C0967H(this));
    }

    @Override // io.flutter.view.u
    public void b() {
    }

    private final void B(Throwable th) {
    }
}
