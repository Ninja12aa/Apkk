package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f16085c;

    public e(int i10, @NonNull Notification notification) {
        this(i10, notification, 0);
    }

    public e(int i10, @NonNull Notification notification, int i11) {
        this.f16083a = i10;
        this.f16085c = notification;
        this.f16084b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f16083a == eVar.f16083a && this.f16084b == eVar.f16084b) {
            return this.f16085c.equals(eVar.f16085c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16085c.hashCode() + (((this.f16083a * 31) + this.f16084b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f16083a + ", mForegroundServiceType=" + this.f16084b + ", mNotification=" + this.f16085c + '}';
    }
}
