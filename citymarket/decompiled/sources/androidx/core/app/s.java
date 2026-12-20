package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class s {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Bundle f2656a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f2657b;

        /* renamed from: c, reason: collision with root package name */
        private final w0[] f2658c;

        /* renamed from: d, reason: collision with root package name */
        private final w0[] f2659d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2660e;

        /* renamed from: f, reason: collision with root package name */
        boolean f2661f;

        /* renamed from: g, reason: collision with root package name */
        private final int f2662g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f2663h;

        /* renamed from: i, reason: collision with root package name */
        public int f2664i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f2665j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f2666k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f2667l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.c(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f2666k;
        }

        public boolean b() {
            return this.f2660e;
        }

        public Bundle c() {
            return this.f2656a;
        }

        public IconCompat d() {
            int i10;
            if (this.f2657b == null && (i10 = this.f2664i) != 0) {
                this.f2657b = IconCompat.c(null, "", i10);
            }
            return this.f2657b;
        }

        public w0[] e() {
            return this.f2658c;
        }

        public int f() {
            return this.f2662g;
        }

        public boolean g() {
            return this.f2661f;
        }

        public CharSequence h() {
            return this.f2665j;
        }

        public boolean i() {
            return this.f2667l;
        }

        public boolean j() {
            return this.f2663h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, w0[] w0VarArr, w0[] w0VarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f2661f = true;
            this.f2657b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f2664i = iconCompat.e();
            }
            this.f2665j = e.e(charSequence);
            this.f2666k = pendingIntent;
            this.f2656a = bundle == null ? new Bundle() : bundle;
            this.f2658c = w0VarArr;
            this.f2659d = w0VarArr2;
            this.f2660e = z10;
            this.f2662g = i10;
            this.f2661f = z11;
            this.f2663h = z12;
            this.f2667l = z13;
        }
    }

    public static class b extends h {

        /* renamed from: e, reason: collision with root package name */
        private IconCompat f2668e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f2669f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2670g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f2671h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2672i;

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* renamed from: androidx.core.app.s$b$b, reason: collision with other inner class name */
        private static class C0026b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        private static class c {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.s.h
        public void b(r rVar) {
            int i10 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(rVar.a()).setBigContentTitle(this.f2702b);
            IconCompat iconCompat = this.f2668e;
            if (iconCompat != null) {
                if (i10 >= 31) {
                    c.a(bigContentTitle, this.f2668e.m(rVar instanceof p0 ? ((p0) rVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f2668e.d());
                }
            }
            if (this.f2670g) {
                IconCompat iconCompat2 = this.f2669f;
                if (iconCompat2 != null) {
                    if (i10 >= 23) {
                        C0026b.a(bigContentTitle, this.f2669f.m(rVar instanceof p0 ? ((p0) rVar).f() : null));
                    } else if (iconCompat2.g() == 1) {
                        a.a(bigContentTitle, this.f2669f.d());
                    }
                }
                a.a(bigContentTitle, null);
            }
            if (this.f2704d) {
                a.b(bigContentTitle, this.f2703c);
            }
            if (i10 >= 31) {
                c.c(bigContentTitle, this.f2672i);
                c.b(bigContentTitle, this.f2671h);
            }
        }

        @Override // androidx.core.app.s.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f2669f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f2670g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f2668e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }

        public b j(CharSequence charSequence) {
            this.f2703c = e.e(charSequence);
            this.f2704d = true;
            return this;
        }
    }

    public static class c extends h {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f2673e;

        @Override // androidx.core.app.s.h
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.s.h
        public void b(r rVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(rVar.a()).setBigContentTitle(this.f2702b).bigText(this.f2673e);
            if (this.f2704d) {
                bigText.setSummaryText(this.f2703c);
            }
        }

        @Override // androidx.core.app.s.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f2673e = e.e(charSequence);
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Icon T;
        public ArrayList U;

        /* renamed from: a, reason: collision with root package name */
        public Context f2674a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f2675b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList f2676c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f2677d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f2678e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f2679f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f2680g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f2681h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f2682i;

        /* renamed from: j, reason: collision with root package name */
        Bitmap f2683j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f2684k;

        /* renamed from: l, reason: collision with root package name */
        int f2685l;

        /* renamed from: m, reason: collision with root package name */
        int f2686m;

        /* renamed from: n, reason: collision with root package name */
        boolean f2687n;

        /* renamed from: o, reason: collision with root package name */
        boolean f2688o;

        /* renamed from: p, reason: collision with root package name */
        h f2689p;

        /* renamed from: q, reason: collision with root package name */
        CharSequence f2690q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f2691r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence[] f2692s;

        /* renamed from: t, reason: collision with root package name */
        int f2693t;

        /* renamed from: u, reason: collision with root package name */
        int f2694u;

        /* renamed from: v, reason: collision with root package name */
        boolean f2695v;

        /* renamed from: w, reason: collision with root package name */
        String f2696w;

        /* renamed from: x, reason: collision with root package name */
        boolean f2697x;

        /* renamed from: y, reason: collision with root package name */
        String f2698y;

        /* renamed from: z, reason: collision with root package name */
        boolean f2699z;

        public e(Context context) {
            this(context, null);
        }

        protected static CharSequence e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap f(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f2674a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(w.b.f35311b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(w.b.f35310a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }

        private void p(int i10, boolean z10) {
            Notification notification;
            int i11;
            if (z10) {
                notification = this.R;
                i11 = i10 | notification.flags;
            } else {
                notification = this.R;
                i11 = (~i10) & notification.flags;
            }
            notification.flags = i11;
        }

        public e A(int i10, int i11, boolean z10) {
            this.f2693t = i10;
            this.f2694u = i11;
            this.f2695v = z10;
            return this;
        }

        public e B(boolean z10) {
            this.f2687n = z10;
            return this;
        }

        public e C(int i10) {
            this.R.icon = i10;
            return this;
        }

        public e D(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        public e E(h hVar) {
            if (this.f2689p != hVar) {
                this.f2689p = hVar;
                if (hVar != null) {
                    hVar.g(this);
                }
            }
            return this;
        }

        public e F(CharSequence charSequence) {
            this.R.tickerText = e(charSequence);
            return this;
        }

        public e G(long j10) {
            this.N = j10;
            return this;
        }

        public e H(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        public e I(int i10) {
            this.F = i10;
            return this;
        }

        public e J(long j10) {
            this.R.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f2675b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new p0(this).c();
        }

        public e c(f fVar) {
            fVar.a(this);
            return this;
        }

        public Bundle d() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e g(boolean z10) {
            p(16, z10);
            return this;
        }

        public e h(String str) {
            this.K = str;
            return this;
        }

        public e i(int i10) {
            this.E = i10;
            return this;
        }

        public e j(RemoteViews remoteViews) {
            this.R.contentView = remoteViews;
            return this;
        }

        public e k(PendingIntent pendingIntent) {
            this.f2680g = pendingIntent;
            return this;
        }

        public e l(CharSequence charSequence) {
            this.f2679f = e(charSequence);
            return this;
        }

        public e m(CharSequence charSequence) {
            this.f2678e = e(charSequence);
            return this;
        }

        public e n(int i10) {
            Notification notification = this.R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e o(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public e q(String str) {
            this.f2696w = str;
            return this;
        }

        public e r(int i10) {
            this.O = i10;
            return this;
        }

        public e s(boolean z10) {
            this.f2697x = z10;
            return this;
        }

        public e t(Bitmap bitmap) {
            this.f2683j = f(bitmap);
            return this;
        }

        public e u(int i10, int i11, int i12) {
            Notification notification = this.R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e v(boolean z10) {
            this.f2699z = z10;
            return this;
        }

        public e w(int i10) {
            this.f2685l = i10;
            return this;
        }

        public e x(boolean z10) {
            p(2, z10);
            return this;
        }

        public e y(boolean z10) {
            p(8, z10);
            return this;
        }

        public e z(int i10) {
            this.f2686m = i10;
            return this;
        }

        public e(Context context, String str) {
            this.f2675b = new ArrayList();
            this.f2676c = new ArrayList();
            this.f2677d = new ArrayList();
            this.f2687n = true;
            this.f2699z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f2674a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f2686m = 0;
            this.U = new ArrayList();
            this.Q = true;
        }
    }

    public interface f {
        e a(e eVar);
    }

    public static class g extends h {

        /* renamed from: e, reason: collision with root package name */
        private ArrayList f2700e = new ArrayList();

        @Override // androidx.core.app.s.h
        public void b(r rVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(rVar.a()).setBigContentTitle(this.f2702b);
            if (this.f2704d) {
                bigContentTitle.setSummaryText(this.f2703c);
            }
            Iterator it = this.f2700e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine((CharSequence) it.next());
            }
        }

        @Override // androidx.core.app.s.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public g h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f2700e.add(e.e(charSequence));
            }
            return this;
        }

        public g i(CharSequence charSequence) {
            this.f2702b = e.e(charSequence);
            return this;
        }
    }

    public static abstract class h {

        /* renamed from: a, reason: collision with root package name */
        protected e f2701a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f2702b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f2703c;

        /* renamed from: d, reason: collision with root package name */
        boolean f2704d = false;

        public void a(Bundle bundle) {
            if (this.f2704d) {
                bundle.putCharSequence("android.summaryText", this.f2703c);
            }
            CharSequence charSequence = this.f2702b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c10 = c();
            if (c10 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c10);
            }
        }

        public abstract void b(r rVar);

        protected abstract String c();

        public RemoteViews d(r rVar) {
            return null;
        }

        public RemoteViews e(r rVar) {
            return null;
        }

        public RemoteViews f(r rVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f2701a != eVar) {
                this.f2701a = eVar;
                if (eVar != null) {
                    eVar.E(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static boolean b(Notification notification) {
        return (notification.flags & 512) != 0;
    }
}
