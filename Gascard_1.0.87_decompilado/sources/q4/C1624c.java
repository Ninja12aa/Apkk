package q4;

import B.C0036y;
import java.util.Arrays;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1624c {

    /* renamed from: a, reason: collision with root package name */
    public final C0036y f12480a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12481b;

    public /* synthetic */ C1624c(C0036y c0036y, float f2) {
        this.f12480a = c0036y;
        this.f12481b = f2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1624c)) {
            return false;
        }
        C1624c c1624c = (C1624c) obj;
        if (v.k(this.f12480a, c1624c.f12480a) && this.f12481b == c1624c.f12481b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12480a, Float.valueOf(this.f12481b)});
    }
}
