package z0;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public long f17969b = -9223372036854775807L;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f17968a = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f17969b, ((r) obj).f17969b);
    }
}
