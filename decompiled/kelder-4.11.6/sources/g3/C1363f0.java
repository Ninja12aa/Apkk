package g3;

import android.content.SharedPreferences;
import java.util.Objects;

/* renamed from: g3.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1363f0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f9541a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9542b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9543c;

    /* renamed from: d, reason: collision with root package name */
    public long f9544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1366g0 f9545e;

    public C1363f0(C1366g0 c1366g0, String str, long j) {
        Objects.requireNonNull(c1366g0);
        this.f9545e = c1366g0;
        F2.C.e(str);
        this.f9541a = str;
        this.f9542b = j;
    }

    public final long a() {
        if (!this.f9543c) {
            this.f9543c = true;
            this.f9544d = this.f9545e.G().getLong(this.f9541a, this.f9542b);
        }
        return this.f9544d;
    }

    public final void b(long j) {
        SharedPreferences.Editor edit = this.f9545e.G().edit();
        edit.putLong(this.f9541a, j);
        edit.apply();
        this.f9544d = j;
    }
}
