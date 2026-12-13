package I;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: I.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0065n extends J {

    /* renamed from: e, reason: collision with root package name */
    public IconCompat f2965e;

    /* renamed from: f, reason: collision with root package name */
    public IconCompat f2966f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2967g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2968h;

    public static IconCompat e(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.d((Icon) parcelable);
        }
        if (parcelable instanceof Bitmap) {
            return IconCompat.f((Bitmap) parcelable);
        }
        return null;
    }

    @Override // I.J
    public final void b(H1.E e9) {
        Bitmap e10;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) e9.f2521d).setBigContentTitle(this.f2892b);
        IconCompat iconCompat = this.f2965e;
        Context context = (Context) e9.f2520c;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC0064m.a(bigContentTitle, iconCompat.j(context));
            } else {
                int i9 = iconCompat.f8820a;
                if (i9 == -1) {
                    i9 = android.support.v4.media.session.b.t(iconCompat.f8821b);
                }
                if (i9 == 1) {
                    IconCompat iconCompat2 = this.f2965e;
                    int i10 = iconCompat2.f8820a;
                    if (i10 == -1) {
                        Object obj = iconCompat2.f8821b;
                        e10 = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i10 == 1) {
                        e10 = (Bitmap) iconCompat2.f8821b;
                    } else {
                        if (i10 != 5) {
                            throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                        }
                        e10 = IconCompat.e((Bitmap) iconCompat2.f8821b, true);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(e10);
                }
            }
        }
        if (this.f2967g) {
            IconCompat iconCompat3 = this.f2966f;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                AbstractC0063l.a(bigContentTitle, iconCompat3.j(context));
            }
        }
        if (this.f2894d) {
            bigContentTitle.setSummaryText(this.f2893c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0064m.c(bigContentTitle, this.f2968h);
            AbstractC0064m.b(bigContentTitle, null);
        }
    }

    @Override // I.J
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // I.J
    public final void d(Bundle bundle) {
        super.d(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f2966f = e(bundle.getParcelable("android.largeIcon.big"));
            this.f2967g = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        this.f2965e = parcelable != null ? e(parcelable) : e(bundle.getParcelable("android.pictureIcon"));
        this.f2968h = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
