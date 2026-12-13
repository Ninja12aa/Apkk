package M5;

import android.app.Activity;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f4381a;

    /* renamed from: b, reason: collision with root package name */
    public final Z4.d f4382b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4383c;

    public a(Z4.d dVar, Activity activity, Object obj) {
        this.f4381a = activity;
        this.f4382b = dVar;
        this.f4383c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.f4383c.equals(this.f4383c) && aVar.f4382b == this.f4382b && aVar.f4381a == this.f4381a;
    }

    public final int hashCode() {
        return this.f4383c.hashCode();
    }
}
