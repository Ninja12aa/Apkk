package I8;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f3023b;

    public a0(String str) {
        this.f3022a = str;
        C c10 = new C(str);
        this.f3023b = c10;
        Q.a().getClass();
        Q.f3000b.put(str, c10);
    }

    public final boolean a(int i10) {
        P p10;
        if (i10 == 2) {
            if ("_default_config_tag".equals(this.f3022a)) {
                return true;
            }
            W.e("hmsSdk", "verifyURL(): type: preins. Only default config can report Pre-install data.");
            return false;
        }
        C c10 = this.f3023b;
        if (i10 == 0) {
            p10 = c10.f2956b;
        } else if (i10 != 1) {
            p10 = null;
            if (i10 == 2 || i10 == 3) {
                c10.getClass();
            }
        } else {
            p10 = c10.f2955a;
        }
        if (p10 != null && !TextUtils.isEmpty(p10.f2989a)) {
            return true;
        }
        W.e("hmsSdk", "verifyURL(): URL check failed. type: " + i10);
        return false;
    }
}
