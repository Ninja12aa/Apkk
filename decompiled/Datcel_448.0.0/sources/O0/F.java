package O0;

import android.net.Uri;
import java.util.Objects;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;
import x4.i0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1456Q f4797a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f4798b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4799c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4800d;

    /* renamed from: e, reason: collision with root package name */
    public final String f4801e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4802f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f4803g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4804h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4805i;

    /* renamed from: j, reason: collision with root package name */
    public final String f4806j;

    /* renamed from: k, reason: collision with root package name */
    public final String f4807k;
    public final String l;

    public F(E e9) {
        this.f4797a = AbstractC1456Q.a(e9.f4786a);
        this.f4798b = e9.f4787b.f();
        String str = e9.f4789d;
        String str2 = AbstractC1527v.f17731a;
        this.f4799c = str;
        this.f4800d = e9.f4790e;
        this.f4801e = e9.f4791f;
        this.f4803g = e9.f4792g;
        this.f4804h = e9.f4793h;
        this.f4802f = e9.f4788c;
        this.f4805i = e9.f4794i;
        this.f4806j = e9.f4796k;
        this.f4807k = e9.l;
        this.l = e9.f4795j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || F.class != obj.getClass()) {
            return false;
        }
        F f9 = (F) obj;
        if (this.f4802f != f9.f4802f) {
            return false;
        }
        AbstractC1456Q abstractC1456Q = this.f4797a;
        abstractC1456Q.getClass();
        return AbstractC1484t.f(f9.f4797a, abstractC1456Q) && this.f4798b.equals(f9.f4798b) && Objects.equals(this.f4800d, f9.f4800d) && Objects.equals(this.f4799c, f9.f4799c) && Objects.equals(this.f4801e, f9.f4801e) && Objects.equals(this.l, f9.l) && Objects.equals(this.f4803g, f9.f4803g) && Objects.equals(this.f4806j, f9.f4806j) && Objects.equals(this.f4807k, f9.f4807k) && Objects.equals(this.f4804h, f9.f4804h) && Objects.equals(this.f4805i, f9.f4805i);
    }

    public final int hashCode() {
        int hashCode = (this.f4798b.hashCode() + ((this.f4797a.hashCode() + 217) * 31)) * 31;
        String str = this.f4800d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f4799c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4801e;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4802f) * 31;
        String str4 = this.l;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.f4803g;
        int hashCode6 = (hashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f4806j;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f4807k;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f4804h;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f4805i;
        return hashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}
