package I;

import a.AbstractC0345a;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class I extends J {

    /* renamed from: h, reason: collision with root package name */
    public boolean f2887h;

    /* renamed from: j, reason: collision with root package name */
    public IconCompat f2889j;

    /* renamed from: k, reason: collision with root package name */
    public IconCompat f2890k;
    public IconCompat l;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f2884e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f2885f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public int f2886g = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2888i = true;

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
    public final void a(Bundle bundle) {
        super.a(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.f2884e;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    H h9 = (H) arrayList.get(i9);
                    if (h9.f2881a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("length", h9.f2881a);
                        bundle2.putInt("id", h9.f2882b);
                        bundle2.putInt("colorInt", h9.f2883c);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.f2885f;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                    G g2 = (G) arrayList3.get(i10);
                    if (g2.f2878a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("position", g2.f2878a);
                        bundle3.putInt("id", g2.f2879b);
                        bundle3.putInt("colorInt", g2.f2880c);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.f2886g);
            bundle.putBoolean("android.progressIndeterminate", this.f2887h);
            bundle.putInt("android.progressMax", f());
            bundle.putBoolean("android.styledByProgress", this.f2888i);
            C0068q c0068q = this.f2891a;
            Context context = c0068q != null ? c0068q.f2980a : null;
            if (context != null) {
                IconCompat iconCompat = this.f2889j;
                if (iconCompat != null) {
                    bundle.putParcelable("android.progressTrackerIcon", iconCompat.j(context));
                } else {
                    bundle.remove("android.progressTrackerIcon");
                }
                IconCompat iconCompat2 = this.f2890k;
                if (iconCompat2 != null) {
                    bundle.putParcelable("android.progressStartIcon", iconCompat2.j(context));
                } else {
                    bundle.remove("android.progressStartIcon");
                }
                IconCompat iconCompat3 = this.l;
                if (iconCompat3 != null) {
                    bundle.putParcelable("android.progressEndIcon", iconCompat3.j(context));
                } else {
                    bundle.remove("android.progressEndIcon");
                }
            }
        }
    }

    @Override // I.J
    public final void b(H1.E e9) {
        Notification.Builder builder = (Notification.Builder) e9.f2521d;
        if (Build.VERSION.SDK_INT < 36) {
            int f9 = f();
            builder.setProgress(f9, Math.min(this.f2886g, f9), this.f2887h);
            return;
        }
        Notification.ProgressStyle progressStyle = new Notification.ProgressStyle();
        F.h(progressStyle, this.f2888i);
        F.a(progressStyle, this.f2886g);
        F.c(progressStyle, this.f2887h);
        IconCompat iconCompat = this.f2890k;
        Context context = (Context) e9.f2520c;
        F.f(progressStyle, iconCompat != null ? iconCompat.j(context) : null);
        IconCompat iconCompat2 = this.l;
        F.b(progressStyle, iconCompat2 != null ? iconCompat2.j(context) : null);
        IconCompat iconCompat3 = this.f2889j;
        F.g(progressStyle, iconCompat3 != null ? iconCompat3.j(context) : null);
        F.d(progressStyle, this.f2885f);
        F.e(progressStyle, this.f2884e);
        builder.setStyle(progressStyle);
    }

    @Override // I.J
    public final String c() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }

    @Override // I.J
    public final void d(Bundle bundle) {
        super.d(bundle);
        ArrayList c3 = Build.VERSION.SDK_INT >= 34 ? Q.a.c("android.progressSegments", bundle) : bundle.getParcelableArrayList("android.progressSegments");
        ArrayList arrayList = new ArrayList();
        if (c3 != null && !c3.isEmpty()) {
            for (int i9 = 0; i9 < c3.size(); i9++) {
                Bundle bundle2 = (Bundle) c3.get(i9);
                int i10 = bundle2.getInt("length");
                if (i10 > 0) {
                    int i11 = bundle2.getInt("id");
                    int i12 = bundle2.getInt("colorInt", 0);
                    H h9 = new H();
                    h9.f2881a = i10;
                    h9.f2882b = i11;
                    h9.f2883c = i12;
                    arrayList.add(h9);
                }
            }
        }
        this.f2884e = arrayList;
        this.f2886g = bundle.getInt("android.progress", 0);
        this.f2887h = bundle.getBoolean("android.progressIndeterminate", false);
        this.f2888i = bundle.getBoolean("android.styledByProgress", true);
        ArrayList c9 = Build.VERSION.SDK_INT >= 34 ? Q.a.c("android.progressPoints", bundle) : bundle.getParcelableArrayList("android.progressPoints");
        ArrayList arrayList2 = new ArrayList();
        if (c9 != null && !c9.isEmpty()) {
            for (int i13 = 0; i13 < c9.size(); i13++) {
                Bundle bundle3 = (Bundle) c9.get(i13);
                int i14 = bundle3.getInt("position");
                if (i14 >= 0) {
                    int i15 = bundle3.getInt("id");
                    int i16 = bundle3.getInt("colorInt", 0);
                    G g2 = new G();
                    g2.f2878a = i14;
                    g2.f2879b = i15;
                    g2.f2880c = i16;
                    arrayList2.add(g2);
                }
            }
        }
        this.f2885f = arrayList2;
        this.f2889j = e((Parcelable) AbstractC0345a.k(bundle, "android.progressTrackerIcon", Icon.class));
        this.f2890k = e((Parcelable) AbstractC0345a.k(bundle, "android.progressStartIcon", Icon.class));
        this.l = e((Parcelable) AbstractC0345a.k(bundle, "android.progressEndIcon", Icon.class));
    }

    public final int f() {
        ArrayList arrayList = this.f2884e;
        if (arrayList == null || arrayList.isEmpty()) {
            return 100;
        }
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int i12 = ((H) arrayList.get(i11)).f2881a;
            if (i12 > 0) {
                try {
                    i10 = Math.addExact(i10, i12);
                    i9++;
                } catch (ArithmeticException unused) {
                    return 100;
                }
            }
        }
        if (i9 == 0) {
            return 100;
        }
        return i10;
    }
}
