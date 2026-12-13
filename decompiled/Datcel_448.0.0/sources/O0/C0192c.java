package O0;

import java.util.Objects;
import u7.AbstractC1330t;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;

/* renamed from: O0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0192c {

    /* renamed from: a, reason: collision with root package name */
    public final String f4831a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4832b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4833c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4834d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4835e;

    /* renamed from: f, reason: collision with root package name */
    public final String f4836f;

    /* renamed from: g, reason: collision with root package name */
    public final String f4837g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4838h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC1456Q f4839i;

    /* renamed from: j, reason: collision with root package name */
    public final C0191b f4840j;

    public C0192c(C0190a c0190a, AbstractC1456Q abstractC1456Q, C0191b c0191b) {
        this.f4831a = c0190a.f4818a;
        this.f4832b = c0190a.f4819b;
        this.f4833c = c0190a.f4820c;
        this.f4834d = c0190a.f4821d;
        this.f4836f = c0190a.f4824g;
        this.f4837g = c0190a.f4825h;
        this.f4835e = c0190a.f4823f;
        this.f4838h = c0190a.f4826i;
        this.f4839i = abstractC1456Q;
        this.f4840j = c0191b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0192c.class == obj.getClass()) {
            C0192c c0192c = (C0192c) obj;
            if (this.f4831a.equals(c0192c.f4831a) && this.f4832b == c0192c.f4832b && this.f4833c.equals(c0192c.f4833c) && this.f4834d == c0192c.f4834d && this.f4835e == c0192c.f4835e) {
                AbstractC1456Q abstractC1456Q = this.f4839i;
                abstractC1456Q.getClass();
                if (AbstractC1484t.f(c0192c.f4839i, abstractC1456Q) && this.f4840j.equals(c0192c.f4840j) && Objects.equals(this.f4836f, c0192c.f4836f) && Objects.equals(this.f4837g, c0192c.f4837g) && Objects.equals(this.f4838h, c0192c.f4838h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f4840j.hashCode() + ((this.f4839i.hashCode() + ((((AbstractC1330t.a((AbstractC1330t.a(217, 31, this.f4831a) + this.f4832b) * 31, 31, this.f4833c) + this.f4834d) * 31) + this.f4835e) * 31)) * 31)) * 31;
        String str = this.f4836f;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f4837g;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4838h;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
