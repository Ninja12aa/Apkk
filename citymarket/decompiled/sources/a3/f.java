package a3;

import a3.g;
import android.content.Context;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
class f implements u3.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f466a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.c f467b;

    /* renamed from: c, reason: collision with root package name */
    private g f468c;

    public f(Context context, u3.c cVar) {
        this.f466a = context;
        this.f467b = cVar;
    }

    private void g() {
        try {
            if (this.f468c == null) {
                g0.f34465j.g("Create CryptoHelper for secure storage");
                g gVar = new g(this.f466a, this.f467b.getString("gx::encryption::encryption_data"));
                this.f468c = gVar;
                this.f467b.setString("gx::encryption::encryption_data", gVar.d());
            }
        } catch (g.b e10) {
            g0.f34465j.r("ClientStorage", "Exception initializing ClientStorage encryption support", e10);
            this.f467b.a("gx::encryption::encryption_data");
        }
    }

    @Override // u3.a
    public void a(String str) {
        this.f467b.a(str);
        this.f467b.a("gx::encryption::is_encrypted>>" + str);
    }

    @Override // u3.a
    public boolean b(String str, boolean z10) {
        return this.f467b.b(str, z10);
    }

    @Override // u3.a
    public void c(String str, String str2) {
        this.f467b.setString(str, str2);
        this.f467b.a("gx::encryption::is_encrypted>>" + str);
    }

    @Override // u3.a
    public void clear() {
        this.f467b.clear();
        this.f468c = null;
        g();
    }

    @Override // u3.a
    public String d(String str, String str2) {
        String string = this.f467b.getString(str);
        if (!v.d(string)) {
            return str2;
        }
        boolean z10 = false;
        if (this.f467b.b("gx::encryption::is_encrypted>>" + str, false)) {
            g();
            g gVar = this.f468c;
            if (gVar != null) {
                try {
                    string = gVar.a(string);
                    z10 = true;
                } catch (g.b e10) {
                    g0.f34465j.r("ClientStorage", "Exception decrypting value", e10);
                }
            }
            if (!z10) {
                a(str);
                return str2;
            }
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    @Override // u3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(String str, String str2) {
        boolean z10;
        g();
        g gVar = this.f468c;
        if (gVar != null) {
            try {
                str2 = gVar.b(str2);
                z10 = true;
            } catch (g.b e10) {
                g0.f34465j.r("ClientStorage", "Exception encrypting value", e10);
            }
            if (z10) {
                c(str, str2);
                return;
            }
            this.f467b.setString(str, str2);
            this.f467b.setBoolean("gx::encryption::is_encrypted>>" + str, true);
            return;
        }
        z10 = false;
        if (z10) {
        }
    }

    @Override // u3.a
    public void f(String str, boolean z10) {
        this.f467b.setBoolean(str, z10);
    }
}
