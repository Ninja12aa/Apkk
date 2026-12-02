package c0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0764m {

    /* renamed from: B, reason: collision with root package name */
    public String f6358B;

    /* renamed from: C, reason: collision with root package name */
    public String f6359C;

    /* renamed from: D, reason: collision with root package name */
    public long f6360D;

    /* renamed from: F, reason: collision with root package name */
    public final boolean f6362F;

    /* renamed from: G, reason: collision with root package name */
    public final Notification f6363G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f6364H;

    /* renamed from: I, reason: collision with root package name */
    public final ArrayList f6365I;

    /* renamed from: a, reason: collision with root package name */
    public final Context f6366a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f6370e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f6371f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f6372g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f6373h;

    /* renamed from: i, reason: collision with root package name */
    public IconCompat f6374i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f6375k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6377m;

    /* renamed from: n, reason: collision with root package name */
    public AbstractC0746E f6378n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f6379o;

    /* renamed from: p, reason: collision with root package name */
    public int f6380p;

    /* renamed from: q, reason: collision with root package name */
    public int f6381q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6382r;

    /* renamed from: s, reason: collision with root package name */
    public String f6383s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6384t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6386v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6387w;

    /* renamed from: x, reason: collision with root package name */
    public String f6388x;

    /* renamed from: y, reason: collision with root package name */
    public Bundle f6389y;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6367b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6368c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6369d = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public boolean f6376l = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f6385u = false;

    /* renamed from: z, reason: collision with root package name */
    public int f6390z = 0;

    /* renamed from: A, reason: collision with root package name */
    public int f6357A = 0;

    /* renamed from: E, reason: collision with root package name */
    public int f6361E = 0;

    public C0764m(Context context, String str) {
        Notification notification = new Notification();
        this.f6363G = notification;
        this.f6366a = context;
        this.f6358B = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f6375k = 0;
        this.f6365I = new ArrayList();
        this.f6362F = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence == null) {
            return charSequence;
        }
        if (charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    public final Notification a() {
        Notification notification;
        Bundle bundle;
        C0750I c0750i = new C0750I(this);
        C0764m c0764m = c0750i.f6294c;
        AbstractC0746E abstractC0746E = c0764m.f6378n;
        if (abstractC0746E != null) {
            abstractC0746E.b(c0750i);
        }
        int i6 = Build.VERSION.SDK_INT;
        Notification.Builder builder = c0750i.f6293b;
        if (i6 >= 26) {
            notification = builder.build();
        } else {
            Notification build = builder.build();
            int i7 = c0750i.f6296e;
            if (i7 != 0) {
                if (build.getGroup() != null && (build.flags & RecognitionOptions.UPC_A) != 0 && i7 == 2) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
                if (build.getGroup() != null && (build.flags & RecognitionOptions.UPC_A) == 0 && i7 == 1) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
            }
            notification = build;
        }
        if (abstractC0746E != null) {
            c0764m.f6378n.getClass();
        }
        if (abstractC0746E != null && (bundle = notification.extras) != null) {
            abstractC0746E.a(bundle);
        }
        return notification;
    }

    public final void c(int i6, boolean z3) {
        Notification notification = this.f6363G;
        if (z3) {
            notification.flags = i6 | notification.flags;
        } else {
            notification.flags = (~i6) & notification.flags;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat d6;
        if (bitmap == null) {
            d6 = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f6366a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            d6 = IconCompat.d(bitmap);
        }
        this.f6374i = d6;
    }

    public final void e(Uri uri) {
        Notification notification = this.f6363G;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = AbstractC0763l.a(AbstractC0763l.d(AbstractC0763l.c(AbstractC0763l.b(), 4), 5));
    }

    public final void f(AbstractC0746E abstractC0746E) {
        if (this.f6378n != abstractC0746E) {
            this.f6378n = abstractC0746E;
            if (abstractC0746E != null && abstractC0746E.f6288a != this) {
                abstractC0746E.f6288a = this;
                f(abstractC0746E);
            }
        }
    }
}
