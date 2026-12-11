package g3;

import android.content.SharedPreferences;
import java.util.Objects;

/* renamed from: g3.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1360e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f9526a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9527b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9528c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1366g0 f9530e;

    public C1360e0(C1366g0 c1366g0, String str, boolean z2) {
        Objects.requireNonNull(c1366g0);
        this.f9530e = c1366g0;
        F2.C.e(str);
        this.f9526a = str;
        this.f9527b = z2;
    }

    public final boolean a() {
        if (!this.f9528c) {
            this.f9528c = true;
            this.f9529d = this.f9530e.G().getBoolean(this.f9526a, this.f9527b);
        }
        return this.f9529d;
    }

    public final void b(boolean z2) {
        SharedPreferences.Editor edit = this.f9530e.G().edit();
        edit.putBoolean(this.f9526a, z2);
        edit.apply();
        this.f9529d = z2;
    }
}
