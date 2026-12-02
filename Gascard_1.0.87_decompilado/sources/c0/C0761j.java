package c0;

import O2.G6;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0761j extends AbstractC0746E {

    /* renamed from: e, reason: collision with root package name */
    public IconCompat f6351e;

    /* renamed from: f, reason: collision with root package name */
    public IconCompat f6352f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6353g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6354h;

    public static IconCompat f(Parcelable parcelable) {
        if (parcelable != null) {
            if (parcelable instanceof Icon) {
                return IconCompat.b((Icon) parcelable);
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.d((Bitmap) parcelable);
            }
            return null;
        }
        return null;
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        Bitmap c6;
        Notification.Builder builder = c0750i.f6293b;
        Context context = c0750i.f6292a;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.f6289b);
        IconCompat iconCompat = this.f6351e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC0760i.a(bigContentTitle, iconCompat.h(context));
            } else {
                int i6 = iconCompat.f5798a;
                if (i6 == -1) {
                    i6 = G6.c(iconCompat.f5799b);
                }
                if (i6 == 1) {
                    IconCompat iconCompat2 = this.f6351e;
                    int i7 = iconCompat2.f5798a;
                    if (i7 == -1) {
                        Object obj = iconCompat2.f5799b;
                        if (obj instanceof Bitmap) {
                            c6 = (Bitmap) obj;
                        } else {
                            c6 = null;
                        }
                    } else if (i7 == 1) {
                        c6 = (Bitmap) iconCompat2.f5799b;
                    } else if (i7 == 5) {
                        c6 = IconCompat.c((Bitmap) iconCompat2.f5799b, true);
                    } else {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(c6);
                }
            }
        }
        if (this.f6353g) {
            IconCompat iconCompat3 = this.f6352f;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                AbstractC0759h.a(bigContentTitle, iconCompat3.h(context));
            }
        }
        if (this.f6291d) {
            bigContentTitle.setSummaryText(this.f6290c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0760i.c(bigContentTitle, this.f6354h);
            AbstractC0760i.b(bigContentTitle, null);
        }
    }

    @Override // c0.AbstractC0746E
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // c0.AbstractC0746E
    public final void e(Bundle bundle) {
        IconCompat f2;
        super.e(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f6352f = f(bundle.getParcelable("android.largeIcon.big"));
            this.f6353g = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        if (parcelable != null) {
            f2 = f(parcelable);
        } else {
            f2 = f(bundle.getParcelable("android.pictureIcon"));
        }
        this.f6351e = f2;
        this.f6354h = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
