package E2;

import B.C0009c0;
import java.util.Arrays;

/* renamed from: E2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120a {

    /* renamed from: a, reason: collision with root package name */
    public final int f1321a;

    /* renamed from: b, reason: collision with root package name */
    public final C0009c0 f1322b;

    /* renamed from: c, reason: collision with root package name */
    public final D2.b f1323c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1324d;

    public C0120a(C0009c0 c0009c0, D2.b bVar, String str) {
        this.f1322b = c0009c0;
        this.f1323c = bVar;
        this.f1324d = str;
        this.f1321a = Arrays.hashCode(new Object[]{c0009c0, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0120a)) {
            return false;
        }
        C0120a c0120a = (C0120a) obj;
        return F2.C.l(this.f1322b, c0120a.f1322b) && F2.C.l(this.f1323c, c0120a.f1323c) && F2.C.l(this.f1324d, c0120a.f1324d);
    }

    public final int hashCode() {
        return this.f1321a;
    }
}
