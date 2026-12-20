package cc;

import j9.g;
import java.util.Hashtable;
import je.j;
import je.k;
import je.l;

/* loaded from: classes3.dex */
public class d extends g {

    /* renamed from: c, reason: collision with root package name */
    private Hashtable f5930c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5931d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5932e = false;

    private e j() {
        try {
            return new e(this, this.f5930c);
        } catch (k e10) {
            throw e10;
        } catch (l e11) {
            throw e11;
        } catch (j e12) {
            throw new j9.e(e12.getMessage());
        }
    }

    @Override // j9.g
    public j9.f d() {
        try {
            return new e(this, this.f5930c, this.f5932e);
        } catch (j e10) {
            throw new j9.e(e10.getMessage());
        }
    }

    @Override // j9.g
    public void e(String str, boolean z10) {
        str.getClass();
        if (str.equals("http://javax.xml.XMLConstants/feature/secure-processing")) {
            this.f5932e = z10;
            return;
        }
        if (str.equals("http://xml.org/sax/features/namespaces")) {
            f(z10);
            return;
        }
        if (str.equals("http://xml.org/sax/features/validation")) {
            g(z10);
            return;
        }
        if (str.equals("http://apache.org/xml/features/xinclude")) {
            k(z10);
            return;
        }
        if (this.f5930c == null) {
            this.f5930c = new Hashtable();
        }
        this.f5930c.put(str, z10 ? Boolean.TRUE : Boolean.FALSE);
        try {
            j();
        } catch (k e10) {
            this.f5930c.remove(str);
            throw e10;
        } catch (l e11) {
            this.f5930c.remove(str);
            throw e11;
        }
    }

    public l9.a h() {
        return null;
    }

    public boolean i() {
        return this.f5931d;
    }

    public void k(boolean z10) {
        this.f5931d = z10;
    }
}
