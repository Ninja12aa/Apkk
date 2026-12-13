package m3;

import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import l5.g;

/* renamed from: m3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0990d implements e {

    /* renamed from: c, reason: collision with root package name */
    public static final C0990d f14252c;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14253a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14254b;

    static {
        g gVar = new g(3);
        gVar.f14178b = Boolean.FALSE;
        f14252c = new C0990d(gVar);
    }

    public C0990d(g gVar) {
        this.f14253a = ((Boolean) gVar.f14178b).booleanValue();
        this.f14254b = (String) gVar.f14179c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0990d)) {
            return false;
        }
        C0990d c0990d = (C0990d) obj;
        c0990d.getClass();
        return D.j(null, null) && this.f14253a == c0990d.f14253a && D.j(this.f14254b, c0990d.f14254b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f14253a), this.f14254b});
    }
}
