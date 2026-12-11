package K3;

import B.AbstractC0020i;
import B.B0;
import D.C0109u0;
import D.EnumC0104s;
import D.EnumC0106t;
import D.EnumC0108u;
import D.InterfaceC0110v;
import D.V0;
import G4.v;
import H1.InterfaceC0152i;
import N1.C0170k;
import N1.H;
import N1.K;
import U2.C0184d;
import X2.AbstractC0333u3;
import X2.E3;
import X2.L2;
import X2.M2;
import Y2.Q7;
import Y2.h8;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0966u1;
import com.google.android.gms.internal.measurement.G1;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.G;
import g3.InterfaceC1362f;
import g3.InterfaceC1412w;
import io.flutter.Build;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l3.C;
import org.json.JSONArray;
import org.json.JSONObject;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class b implements InterfaceC0110v, InterfaceC0152i, Q7, P2.e, T3.d, Y0.d, Z3.c, com.google.android.libraries.vision.visionkit.pipeline.alt.a, InterfaceC1362f, InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ b f2262T = new b(18);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ b f2263U = new b(19);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ b f2264V = new b(20);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ b f2265W = new b(21);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ b f2266X = new b(22);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ b f2267Y = new b(23);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ b f2268Z = new b(24);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ b f2269a0 = new b(25);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ b f2270b0 = new b(26);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ b f2271c0 = new b(27);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ b f2272d0 = new b(28);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ b f2273e0 = new b(29);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2274S;

    public /* synthetic */ b(int i5) {
        this.f2274S = i5;
    }

    public static C0170k t() {
        return new C0170k(null, v.b(new F4.h(2, null), new F4.h(4, null), new F4.h(9, null), new F4.h(17, null), new F4.h(341, null)), v.b(new F4.h(102, null), new F4.h(190, null), new F4.h(412, null)), null, null, null);
    }

    public static HashMap u(JSONObject jSONObject) {
        int optInt;
        HashSet hashSet;
        JSONArray optJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int length = optJSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
            if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet();
                    int length2 = optJSONArray2.length();
                    for (int i6 = 0; i6 < length2; i6++) {
                        int optInt2 = optJSONArray2.optInt(i6);
                        if (optInt2 != 0) {
                            hashSet.add(Integer.valueOf(optInt2));
                        }
                    }
                }
                hashMap.put(Integer.valueOf(optInt), hashSet);
            }
        }
        return hashMap;
    }

    public static void v() {
        File[] listFiles;
        if (K.w()) {
            return;
        }
        File b2 = M2.b();
        if (b2 == null) {
            listFiles = new File[0];
        } else {
            listFiles = b2.listFiles(new H(1));
            if (listFiles == null) {
                listFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            arrayList.add(L2.c(file));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((P1.c) next).a()) {
                arrayList2.add(next);
            }
        }
        List r6 = G4.k.r(arrayList2, new C0109u0(2));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = AbstractC0333u3.a(0, Math.min(r6.size(), 5)).iterator();
        while (((X4.b) it2).f4047U) {
            jSONArray.put(r6.get(((X4.b) it2).a()));
        }
        M2.f("crash_reports", jSONArray, new Q1.b(r6, 1));
    }

    @Override // D.InterfaceC0110v
    public V0 b() {
        return V0.f1005b;
    }

    @Override // D.InterfaceC0110v
    public long c() {
        return -1L;
    }

    @Override // Z3.c
    public void e(Z3.d dVar) {
        int i5;
        int i6 = dVar.f5079d;
        String str = dVar.f5076a;
        int length = str.length();
        if (i6 < length) {
            char charAt = str.charAt(i6);
            i5 = 0;
            while (E3.c(charAt) && i6 < length) {
                i5++;
                i6++;
                if (i6 < length) {
                    charAt = str.charAt(i6);
                }
            }
        } else {
            i5 = 0;
        }
        if (i5 >= 2) {
            char charAt2 = str.charAt(dVar.f5079d);
            char charAt3 = str.charAt(dVar.f5079d + 1);
            if (E3.c(charAt2) && E3.c(charAt3)) {
                dVar.d((char) ((charAt3 - '0') + ((charAt2 - '0') * 10) + 130));
                dVar.f5079d += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + charAt2 + charAt3);
            }
        }
        char a3 = dVar.a();
        int f6 = E3.f(str, dVar.f5079d, 0);
        if (f6 == 0) {
            if (!E3.d(a3)) {
                dVar.d((char) (a3 + 1));
                dVar.f5079d++;
                return;
            } else {
                dVar.d((char) 235);
                dVar.d((char) (a3 - 127));
                dVar.f5079d++;
                return;
            }
        }
        if (f6 == 1) {
            dVar.d((char) 230);
            dVar.f5080e = 1;
            return;
        }
        if (f6 == 2) {
            dVar.d((char) 239);
            dVar.f5080e = 2;
            return;
        }
        if (f6 == 3) {
            dVar.d((char) 238);
            dVar.f5080e = 3;
        } else if (f6 == 4) {
            dVar.d((char) 240);
            dVar.f5080e = 4;
        } else {
            if (f6 != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(f6)));
            }
            dVar.d((char) 231);
            dVar.f5080e = 5;
        }
    }

    @Override // Y2.Q7
    public Object f(Object obj) {
        h8 h8Var = (h8) obj;
        return new O3.b(h8Var, h8Var.f4739X, h8Var.f4740Y);
    }

    @Override // g3.InterfaceC1362f
    public /* synthetic */ String g(String str, String str2) {
        return null;
    }

    @Override // H1.InterfaceC0152i
    public String h() {
        return "refresh_access_token";
    }

    @Override // D.InterfaceC0110v
    public EnumC0104s i() {
        return EnumC0104s.f1161S;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public long initialize(byte[] bArr, long j, long j6, long j7, long j8, long j9) {
        return 1L;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public long initializeFrameBufferReleaseCallback(long j) {
        return 1L;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public long initializeFrameManager() {
        return 1L;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public long initializeIsolationCallback() {
        return 1L;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public long initializeResultsCallback() {
        return 1L;
    }

    @Override // P2.e
    public P2.d j(Context context, String str, P2.c cVar) {
        int a3;
        P2.d dVar = new P2.d();
        int b2 = cVar.b(context, str);
        dVar.f2855a = b2;
        int i5 = 1;
        int i6 = 0;
        if (b2 != 0) {
            a3 = cVar.a(context, str, false);
            dVar.f2856b = a3;
        } else {
            a3 = cVar.a(context, str, true);
            dVar.f2856b = a3;
        }
        int i7 = dVar.f2855a;
        if (i7 != 0) {
            i6 = i7;
        } else if (a3 == 0) {
            i5 = 0;
            dVar.f2857c = i5;
            return dVar;
        }
        if (i6 >= a3) {
            i5 = -1;
        }
        dVar.f2857c = i5;
        return dVar;
    }

    @Override // D.InterfaceC0110v
    public EnumC0108u k() {
        return EnumC0108u.f1176S;
    }

    @Override // D.InterfaceC0110v
    public int l() {
        return 1;
    }

    @Override // T3.d
    public W3.b n(String str, int i5, EnumMap enumMap) {
        T3.d gVar;
        switch (AbstractC1781v.j(i5)) {
            case 0:
                gVar = new E1.g(12);
                break;
            case 1:
                gVar = new a4.b();
                break;
            case 2:
                gVar = new a4.g(2);
                break;
            case 3:
                gVar = new a4.g(3);
                break;
            case 4:
                gVar = new a4.g(1);
                break;
            case 5:
                gVar = new I3.a(14);
                break;
            case 6:
                gVar = new a4.f(1);
                break;
            case 7:
                gVar = new a4.f(0);
                break;
            case 8:
                gVar = new a4.g(0);
                break;
            case 9:
            case 12:
            case 13:
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(AbstractC0020i.t(i5)));
            case 10:
                gVar = new L3.a(16);
                break;
            case 11:
                gVar = new L3.a(17);
                break;
            case 14:
                gVar = new C0184d(12);
                break;
            case 15:
                gVar = new a4.f(2);
                break;
        }
        return gVar.n(str, i5, enumMap);
    }

    @Override // D.InterfaceC0110v
    public CaptureResult o() {
        return null;
    }

    @Override // D.InterfaceC0110v
    public EnumC0106t p() {
        return EnumC0106t.f1168S;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public byte[] process(long j, long j6, long j7, byte[] bArr, int i5, int i6, int i7, int i8) {
        return C.o().b();
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public byte[] processBitmap(long j, long j6, Bitmap bitmap, int i5, int i6, int i7, int i8) {
        return C.o().b();
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public byte[] processYuvFrame(long j, long j6, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5, int i6, int i7, int i8, int i9, int i10) {
        return C.o().b();
    }

    @Override // H1.InterfaceC0152i
    public String q() {
        return "ig_refresh_token";
    }

    public synchronized C0170k s() {
        C0170k c0170k;
        try {
            if (C0170k.f2650e == null) {
                C0170k.f2650e = t();
            }
            c0170k = C0170k.f2650e;
            kotlin.jvm.internal.l.d(c0170k, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
        } catch (Throwable th) {
            throw th;
        }
        return c0170k;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public boolean stop(long j) {
        return true;
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f2274S) {
            case LTE_CA_VALUE:
                return new Boolean(((Boolean) G1.f6842a.get()).booleanValue());
            case 20:
                List list = G.f9110a;
                return (String) C0966u1.f7589b.get();
            case Build.API_LEVELS.API_21 /* 21 */:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(10L, "measurement.upload.max_realtime_events_per_day", 74).get()).longValue());
            case Build.API_LEVELS.API_22 /* 22 */:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(45, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case Build.API_LEVELS.API_23 /* 23 */:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(21600000L, "measurement.sgtm.batch.retry_max_wait", 43).get();
            case 24:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(1000L, "measurement.sgtm.upload.min_delay_after_broadcast", 49).get();
            case 25:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(3600000L, "measurement.upload.window_interval", 79).get();
            case Build.API_LEVELS.API_26 /* 26 */:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(60000L, "measurement.alarm_manager.minimum_interval", 27).get();
            case Build.API_LEVELS.API_27 /* 27 */:
                List list8 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(1800000L, "measurement.upload.retry_time", 77).get();
            case Build.API_LEVELS.API_28 /* 28 */:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(200L, "measurement.audience.filter_result_max_count", 22).get()).longValue());
            default:
                List list10 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(7, "measurement.config.url_authority", "app-measurement.com").get();
        }
    }

    public b(B0 b02) {
        this.f2274S = 15;
    }

    @Override // Y0.d
    public void m() {
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public void r() {
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public void start(long j) {
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public void waitUntilIdle(long j) {
    }

    @Override // Y0.d
    public void d(int i5, Serializable serializable) {
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public void close(long j, long j6, long j7, long j8, long j9) {
    }
}
