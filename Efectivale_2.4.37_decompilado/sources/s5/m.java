package s5;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m extends c implements KProperty {

    /* renamed from: k, reason: collision with root package name */
    private final boolean f14607k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, r8);
        boolean z6;
        if ((i6 & 1) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f14607k = (i6 & 2) == 2;
    }

    @Override // s5.c
    public KCallable c() {
        if (this.f14607k) {
            return this;
        }
        return super.c();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (g().equals(mVar.g()) && f().equals(mVar.f()) && h().equals(mVar.h()) && h.a(e(), mVar.e())) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof KProperty)) {
            return false;
        }
        return obj.equals(c());
    }

    public int hashCode() {
        return (((g().hashCode() * 31) + f().hashCode()) * 31) + h().hashCode();
    }

    public String toString() {
        KCallable c7 = c();
        if (c7 != this) {
            return c7.toString();
        }
        return "property " + f() + " (Kotlin reflection is not available)";
    }
}
