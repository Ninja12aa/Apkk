package androidx.work;

import android.app.Notification;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final int f4981a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4982b;

    /* renamed from: c, reason: collision with root package name */
    private final Notification f4983c;

    public f(int i6, Notification notification, int i7) {
        this.f4981a = i6;
        this.f4983c = notification;
        this.f4982b = i7;
    }

    public int a() {
        return this.f4982b;
    }

    public Notification b() {
        return this.f4983c;
    }

    public int c() {
        return this.f4981a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f4981a != fVar.f4981a || this.f4982b != fVar.f4982b) {
            return false;
        }
        return this.f4983c.equals(fVar.f4983c);
    }

    public int hashCode() {
        return (((this.f4981a * 31) + this.f4982b) * 31) + this.f4983c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f4981a + ", mForegroundServiceType=" + this.f4982b + ", mNotification=" + this.f4983c + '}';
    }
}
