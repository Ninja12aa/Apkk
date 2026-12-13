package C0;

import android.text.TextUtils;
import u7.AbstractC1330t;
import v0.C1372o;
import y0.AbstractC1506a;

/* renamed from: C0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0015h {

    /* renamed from: a, reason: collision with root package name */
    public final String f886a;

    /* renamed from: b, reason: collision with root package name */
    public final C1372o f887b;

    /* renamed from: c, reason: collision with root package name */
    public final C1372o f888c;

    /* renamed from: d, reason: collision with root package name */
    public final int f889d;

    /* renamed from: e, reason: collision with root package name */
    public final int f890e;

    public C0015h(String str, C1372o c1372o, C1372o c1372o2, int i9, int i10) {
        AbstractC1506a.c(i9 == 0 || i10 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f886a = str;
        c1372o.getClass();
        this.f887b = c1372o;
        c1372o2.getClass();
        this.f888c = c1372o2;
        this.f889d = i9;
        this.f890e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0015h.class == obj.getClass()) {
            C0015h c0015h = (C0015h) obj;
            if (this.f889d == c0015h.f889d && this.f890e == c0015h.f890e && this.f886a.equals(c0015h.f886a) && this.f887b.equals(c0015h.f887b) && this.f888c.equals(c0015h.f888c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f888c.hashCode() + ((this.f887b.hashCode() + AbstractC1330t.a((((527 + this.f889d) * 31) + this.f890e) * 31, 31, this.f886a)) * 31);
    }
}
