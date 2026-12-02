package io.sentry.cache.tape;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f9828c = new f(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f9829a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9830b;

    public f(long j, int i6) {
        this.f9829a = j;
        this.f9830b = i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f.class.getSimpleName());
        sb.append("[position=");
        sb.append(this.f9829a);
        sb.append(", length=");
        return AbstractC0025m0.n(sb, this.f9830b, "]");
    }
}
