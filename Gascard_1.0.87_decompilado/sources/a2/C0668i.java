package a2;

import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0668i extends o {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5439a;

    public C0668i(ArrayList arrayList) {
        this.f5439a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            return this.f5439a.equals(((C0668i) ((o) obj)).f5439a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5439a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f5439a + "}";
    }
}
