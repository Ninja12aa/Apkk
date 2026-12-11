package n2;

import B.AbstractC0020i;
import android.content.Context;
import v2.InterfaceC1810a;

/* renamed from: n2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1643b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11311a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1810a f11312b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1810a f11313c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11314d;

    public C1643b(Context context, InterfaceC1810a interfaceC1810a, InterfaceC1810a interfaceC1810a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f11311a = context;
        if (interfaceC1810a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f11312b = interfaceC1810a;
        if (interfaceC1810a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f11313c = interfaceC1810a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f11314d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f11311a.equals(((C1643b) cVar).f11311a)) {
                C1643b c1643b = (C1643b) cVar;
                if (this.f11312b.equals(c1643b.f11312b) && this.f11313c.equals(c1643b.f11313c) && this.f11314d.equals(c1643b.f11314d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f11311a.hashCode() ^ 1000003) * 1000003) ^ this.f11312b.hashCode()) * 1000003) ^ this.f11313c.hashCode()) * 1000003) ^ this.f11314d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f11311a);
        sb.append(", wallClock=");
        sb.append(this.f11312b);
        sb.append(", monotonicClock=");
        sb.append(this.f11313c);
        sb.append(", backendName=");
        return AbstractC0020i.m(sb, this.f11314d, "}");
    }
}
