package c0;

import O2.AbstractC0202e7;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import io.sentry.protocol.User;
import j0.AbstractC1353a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0745D extends AbstractC0746E {

    /* renamed from: h, reason: collision with root package name */
    public boolean f6284h;
    public IconCompat j;

    /* renamed from: k, reason: collision with root package name */
    public IconCompat f6286k;

    /* renamed from: l, reason: collision with root package name */
    public IconCompat f6287l;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f6281e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f6282f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public int f6283g = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6285i = true;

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
    public final void a(Bundle bundle) {
        Context context;
        super.a(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.f6281e;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    C0744C c0744c = (C0744C) arrayList.get(i6);
                    if (c0744c.f6278a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("length", c0744c.f6278a);
                        bundle2.putInt(User.JsonKeys.ID, c0744c.f6279b);
                        bundle2.putInt("colorInt", c0744c.f6280c);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.f6282f;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    C0743B c0743b = (C0743B) arrayList3.get(i7);
                    if (c0743b.f6275a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("position", c0743b.f6275a);
                        bundle3.putInt(User.JsonKeys.ID, c0743b.f6276b);
                        bundle3.putInt("colorInt", c0743b.f6277c);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.f6283g);
            bundle.putBoolean("android.progressIndeterminate", this.f6284h);
            bundle.putInt("android.progressMax", g());
            bundle.putBoolean("android.styledByProgress", this.f6285i);
            C0764m c0764m = this.f6288a;
            if (c0764m != null) {
                context = c0764m.f6366a;
            } else {
                context = null;
            }
            if (context != null) {
                IconCompat iconCompat = this.j;
                if (iconCompat != null) {
                    bundle.putParcelable("android.progressTrackerIcon", iconCompat.h(context));
                } else {
                    bundle.remove("android.progressTrackerIcon");
                }
                IconCompat iconCompat2 = this.f6286k;
                if (iconCompat2 != null) {
                    bundle.putParcelable("android.progressStartIcon", iconCompat2.h(context));
                } else {
                    bundle.remove("android.progressStartIcon");
                }
                IconCompat iconCompat3 = this.f6287l;
                if (iconCompat3 != null) {
                    bundle.putParcelable("android.progressEndIcon", iconCompat3.h(context));
                } else {
                    bundle.remove("android.progressEndIcon");
                }
            }
        }
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        Icon icon;
        Icon icon2;
        Notification.Builder builder = c0750i.f6293b;
        if (Build.VERSION.SDK_INT >= 36) {
            Context context = c0750i.f6292a;
            Notification.ProgressStyle progressStyle = new Notification.ProgressStyle();
            AbstractC0742A.h(progressStyle, this.f6285i);
            AbstractC0742A.a(progressStyle, this.f6283g);
            AbstractC0742A.c(progressStyle, this.f6284h);
            IconCompat iconCompat = this.f6286k;
            Icon icon3 = null;
            if (iconCompat != null) {
                icon = iconCompat.h(context);
            } else {
                icon = null;
            }
            AbstractC0742A.f(progressStyle, icon);
            IconCompat iconCompat2 = this.f6287l;
            if (iconCompat2 != null) {
                icon2 = iconCompat2.h(context);
            } else {
                icon2 = null;
            }
            AbstractC0742A.b(progressStyle, icon2);
            IconCompat iconCompat3 = this.j;
            if (iconCompat3 != null) {
                icon3 = iconCompat3.h(context);
            }
            AbstractC0742A.g(progressStyle, icon3);
            AbstractC0742A.d(progressStyle, this.f6282f);
            AbstractC0742A.e(progressStyle, this.f6281e);
            builder.setStyle(progressStyle);
            return;
        }
        int g6 = g();
        builder.setProgress(g6, Math.min(this.f6283g, g6), this.f6284h);
    }

    @Override // c0.AbstractC0746E
    public final String d() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, c0.C] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, c0.B] */
    @Override // c0.AbstractC0746E
    public final void e(Bundle bundle) {
        ArrayList parcelableArrayList;
        ArrayList parcelableArrayList2;
        super.e(bundle);
        if (Build.VERSION.SDK_INT >= 34) {
            parcelableArrayList = AbstractC1353a.e("android.progressSegments", bundle);
        } else {
            parcelableArrayList = bundle.getParcelableArrayList("android.progressSegments");
        }
        ArrayList arrayList = new ArrayList();
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            for (int i6 = 0; i6 < parcelableArrayList.size(); i6++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i6);
                int i7 = bundle2.getInt("length");
                if (i7 > 0) {
                    int i8 = bundle2.getInt(User.JsonKeys.ID);
                    int i9 = bundle2.getInt("colorInt", 0);
                    ?? obj = new Object();
                    obj.f6278a = i7;
                    obj.f6279b = i8;
                    obj.f6280c = i9;
                    arrayList.add(obj);
                }
            }
        }
        this.f6281e = arrayList;
        this.f6283g = bundle.getInt("android.progress", 0);
        this.f6284h = bundle.getBoolean("android.progressIndeterminate", false);
        this.f6285i = bundle.getBoolean("android.styledByProgress", true);
        if (Build.VERSION.SDK_INT >= 34) {
            parcelableArrayList2 = AbstractC1353a.e("android.progressPoints", bundle);
        } else {
            parcelableArrayList2 = bundle.getParcelableArrayList("android.progressPoints");
        }
        ArrayList arrayList2 = new ArrayList();
        if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
            for (int i10 = 0; i10 < parcelableArrayList2.size(); i10++) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i10);
                int i11 = bundle3.getInt("position");
                if (i11 >= 0) {
                    int i12 = bundle3.getInt(User.JsonKeys.ID);
                    int i13 = bundle3.getInt("colorInt", 0);
                    ?? obj2 = new Object();
                    obj2.f6275a = i11;
                    obj2.f6276b = i12;
                    obj2.f6277c = i13;
                    arrayList2.add(obj2);
                }
            }
        }
        this.f6282f = arrayList2;
        this.j = f((Parcelable) AbstractC0202e7.a(bundle, "android.progressTrackerIcon", Icon.class));
        this.f6286k = f((Parcelable) AbstractC0202e7.a(bundle, "android.progressStartIcon", Icon.class));
        this.f6287l = f((Parcelable) AbstractC0202e7.a(bundle, "android.progressEndIcon", Icon.class));
    }

    public final int g() {
        ArrayList arrayList = this.f6281e;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                int i9 = ((C0744C) arrayList.get(i8)).f6278a;
                if (i9 > 0) {
                    try {
                        i7 = Math.addExact(i7, i9);
                        i6++;
                    } catch (ArithmeticException unused) {
                        return 100;
                    }
                }
            }
            if (i6 != 0) {
                return i7;
            }
        }
        return 100;
    }
}
