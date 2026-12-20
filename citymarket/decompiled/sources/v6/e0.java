package v6;

import java.util.StringTokenizer;

/* loaded from: classes.dex */
class e0 {

    /* renamed from: a, reason: collision with root package name */
    private StringTokenizer f34705a;

    /* renamed from: b, reason: collision with root package name */
    private String f34706b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f34707c;

    public e0(String str, String str2, boolean z10) {
        this.f34705a = new StringTokenizer(str, str2, z10);
        this.f34706b = null;
    }

    boolean a() {
        if (this.f34706b != null) {
            return true;
        }
        return this.f34705a.hasMoreTokens();
    }

    public String b() {
        String str = this.f34706b;
        if (str == null) {
            return this.f34705a.nextToken();
        }
        this.f34706b = null;
        return str;
    }

    public boolean c(String[] strArr) {
        String str = this.f34706b;
        if (str != null) {
            strArr[0] = str.trim();
            return true;
        }
        if (!this.f34705a.hasMoreTokens()) {
            return false;
        }
        String nextToken = this.f34705a.nextToken();
        this.f34706b = nextToken;
        strArr[0] = nextToken.trim();
        return true;
    }

    public boolean d() {
        return this.f34707c;
    }

    public e0(String str, String str2, boolean z10, boolean z11) {
        this(str, str2, z10);
        this.f34707c = z11;
    }
}
