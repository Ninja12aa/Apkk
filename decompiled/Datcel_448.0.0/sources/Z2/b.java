package Z2;

import B2.v;
import android.content.Context;
import h3.InterfaceC0781a;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8110a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0781a f8111b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0781a f8112c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8113d;

    public b(Context context, InterfaceC0781a interfaceC0781a, InterfaceC0781a interfaceC0781a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f8110a = context;
        if (interfaceC0781a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f8111b = interfaceC0781a;
        if (interfaceC0781a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f8112c = interfaceC0781a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f8113d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f8110a.equals(((b) cVar).f8110a)) {
                b bVar = (b) cVar;
                if (this.f8111b.equals(bVar.f8111b) && this.f8112c.equals(bVar.f8112c) && this.f8113d.equals(bVar.f8113d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f8110a.hashCode() ^ 1000003) * 1000003) ^ this.f8111b.hashCode()) * 1000003) ^ this.f8112c.hashCode()) * 1000003) ^ this.f8113d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f8110a);
        sb.append(", wallClock=");
        sb.append(this.f8111b);
        sb.append(", monotonicClock=");
        sb.append(this.f8112c);
        sb.append(", backendName=");
        return v.n(sb, this.f8113d, "}");
    }
}
