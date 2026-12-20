package S5;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1739l3;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f6807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f6808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f6810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E4 f6811e;

    public D4(E4 e10, boolean z10, Uri uri, String str, String str2) {
        this.f6807a = z10;
        this.f6808b = uri;
        this.f6809c = str;
        this.f6810d = str2;
        Objects.requireNonNull(e10);
        this.f6811e = e10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleN0;
        E4 e10 = this.f6811e;
        R4 r10 = e10.f6824a;
        r10.g();
        C1178s3 c1178s3 = r10.f7124a;
        String str = this.f6810d;
        Uri uri = this.f6808b;
        try {
            z6 z6Var = c1178s3.f7583i;
            N2 n10 = c1178s3.f7580f;
            C1178s3.k(z6Var);
            String str2 = "https://google.com/search?";
            String str3 = "referrer";
            String str4 = "gclid";
            if (TextUtils.isEmpty(str)) {
                bundleN0 = null;
            } else {
                try {
                    if (!TextUtils.isEmpty(str) && (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id"))) {
                        String[] strArr = z6.f7849g;
                        bundleN0 = z6Var.n0(Uri.parse("https://google.com/search?".concat(str)));
                        if (bundleN0 != null) {
                            bundleN0.putString("_cis", "referrer");
                        }
                    } else {
                        N2 n11 = z6Var.f7124a.f7580f;
                        C1178s3.m(n11);
                        n11.f7002m.a("Activity created with data 'referrer' without required params");
                        bundleN0 = null;
                    }
                } catch (RuntimeException e11) {
                    e = e11;
                    N2 n12 = e10.f6824a.f7124a.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.b(e, "Throwable caught in handleReferrerForOnActivityCreated");
                    return;
                }
            }
            boolean z10 = this.f6807a;
            I6 i10 = r10.f7071m;
            C1133m c1133m = c1178s3.f7578d;
            z6 z6Var2 = c1178s3.f7583i;
            String str5 = this.f6809c;
            if (z10) {
                C1178s3.k(z6Var2);
                Bundle bundleN1 = z6Var2.n0(uri);
                if (bundleN1 != null) {
                    bundleN1.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                    if (!bundleN1.containsKey("gclid") && bundleN0 != null && bundleN0.containsKey("gclid")) {
                        bundleN1.putString("_cer", "gclid=" + bundleN0.getString("gclid"));
                    }
                    C1739l3.a();
                    if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s3.s().m())) {
                        z6Var2.m0(bundleN1, uri, true);
                    }
                    r10.r(str5, "_cmp", bundleN1);
                    i10.a(bundleN1, str5);
                } else {
                    str4 = "gclid";
                    str2 = "https://google.com/search?";
                    str3 = "referrer";
                    C1739l3.a();
                    if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s3.s().m()) && uri.isHierarchical()) {
                        Bundle bundle = new Bundle();
                        z6Var2.m0(bundle, uri, false);
                        bundle.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                        r10.r(str5, "_cmp", bundle);
                    }
                }
            } else {
                str4 = "gclid";
                str2 = "https://google.com/search?";
                str3 = "referrer";
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C1178s3.m(n10);
            L2 l9 = n10.f7002m;
            l9.b(str, "Activity created with referrer");
            if (!c1133m.q(null, C1198v2.f7669D0)) {
                if (!str.contains(str4) || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                    C1178s3.m(n10);
                    l9.a("Activity created with data 'referrer' without required params");
                    return;
                } else {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    c1178s3.f7585k.getClass();
                    r10.u("auto", "_ldl", str, true, System.currentTimeMillis());
                    return;
                }
            }
            if (bundleN0 != null) {
                C1739l3.a();
                if (c1133m.q(null, C1198v2.f7671E0)) {
                    C1178s3.k(z6Var2);
                    if (z6.E(c1178s3.s().m())) {
                        Uri uri2 = Uri.parse(str2.concat(String.valueOf(str)));
                        if (uri2 != null) {
                            z6Var2.m0(bundleN0, uri2, true);
                        }
                    }
                }
                r10.r(str5, "_cmp", bundleN0);
                i10.a(bundleN0, str5);
            } else {
                String str6 = str2;
                C1178s3.m(n10);
                l9.b(str, "Referrer does not contain valid parameters");
                C1739l3.a();
                if (c1133m.q(null, C1198v2.f7671E0)) {
                    C1178s3.k(z6Var2);
                    if (z6.E(c1178s3.s().m())) {
                        Uri uri3 = Uri.parse(str6.concat(String.valueOf(str)));
                        Bundle bundle2 = new Bundle();
                        z6Var2.m0(bundle2, uri3, false);
                        bundle2.putString("_cis", str3);
                        r10.r(str5, "_cmp", bundle2);
                    }
                }
            }
            c1178s3.f7585k.getClass();
            r10.u("auto", "_ldl", null, true, System.currentTimeMillis());
        } catch (RuntimeException e12) {
            e = e12;
        }
    }
}
