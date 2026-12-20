package I8;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: renamed from: I8.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0654w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0654w f3093b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3094a;

    /* JADX INFO: renamed from: I8.w$a */
    public static class a extends AbstractC0643k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3096b;

        public a(String str, String str2) {
            this.f3095a = str;
            this.f3096b = str2;
        }

        public final int a() {
            String str = this.f3095a;
            String str2 = this.f3096b;
            AbstractC0635c.n(str, str2);
            AbstractC0635c.n(str, str2);
            AbstractC0635c.n(str, str2);
            return 0;
        }
    }

    public static C0654w a() {
        C0654w c0654w;
        synchronized (C0654w.class) {
            try {
                if (f3093b == null) {
                    f3093b = new C0654w();
                }
                c0654w = f3093b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0654w;
    }

    public final String b(boolean z10) {
        if (!z10) {
            return "";
        }
        String strB = Q.a().f3002a.f3070e;
        if (TextUtils.isEmpty(strB)) {
            strB = C0642j.b(this.f3094a, "global_v2", "uuid");
            if (TextUtils.isEmpty(strB)) {
                strB = UUID.randomUUID().toString().replace("-", "");
                C0642j.e(this.f3094a, "global_v2", "uuid", strB);
            }
            Q.a().f3002a.f3070e = strB;
        }
        return strB;
    }
}
