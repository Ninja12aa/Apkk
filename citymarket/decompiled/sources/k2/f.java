package k2;

import aa.g;
import aa.k;
import aa.u;
import android.app.Activity;
import android.os.Bundle;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.AnalyticsKt;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.messaging.Constants;
import e3.h0;
import ha.r;
import java.util.Locale;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public abstract class f implements j2.c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f30042a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final FirebaseAnalytics f30043b = AnalyticsKt.getAnalytics(Firebase.INSTANCE);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(u uVar, Bundle bundle) {
        k.f(uVar, "$eventName");
        k.f(bundle, "$bundle");
        f30043b.logEvent((String) uVar.f547a, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(f fVar, h0 h0Var) {
        k.f(fVar, "this$0");
        k.f(h0Var, "$definition");
        String name = h0Var.getName();
        k.e(name, "definition.name");
        String Y = h0Var.Y();
        k.e(Y, "definition.objectName");
        fVar.C(name, Y);
    }

    private final void C(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, str);
        bundle.putString(FirebaseAnalytics.Param.SCREEN_CLASS, str2);
        f30043b.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(Bundle bundle) {
        k.f(bundle, "$bundle");
        f30043b.logEvent(FirebaseAnalytics.Event.PURCHASE, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(Bundle bundle) {
        k.f(bundle, "$bundle");
        f30043b.logEvent(FirebaseAnalytics.Event.ADD_TO_CART, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(f fVar, String str) {
        k.f(fVar, "this$0");
        k.f(str, "$viewName");
        fVar.C(str, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        if (aa.k.h(r0.charAt(0), 90) > 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void z(String str, final Bundle bundle) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '.') {
                sb2.append("_");
            } else if (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || (('0' <= charAt && charAt < ':') || charAt == '_'))) {
                sb2.append(charAt);
            }
        }
        final u uVar = new u();
        String sb3 = sb2.toString();
        k.e(sb3, "eventNameBuilder.toString()");
        uVar.f547a = sb3;
        if (sb3.length() > 0) {
            if (((String) uVar.f547a).length() > 40) {
                Object obj = uVar.f547a;
                str2 = ((String) obj).substring(((String) obj).length() - 40);
                k.e(str2, "this as java.lang.String).substring(startIndex)");
            } else {
                str2 = (String) uVar.f547a;
            }
            uVar.f547a = str2;
            if (str2.charAt(0) == '_') {
                String substring = ((String) uVar.f547a).substring(1);
                k.e(substring, "this as java.lang.String).substring(startIndex)");
                uVar.f547a = substring;
            }
            String str3 = (String) uVar.f547a;
            Locale locale = Locale.ROOT;
            String upperCase = str3.toUpperCase(locale);
            k.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (k.h(upperCase.charAt(0), 65) >= 0) {
                String upperCase2 = ((String) uVar.f547a).toUpperCase(locale);
                k.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append('A');
            String substring2 = ((String) uVar.f547a).substring(1);
            k.e(substring2, "this as java.lang.String).substring(startIndex)");
            sb4.append(substring2);
            uVar.f547a = sb4.toString();
            g0.f34458c.h(new Runnable() { // from class: k2.c
                @Override // java.lang.Runnable
                public final void run() {
                    f.A(u.this, bundle);
                }
            });
        }
    }

    public void D(String str, String str2, String str3, long j10) {
        k.f(str, "category");
        k.f(str2, "action");
        k.f(str3, Constants.ScionAnalytics.PARAM_LABEL);
        g(str, str2, str3, j10, null);
    }

    @Override // j2.c
    public void b(String str, String str2, String str3, String str4, double d10, long j10, String str5) {
        k.f(str, "transactionId");
        k.f(str2, "itemId");
        k.f(str3, AppMeasurementSdk.ConditionalUserProperty.NAME);
        k.f(str4, "category");
        k.f(str5, AppsFlyerProperties.CURRENCY_CODE);
        final Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, str3);
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, str4);
        bundle.putDouble(FirebaseAnalytics.Param.PRICE, d10);
        bundle.putLong(FirebaseAnalytics.Param.QUANTITY, j10);
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, str5);
        g0.f34458c.h(new Runnable() { // from class: k2.d
            @Override // java.lang.Runnable
            public final void run() {
                f.F(bundle);
            }
        });
    }

    @Override // j2.c
    public void c(Activity activity, final String str) {
        k.f(activity, "activity");
        k.f(str, "viewName");
        g0.f34458c.h(new Runnable() { // from class: k2.b
            @Override // java.lang.Runnable
            public final void run() {
                f.G(f.this, str);
            }
        });
    }

    @Override // j2.c
    public void d(String str) {
        k.f(str, "trackerId");
    }

    @Override // j2.b
    public void e(Activity activity, final h0 h0Var) {
        k.f(activity, "activity");
        k.f(h0Var, "definition");
        g0.f34458c.h(new Runnable() { // from class: k2.e
            @Override // java.lang.Runnable
            public final void run() {
                f.B(f.this, h0Var);
            }
        });
    }

    @Override // j2.b
    public void f(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // j2.c
    public void g(String str, String str2, String str3, long j10, x3.e eVar) {
        Bundle bundle;
        k.f(str, "category");
        k.f(str2, "action");
        k.f(str3, Constants.ScionAnalytics.PARAM_LABEL);
        if (eVar == null || (bundle = eVar.b()) == null) {
            bundle = new Bundle();
        }
        bundle.putString("gx_category", str);
        bundle.putString("gx_label", str3);
        bundle.putLong("gx_value", j10);
        z(str2, bundle);
    }

    @Override // j2.b
    public void i(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // j2.b
    public void j(h1 h1Var, e3.a aVar) {
        String name;
        String str;
        String str2;
        k.f(h1Var, "context");
        k.f(aVar, "action");
        if (k.a(aVar.getName(), "ClientStart")) {
            return;
        }
        if (aVar.b1() != null) {
            str = aVar.b1().getName();
            k.e(str, "action.viewDefinition.name");
            String Y = aVar.b1().Y();
            k.e(Y, "objectName");
            int W = r.W(Y, '.', 0, false, 6, null);
            if (W != -1) {
                k.e(Y, "objectName");
                Y = Y.substring(W + 1);
                k.e(Y, "this as java.lang.String).substring(startIndex)");
            }
            name = Y + '_' + aVar.getName();
        } else {
            name = aVar.getName();
            k.e(name, "action.name");
            str = "<Unknown>";
        }
        String str3 = name;
        String str4 = str;
        j2.e eVar = h1Var.g() == null ? null : (j2.e) n5.d.a(j2.e.class, h1Var.g().c());
        if (eVar == null || (str2 = eVar.getLabel()) == null) {
            str2 = "";
        }
        D(str4, str3, str2, eVar != null ? eVar.getValue() : 0L);
    }

    @Override // j2.c
    public void k(String str, String str2, double d10, double d11, double d12, String str3) {
        k.f(str, "transactionId");
        k.f(str2, FirebaseAnalytics.Param.AFFILIATION);
        k.f(str3, AppsFlyerProperties.CURRENCY_CODE);
        final Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, str);
        bundle.putString(FirebaseAnalytics.Param.AFFILIATION, str2);
        bundle.putDouble("value", d10);
        bundle.putDouble(FirebaseAnalytics.Param.TAX, d11);
        bundle.putDouble(FirebaseAnalytics.Param.SHIPPING, d12);
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, str3);
        g0.f34458c.h(new Runnable() { // from class: k2.a
            @Override // java.lang.Runnable
            public final void run() {
                f.E(bundle);
            }
        });
    }
}
