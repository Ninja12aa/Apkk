package q4;

import java.util.Arrays;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1623b {

    /* renamed from: a, reason: collision with root package name */
    public final int f12478a;

    /* renamed from: b, reason: collision with root package name */
    public final C1624c f12479b;

    public /* synthetic */ C1623b(int i6, C1624c c1624c) {
        this.f12478a = i6;
        this.f12479b = c1624c;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C1623b) {
                C1623b c1623b = (C1623b) obj;
                if (this.f12478a == c1623b.f12478a && v.k(null, null) && v.k(this.f12479b, c1623b.f12479b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12478a), Boolean.FALSE, null, this.f12479b});
    }
}
