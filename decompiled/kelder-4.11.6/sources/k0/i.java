package k0;

import C0.C0058o;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class i extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public IconCompat f10412T;

    /* renamed from: U, reason: collision with root package name */
    public IconCompat f10413U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f10414V;

    @Override // K3.e
    public final void q(C0058o c0058o) {
        Bitmap a3;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) c0058o.f701T).setBigContentTitle(null);
        IconCompat iconCompat = this.f10412T;
        Context context = (Context) c0058o.f700S;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                h.a(bigContentTitle, iconCompat.f(context));
            } else if (iconCompat.d() == 1) {
                IconCompat iconCompat2 = this.f10412T;
                int i5 = iconCompat2.f5607a;
                if (i5 == -1) {
                    Object obj = iconCompat2.f5608b;
                    a3 = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i5 == 1) {
                    a3 = (Bitmap) iconCompat2.f5608b;
                } else {
                    if (i5 != 5) {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    a3 = IconCompat.a((Bitmap) iconCompat2.f5608b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(a3);
            }
        }
        if (this.f10414V) {
            IconCompat iconCompat3 = this.f10413U;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.f(context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            h.c(bigContentTitle, false);
            h.b(bigContentTitle, null);
        }
    }

    @Override // K3.e
    public final String u() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
