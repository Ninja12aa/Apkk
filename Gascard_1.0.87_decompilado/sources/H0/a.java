package H0;

import android.app.Notification;
import c0.AbstractC0746E;
import c0.C0750I;
import c0.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC0746E {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1383e;

    public /* synthetic */ a(int i6) {
        this.f1383e = i6;
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        switch (this.f1383e) {
            case 0:
                c0750i.f6293b.setStyle(new Notification.MediaStyle());
                return;
            default:
                c0750i.f6293b.setStyle(s.a());
                return;
        }
    }

    @Override // c0.AbstractC0746E
    public String d() {
        switch (this.f1383e) {
            case 1:
                return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
            default:
                return super.d();
        }
    }
}
