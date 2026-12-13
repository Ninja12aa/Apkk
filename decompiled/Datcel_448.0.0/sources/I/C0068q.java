package I;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.linn.datcel.R;
import java.util.ArrayList;

/* renamed from: I.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0068q {

    /* renamed from: B, reason: collision with root package name */
    public String f2972B;

    /* renamed from: C, reason: collision with root package name */
    public String f2973C;

    /* renamed from: D, reason: collision with root package name */
    public long f2974D;

    /* renamed from: F, reason: collision with root package name */
    public final boolean f2976F;

    /* renamed from: G, reason: collision with root package name */
    public final Notification f2977G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f2978H;

    /* renamed from: I, reason: collision with root package name */
    public final ArrayList f2979I;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2980a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f2984e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f2985f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f2986g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f2987h;

    /* renamed from: i, reason: collision with root package name */
    public IconCompat f2988i;

    /* renamed from: j, reason: collision with root package name */
    public int f2989j;

    /* renamed from: k, reason: collision with root package name */
    public int f2990k;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public J f2991n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f2992o;

    /* renamed from: p, reason: collision with root package name */
    public int f2993p;

    /* renamed from: q, reason: collision with root package name */
    public int f2994q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2995r;

    /* renamed from: s, reason: collision with root package name */
    public String f2996s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2997t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2999v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3000w;

    /* renamed from: x, reason: collision with root package name */
    public String f3001x;

    /* renamed from: y, reason: collision with root package name */
    public Bundle f3002y;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2981b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2982c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2983d = new ArrayList();
    public boolean l = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2998u = false;

    /* renamed from: z, reason: collision with root package name */
    public int f3003z = 0;

    /* renamed from: A, reason: collision with root package name */
    public int f2971A = 0;

    /* renamed from: E, reason: collision with root package name */
    public int f2975E = 0;

    public C0068q(Context context, String str) {
        Notification notification = new Notification();
        this.f2977G = notification;
        this.f2980a = context;
        this.f2972B = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f2990k = 0;
        this.f2979I = new ArrayList();
        this.f2976F = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Notification notification;
        Bundle bundle;
        H1.E e9 = new H1.E(this);
        C0068q c0068q = (C0068q) e9.f2522e;
        J j9 = c0068q.f2991n;
        if (j9 != null) {
            j9.b(e9);
        }
        int i9 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) e9.f2521d;
        if (i9 >= 26) {
            notification = builder.build();
        } else {
            Notification build = builder.build();
            int i10 = e9.f2519b;
            if (i10 != 0) {
                if (build.getGroup() != null && (build.flags & 512) != 0 && i10 == 2) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && i10 == 1) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
            }
            notification = build;
        }
        if (j9 != null) {
            c0068q.f2991n.getClass();
        }
        if (j9 != null && (bundle = notification.extras) != null) {
            j9.a(bundle);
        }
        return notification;
    }

    public final void c(int i9, boolean z8) {
        Notification notification = this.f2977G;
        if (z8) {
            notification.flags = i9 | notification.flags;
        } else {
            notification.flags = (~i9) & notification.flags;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat f9;
        if (bitmap == null) {
            f9 = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f2980a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            f9 = IconCompat.f(bitmap);
        }
        this.f2988i = f9;
    }

    public final void e(Uri uri) {
        Notification notification = this.f2977G;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = AbstractC0067p.a(AbstractC0067p.d(AbstractC0067p.c(AbstractC0067p.b(), 4), 5));
    }

    public final void f(J j9) {
        if (this.f2991n != j9) {
            this.f2991n = j9;
            if (j9 == null || j9.f2891a == this) {
                return;
            }
            j9.f2891a = this;
            f(j9);
        }
    }
}
