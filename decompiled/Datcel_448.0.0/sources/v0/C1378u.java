package v0;

import a.AbstractC0345a;
import android.net.Uri;
import java.util.List;
import java.util.Objects;
import u7.AbstractC1330t;
import x4.AbstractC1451L;
import x4.C1447H;
import y0.AbstractC1527v;

/* renamed from: v0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1378u {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f17002a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17003b;

    /* renamed from: c, reason: collision with root package name */
    public final List f17004c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1451L f17005d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17006e;

    /* renamed from: f, reason: collision with root package name */
    public final long f17007f;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1527v.F(5);
        AbstractC1527v.F(6);
        AbstractC1527v.F(7);
    }

    public C1378u(Uri uri, String str, AbstractC0345a abstractC0345a, List list, AbstractC1451L abstractC1451L, String str2, long j9) {
        this.f17002a = uri;
        this.f17003b = AbstractC1341D.n(str);
        this.f17004c = list;
        this.f17005d = abstractC1451L;
        C1447H C8 = AbstractC1451L.C();
        for (int i9 = 0; i9 < abstractC1451L.size(); i9++) {
            ((C1380w) abstractC1451L.get(i9)).getClass();
            C8.a(new C1380w());
        }
        C8.f();
        this.f17006e = str2;
        this.f17007f = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1378u)) {
            return false;
        }
        C1378u c1378u = (C1378u) obj;
        return this.f17002a.equals(c1378u.f17002a) && Objects.equals(this.f17003b, c1378u.f17003b) && Objects.equals(null, null) && this.f17004c.equals(c1378u.f17004c) && this.f17005d.equals(c1378u.f17005d) && Objects.equals(this.f17006e, c1378u.f17006e) && this.f17007f == c1378u.f17007f;
    }

    public final int hashCode() {
        int hashCode = this.f17002a.hashCode() * 31;
        String str = this.f17003b;
        int hashCode2 = (this.f17005d.hashCode() + ((this.f17004c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 961)) * 31;
        return (int) (((hashCode2 + (this.f17006e != null ? r2.hashCode() : 0)) * 31) + this.f17007f);
    }
}
