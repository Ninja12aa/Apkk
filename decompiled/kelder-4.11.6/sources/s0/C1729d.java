package s0;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: s0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1729d {

    /* renamed from: a, reason: collision with root package name */
    public final C1730e f11712a;

    static {
        new LocaleList(new Locale[0]);
    }

    public C1729d(C1730e c1730e) {
        this.f11712a = c1730e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1729d) {
            return this.f11712a.equals(((C1729d) obj).f11712a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11712a.f11713a.hashCode();
    }

    public final String toString() {
        return this.f11712a.f11713a.toString();
    }
}
