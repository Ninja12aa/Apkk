package v5;

import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: i, reason: collision with root package name */
    public static final char[] f12250i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f12251a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12252b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12253c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12254d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12255e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12256f;

    /* renamed from: g, reason: collision with root package name */
    public final String f12257g;

    /* renamed from: h, reason: collision with root package name */
    public final String f12258h;

    public d(String scheme, String str, String str2, String host, int i5, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        l.f(scheme, "scheme");
        l.f(host, "host");
        this.f12251a = scheme;
        this.f12252b = str;
        this.f12253c = str2;
        this.f12254d = host;
        this.f12255e = i5;
        this.f12256f = arrayList2;
        this.f12257g = str3;
        this.f12258h = str4;
        scheme.equals("https");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && l.a(((d) obj).f12258h, this.f12258h);
    }

    public final int hashCode() {
        return this.f12258h.hashCode();
    }

    public final String toString() {
        return this.f12258h;
    }
}
