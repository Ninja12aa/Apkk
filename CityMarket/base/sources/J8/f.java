package J8;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: PushClientSp.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends p342v8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3839b;

    private f(Context context) {
        super(context, "push_client_self_info");
        this.f3839b = context;
    }

    public static f e(Context context) {
        return new f(context);
    }

    public final String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return p262q8.a.a(this.f3839b, b(str));
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("getSecureData"), "i");
            return "";
        }
    }

    public final boolean g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return d(str, p262q8.a.b(this.f3839b, str2));
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("saveSecureData"), "i");
            return false;
        }
    }

    public final String h(String str) {
        try {
            return TextUtils.isEmpty(str) ? f("token_info_v2") : f(str);
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("getSecureData"), "i");
            return "";
        }
    }

    public final void i(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                g("token_info_v2", str2);
            } else {
                g(str, str2);
            }
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("saveSecureData"), "i");
        }
    }
}
