package E1;

import H1.C0145b;
import H1.C0153j;
import H1.L;
import H1.M;
import H1.q;
import H1.w;
import N1.J;
import Y2.Q7;
import Y2.k8;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.cardview.widget.CardView;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c0.C0719h;
import c0.InterfaceC0720i;
import c0.InterfaceC0724m;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0939r1;
import com.google.android.gms.internal.measurement.R1;
import com.google.android.gms.internal.measurement.T1;
import com.google.firebase.perf.util.Constants;
import g0.AbstractC1342b;
import g0.C1341a;
import g3.G;
import g3.InterfaceC1412w;
import io.flutter.Build;
import j2.InterfaceC1469e;
import java.util.List;
import mx.kelder.R;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g implements J, Q7, P2.e, T0.a, T3.d, InterfaceC1469e, Z3.c, InterfaceC0724m, InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static g f1269T;

    /* renamed from: U, reason: collision with root package name */
    public static g f1270U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ g f1271V = new g(19);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ g f1272W = new g(20);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ g f1273X = new g(21);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ g f1274Y = new g(22);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ g f1275Z = new g(23);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ g f1276a0 = new g(24);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ g f1277b0 = new g(25);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ g f1278c0 = new g(26);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ g f1279d0 = new g(27);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ g f1280e0 = new g(28);

    /* renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ g f1281f0 = new g(29);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1282S;

    public /* synthetic */ g(int i5) {
        this.f1282S = i5;
    }

    public static String a(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int charAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c6 = (char) ((charAt >> 16) & Constants.MAX_HOST_LENGTH);
        char c7 = (char) ((charAt >> 8) & Constants.MAX_HOST_LENGTH);
        char c8 = (char) (charAt & Constants.MAX_HOST_LENGTH);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c6);
        if (length >= 2) {
            sb2.append(c7);
        }
        if (length >= 3) {
            sb2.append(c8);
        }
        return sb2.toString();
    }

    @Override // j2.InterfaceC1469e
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    public C0153j b() {
        C0153j c0153j;
        C0153j c0153j2 = C0153j.f1926g;
        if (c0153j2 != null) {
            return c0153j2;
        }
        synchronized (this) {
            c0153j = C0153j.f1926g;
            if (c0153j == null) {
                R0.b a3 = R0.b.a(w.a());
                kotlin.jvm.internal.l.e(a3, "getInstance(applicationContext)");
                C0153j c0153j3 = new C0153j(a3, new C0145b(0));
                C0153j.f1926g = c0153j3;
                c0153j = c0153j3;
            }
        }
        return c0153j;
    }

    @Override // N1.J
    public void c(JSONObject jSONObject) {
        String optString = jSONObject != null ? jSONObject.optString(ViewHierarchyConstants.ID_KEY) : null;
        if (optString == null) {
            Log.w("L", "No user ID returned on Me request");
            return;
        }
        String optString2 = jSONObject.optString("link");
        String optString3 = jSONObject.optString("profile_picture", null);
        M.f1873d.e().a(new L(optString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString(io.flutter.plugins.firebase.analytics.Constants.NAME), optString2 != null ? Uri.parse(optString2) : null, optString3 != null ? Uri.parse(optString3) : null), true);
    }

    @Override // N1.J
    public void d(q qVar) {
        Log.e("L", "Got unexpected exception: " + qVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0051, code lost:
    
        X2.E3.b(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0054, code lost:
    
        throw null;
     */
    @Override // Z3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(Z3.d r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.g.e(Z3.d):void");
    }

    @Override // Y2.Q7
    public Object f(Object obj) {
        switch (this.f1282S) {
            case 8:
                return new O3.c((k8) obj);
            default:
                return ((O3.b) obj).a();
        }
    }

    @Override // T0.a
    public CharSequence i(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f6216S.getString(R.string.not_set);
        }
        return null;
    }

    @Override // P2.e
    public P2.d j(Context context, String str, P2.c cVar) {
        P2.d dVar = new P2.d();
        int b2 = cVar.b(context, str);
        dVar.f2855a = b2;
        if (b2 != 0) {
            dVar.f2857c = -1;
            return dVar;
        }
        int a3 = cVar.a(context, str, true);
        dVar.f2856b = a3;
        if (a3 != 0) {
            dVar.f2857c = 1;
        }
        return dVar;
    }

    public Signature[] l(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    @Override // T3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public W3.b n(java.lang.String r20, int r21, java.util.EnumMap r22) {
        /*
            Method dump skipped, instructions count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.g.n(java.lang.String, int, java.util.EnumMap):W3.b");
    }

    public void o(U.g gVar, float f6) {
        C1341a c1341a = (C1341a) ((Drawable) gVar.f3121T);
        CardView cardView = (CardView) gVar.f3122U;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f6 != c1341a.f8944e || c1341a.f8945f != useCompatPadding || c1341a.f8946g != preventCornerOverlap) {
            c1341a.f8944e = f6;
            c1341a.f8945f = useCompatPadding;
            c1341a.f8946g = preventCornerOverlap;
            c1341a.b(null);
            c1341a.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            gVar.k(0, 0, 0, 0);
            return;
        }
        C1341a c1341a2 = (C1341a) ((Drawable) gVar.f3121T);
        float f7 = c1341a2.f8944e;
        float f8 = c1341a2.f8940a;
        int ceil = (int) Math.ceil(AbstractC1342b.a(f7, f8, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(AbstractC1342b.b(f7, f8, cardView.getPreventCornerOverlap()));
        gVar.k(ceil, ceil2, ceil, ceil2);
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f1282S) {
            case LTE_CA_VALUE:
                return new Boolean(((Boolean) C0939r1.f7527a.get()).booleanValue());
            case 20:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(14, "measurement.edpb.events_cached_in_no_data_mode", "_f,_v,_cmp").get();
            case Build.API_LEVELS.API_21 /* 21 */:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(50000L, "measurement.upload.max_public_events_per_day", 72).get()).longValue());
            case Build.API_LEVELS.API_22 /* 22 */:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case Build.API_LEVELS.API_23 /* 23 */:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(21600000L, "measurement.sgtm.upload.retry_max_wait", 52).get();
            case 24:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(5L, "measurement.sgtm.upload.batches_retrieval_limit", 46).get()).longValue());
            case 25:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(86400000L, "measurement.config.cache_time", 5).get();
            case Build.API_LEVELS.API_26 /* 26 */:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(1000L, "measurement.upload.debug_upload_interval", 9).get();
            case Build.API_LEVELS.API_27 /* 27 */:
                List list8 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(15000L, "measurement.upload.initial_upload_delay_time", 64).get();
            case Build.API_LEVELS.API_28 /* 28 */:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(605000L, "measurement.upload.google_signal_max_queue_time", 15).get();
            default:
                List list10 = G.f9110a;
                R1.f7106T.get();
                return (Boolean) T1.f7127a.b(0, "measurement.test.boolean_flag", false).get();
        }
    }

    public g(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f1282S = 16;
    }

    @Override // c0.InterfaceC0724m
    public void k() {
    }

    @Override // c0.InterfaceC0724m
    public void g(B.J j) {
    }

    @Override // c0.InterfaceC0724m
    public void h(InterfaceC0720i interfaceC0720i) {
    }

    @Override // c0.InterfaceC0724m
    public void m(C0719h c0719h) {
    }
}
