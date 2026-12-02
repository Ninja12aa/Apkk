package io.sentry.android.core.performance;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final TimeSpan f9363H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public final TimeSpan f9364L = new Object();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        int compare = Long.compare(this.f9363H.f9356M, cVar.f9363H.f9356M);
        if (compare == 0) {
            return Long.compare(this.f9364L.f9356M, cVar.f9364L.f9356M);
        }
        return compare;
    }
}
