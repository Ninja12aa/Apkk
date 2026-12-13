package X4;

import android.net.Uri;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import java.util.HashMap;
import java.util.Set;
import u7.AbstractC1330t;

/* renamed from: X4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0303c {

    /* renamed from: d, reason: collision with root package name */
    public static final zzan f7545d;

    /* renamed from: a, reason: collision with root package name */
    public final String f7546a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7547b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7548c;

    static {
        HashMap hashMap = new HashMap();
        AbstractC1330t.h(2, hashMap, "recoverEmail", 0, "resetPassword");
        AbstractC1330t.h(4, hashMap, "signIn", 1, "verifyEmail");
        AbstractC1330t.h(5, hashMap, "verifyBeforeChangeEmail", 6, "revertSecondFactorAddition");
        f7545d = zzan.zza(hashMap);
    }

    public C0303c(String str) {
        String a2 = a(str, "apiKey");
        String a4 = a(str, "oobCode");
        String a6 = a(str, "mode");
        if (a2 == null || a4 == null || a6 == null) {
            throw new IllegalArgumentException("apiKey, oobCode and mode are required in a valid action code URL");
        }
        com.google.android.gms.common.internal.D.d(a2);
        com.google.android.gms.common.internal.D.d(a4);
        this.f7546a = a4;
        com.google.android.gms.common.internal.D.d(a6);
        this.f7547b = a6;
        a(str, "continueUrl");
        a(str, "lang");
        this.f7548c = a(str, "tenantId");
    }

    public static String a(String str, String str2) {
        Uri parse = Uri.parse(str);
        try {
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return parse.getQueryParameter(str2);
            }
            if (!queryParameterNames.contains("link")) {
                return null;
            }
            String queryParameter = parse.getQueryParameter("link");
            com.google.android.gms.common.internal.D.d(queryParameter);
            return Uri.parse(queryParameter).getQueryParameter(str2);
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
