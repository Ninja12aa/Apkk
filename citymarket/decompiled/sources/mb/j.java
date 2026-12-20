package mb;

import com.google.common.net.HttpHeaders;

/* loaded from: classes3.dex */
public class j extends h {

    /* renamed from: r, reason: collision with root package name */
    static final j f31361r = new j();

    public static he.f b() {
        return f31361r;
    }

    @Override // mb.h, he.f
    public boolean a(String str, String str2) {
        boolean a10 = super.a(str, str2);
        if (a10) {
            return a10;
        }
        boolean z10 = str2 == null || str2.length() == 0;
        if (str.startsWith("+")) {
            str = str.substring(1);
        }
        if ((!str.equalsIgnoreCase("Events") || (!z10 && !str2.equals("2.0"))) && ((!str.equalsIgnoreCase("MutationEvents") || (!z10 && !str2.equals("2.0"))) && ((!str.equalsIgnoreCase("Traversal") || (!z10 && !str2.equals("2.0"))) && (!str.equalsIgnoreCase(HttpHeaders.RANGE) || (!z10 && !str2.equals("2.0")))))) {
            if (!str.equalsIgnoreCase("MutationEvents")) {
                return false;
            }
            if (!z10 && !str2.equals("2.0")) {
                return false;
            }
        }
        return true;
    }
}
