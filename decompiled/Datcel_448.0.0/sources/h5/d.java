package h5;

import j5.AbstractC0876n;
import l5.h;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f12345d = new d(1, null, false);

    /* renamed from: e, reason: collision with root package name */
    public static final d f12346e = new d(2, null, false);

    /* renamed from: a, reason: collision with root package name */
    public final int f12347a;

    /* renamed from: b, reason: collision with root package name */
    public final h f12348b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12349c;

    public d(int i9, h hVar, boolean z8) {
        this.f12347a = i9;
        this.f12348b = hVar;
        this.f12349c = z8;
        AbstractC0876n.c(!z8 || i9 == 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperationSource{source=");
        int i9 = this.f12347a;
        sb.append(i9 != 1 ? i9 != 2 ? "null" : "Server" : "User");
        sb.append(", queryParams=");
        sb.append(this.f12348b);
        sb.append(", tagged=");
        sb.append(this.f12349c);
        sb.append('}');
        return sb.toString();
    }
}
