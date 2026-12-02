package j0;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1355c {

    /* renamed from: a, reason: collision with root package name */
    public final C1356d f11352a;

    static {
        new LocaleList(new Locale[0]);
    }

    public C1355c(C1356d c1356d) {
        this.f11352a = c1356d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1355c) {
            if (this.f11352a.equals(((C1355c) obj).f11352a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11352a.f11353a.hashCode();
    }

    public final String toString() {
        return this.f11352a.f11353a.toString();
    }
}
