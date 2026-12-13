package I;

import android.app.Notification;
import android.os.Build;
import u0.AbstractC1276a;
import u0.AbstractC1277b;

/* loaded from: classes.dex */
public final class x extends J {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3012e;

    public /* synthetic */ x(int i9) {
        this.f3012e = i9;
    }

    @Override // I.J
    public final void b(H1.E e9) {
        switch (this.f3012e) {
            case 0:
                ((Notification.Builder) e9.f2521d).setStyle(AbstractC0073w.a());
                break;
            default:
                int i9 = Build.VERSION.SDK_INT;
                Notification.Builder builder = (Notification.Builder) e9.f2521d;
                if (i9 < 34) {
                    AbstractC1276a.d(builder, AbstractC1276a.b(AbstractC1276a.a(), null, null));
                    break;
                } else {
                    AbstractC1276a.d(builder, AbstractC1276a.b(AbstractC1277b.a(AbstractC1276a.a(), null, 0, null, Boolean.FALSE), null, null));
                    break;
                }
        }
    }

    @Override // I.J
    public String c() {
        switch (this.f3012e) {
            case 0:
                return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
            default:
                return super.c();
        }
    }
}
