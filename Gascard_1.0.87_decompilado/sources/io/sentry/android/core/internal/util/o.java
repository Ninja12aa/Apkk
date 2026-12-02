package io.sentry.android.core.internal.util;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final long f9295H;

    /* renamed from: L, reason: collision with root package name */
    public final long f9296L;

    public o(long j, long j6) {
        this.f9295H = j;
        this.f9296L = j6;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o oVar = (o) obj;
        int compare = Long.compare(this.f9296L, oVar.f9296L);
        if (compare != 0) {
            return compare;
        }
        return Long.compare(this.f9295H, oVar.f9295H);
    }
}
