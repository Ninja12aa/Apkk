package androidx.work;

import android.app.Notification;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final int f5035a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5036b;

    /* renamed from: c, reason: collision with root package name */
    private final Notification f5037c;

    public g(int i10, Notification notification) {
        this(i10, notification, 0);
    }

    public int a() {
        return this.f5036b;
    }

    public Notification b() {
        return this.f5037c;
    }

    public int c() {
        return this.f5035a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f5035a == gVar.f5035a && this.f5036b == gVar.f5036b) {
            return this.f5037c.equals(gVar.f5037c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f5035a * 31) + this.f5036b) * 31) + this.f5037c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f5035a + ", mForegroundServiceType=" + this.f5036b + ", mNotification=" + this.f5037c + '}';
    }

    public g(int i10, Notification notification, int i11) {
        this.f5035a = i10;
        this.f5037c = notification;
        this.f5036b = i11;
    }
}
