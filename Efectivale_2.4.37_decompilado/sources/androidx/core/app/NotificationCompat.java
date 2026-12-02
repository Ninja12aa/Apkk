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
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class NotificationCompat {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class Action {

        /* renamed from: a, reason: collision with root package name */
        final Bundle f2561a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f2562b;

        /* renamed from: c, reason: collision with root package name */
        private final RemoteInput[] f2563c;

        /* renamed from: d, reason: collision with root package name */
        private final RemoteInput[] f2564d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2565e;

        /* renamed from: f, reason: collision with root package name */
        boolean f2566f;

        /* renamed from: g, reason: collision with root package name */
        private final int f2567g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f2568h;

        /* renamed from: i, reason: collision with root package name */
        public int f2569i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f2570j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f2571k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f2572l;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface Extender {
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface SemanticAction {
        }

        public Action(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i6 != 0 ? IconCompat.c(null, "", i6) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f2571k;
        }

        public boolean b() {
            return this.f2565e;
        }

        public Bundle c() {
            return this.f2561a;
        }

        public IconCompat d() {
            int i6;
            if (this.f2562b == null && (i6 = this.f2569i) != 0) {
                this.f2562b = IconCompat.c(null, "", i6);
            }
            return this.f2562b;
        }

        public RemoteInput[] e() {
            return this.f2563c;
        }

        public int f() {
            return this.f2567g;
        }

        public boolean g() {
            return this.f2566f;
        }

        public CharSequence h() {
            return this.f2570j;
        }

        public boolean i() {
            return this.f2572l;
        }

        public boolean j() {
            return this.f2568h;
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z6, int i6, boolean z7, boolean z8, boolean z9) {
            this.f2566f = true;
            this.f2562b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f2569i = iconCompat.e();
            }
            this.f2570j = d.e(charSequence);
            this.f2571k = pendingIntent;
            this.f2561a = bundle == null ? new Bundle() : bundle;
            this.f2563c = remoteInputArr;
            this.f2564d = remoteInputArr2;
            this.f2565e = z6;
            this.f2567g = i6;
            this.f2566f = z7;
            this.f2568h = z8;
            this.f2572l = z9;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface BadgeIconType {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Extender {
        d a(d dVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface GroupAlertBehavior {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface NotificationVisibility {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ServiceNotificationBehavior {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface StreamType {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends f {

        /* renamed from: e, reason: collision with root package name */
        private IconCompat f2573e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f2574f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2575g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f2576h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2577i;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.core.app.NotificationCompat$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0020a {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        private static class b {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        private static class c {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            @RequiresApi
            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z6) {
                bigPictureStyle.showBigPictureWhenCollapsed(z6);
            }
        }

        @Override // androidx.core.app.NotificationCompat.f
        public void b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Context context;
            int i6 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(notificationBuilderWithBuilderAccessor.a()).setBigContentTitle(this.f2607b);
            IconCompat iconCompat = this.f2573e;
            Context context2 = null;
            if (iconCompat != null) {
                if (i6 >= 31) {
                    if (notificationBuilderWithBuilderAccessor instanceof k) {
                        context = ((k) notificationBuilderWithBuilderAccessor).f();
                    } else {
                        context = null;
                    }
                    c.a(bigContentTitle, this.f2573e.m(context));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f2573e.d());
                }
            }
            if (this.f2575g) {
                if (this.f2574f == null) {
                    C0020a.a(bigContentTitle, null);
                } else {
                    if (notificationBuilderWithBuilderAccessor instanceof k) {
                        context2 = ((k) notificationBuilderWithBuilderAccessor).f();
                    }
                    b.a(bigContentTitle, this.f2574f.m(context2));
                }
            }
            if (this.f2609d) {
                C0020a.b(bigContentTitle, this.f2608c);
            }
            if (i6 >= 31) {
                c.c(bigContentTitle, this.f2577i);
                c.b(bigContentTitle, this.f2576h);
            }
        }

        @Override // androidx.core.app.NotificationCompat.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public a h(Bitmap bitmap) {
            IconCompat b7;
            if (bitmap == null) {
                b7 = null;
            } else {
                b7 = IconCompat.b(bitmap);
            }
            this.f2574f = b7;
            this.f2575g = true;
            return this;
        }

        public a i(Bitmap bitmap) {
            IconCompat b7;
            if (bitmap == null) {
                b7 = null;
            } else {
                b7 = IconCompat.b(bitmap);
            }
            this.f2573e = b7;
            return this;
        }

        public a j(CharSequence charSequence) {
            this.f2608c = d.e(charSequence);
            this.f2609d = true;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends f {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f2578e;

        @Override // androidx.core.app.NotificationCompat.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.NotificationCompat.f
        public void b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.a()).setBigContentTitle(this.f2607b).bigText(this.f2578e);
            if (this.f2609d) {
                bigText.setSummaryText(this.f2608c);
            }
        }

        @Override // androidx.core.app.NotificationCompat.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public b h(CharSequence charSequence) {
            this.f2578e = d.e(charSequence);
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {
        public static Notification.BubbleMetadata a(c cVar) {
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e extends f {

        /* renamed from: e, reason: collision with root package name */
        private ArrayList f2605e = new ArrayList();

        @Override // androidx.core.app.NotificationCompat.f
        public void b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(notificationBuilderWithBuilderAccessor.a()).setBigContentTitle(this.f2607b);
            if (this.f2609d) {
                bigContentTitle.setSummaryText(this.f2608c);
            }
            ArrayList arrayList = this.f2605e;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                bigContentTitle.addLine((CharSequence) obj);
            }
        }

        @Override // androidx.core.app.NotificationCompat.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public e h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f2605e.add(d.e(charSequence));
            }
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f2607b = d.e(charSequence);
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected d f2606a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f2607b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f2608c;

        /* renamed from: d, reason: collision with root package name */
        boolean f2609d = false;

        public void a(Bundle bundle) {
            if (this.f2609d) {
                bundle.putCharSequence("android.summaryText", this.f2608c);
            }
            CharSequence charSequence = this.f2607b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c7 = c();
            if (c7 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c7);
            }
        }

        public abstract void b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor);

        protected abstract String c();

        public RemoteViews d(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        public RemoteViews e(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        public RemoteViews f(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        public void g(d dVar) {
            if (this.f2606a != dVar) {
                this.f2606a = dVar;
                if (dVar != null) {
                    dVar.C(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static boolean b(Notification notification) {
        if ((notification.flags & 512) != 0) {
            return true;
        }
        return false;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {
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
        public Context f2579a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f2580b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList f2581c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f2582d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f2583e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f2584f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f2585g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f2586h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f2587i;

        /* renamed from: j, reason: collision with root package name */
        Bitmap f2588j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f2589k;

        /* renamed from: l, reason: collision with root package name */
        int f2590l;

        /* renamed from: m, reason: collision with root package name */
        int f2591m;

        /* renamed from: n, reason: collision with root package name */
        boolean f2592n;

        /* renamed from: o, reason: collision with root package name */
        boolean f2593o;

        /* renamed from: p, reason: collision with root package name */
        f f2594p;

        /* renamed from: q, reason: collision with root package name */
        CharSequence f2595q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f2596r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence[] f2597s;

        /* renamed from: t, reason: collision with root package name */
        int f2598t;

        /* renamed from: u, reason: collision with root package name */
        int f2599u;

        /* renamed from: v, reason: collision with root package name */
        boolean f2600v;

        /* renamed from: w, reason: collision with root package name */
        String f2601w;

        /* renamed from: x, reason: collision with root package name */
        boolean f2602x;

        /* renamed from: y, reason: collision with root package name */
        String f2603y;

        /* renamed from: z, reason: collision with root package name */
        boolean f2604z;

        public d(Context context, String str) {
            this.f2580b = new ArrayList();
            this.f2581c = new ArrayList();
            this.f2582d = new ArrayList();
            this.f2592n = true;
            this.f2604z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f2579a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f2591m = 0;
            this.U = new ArrayList();
            this.Q = true;
        }

        protected static CharSequence e(CharSequence charSequence) {
            if (charSequence == null) {
                return charSequence;
            }
            if (charSequence.length() > 5120) {
                return charSequence.subSequence(0, 5120);
            }
            return charSequence;
        }

        private Bitmap f(Bitmap bitmap) {
            if (bitmap != null && Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f2579a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(p.b.f14272b);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(p.b.f14271a);
                if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                    return bitmap;
                }
                double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
            }
            return bitmap;
        }

        private void p(int i6, boolean z6) {
            if (z6) {
                Notification notification = this.R;
                notification.flags = i6 | notification.flags;
            } else {
                Notification notification2 = this.R;
                notification2.flags = (~i6) & notification2.flags;
            }
        }

        public d A(int i6) {
            this.R.icon = i6;
            return this;
        }

        public d B(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        public d C(f fVar) {
            if (this.f2594p != fVar) {
                this.f2594p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public d D(CharSequence charSequence) {
            this.R.tickerText = e(charSequence);
            return this;
        }

        public d E(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        public d F(int i6) {
            this.F = i6;
            return this;
        }

        public d G(long j6) {
            this.R.when = j6;
            return this;
        }

        public d a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f2580b.add(new Action(i6, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new k(this).c();
        }

        public d c(Extender extender) {
            extender.a(this);
            return this;
        }

        public Bundle d() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public d g(boolean z6) {
            p(16, z6);
            return this;
        }

        public d h(String str) {
            this.K = str;
            return this;
        }

        public d i(int i6) {
            this.E = i6;
            return this;
        }

        public d j(RemoteViews remoteViews) {
            this.R.contentView = remoteViews;
            return this;
        }

        public d k(PendingIntent pendingIntent) {
            this.f2585g = pendingIntent;
            return this;
        }

        public d l(CharSequence charSequence) {
            this.f2584f = e(charSequence);
            return this;
        }

        public d m(CharSequence charSequence) {
            this.f2583e = e(charSequence);
            return this;
        }

        public d n(int i6) {
            Notification notification = this.R;
            notification.defaults = i6;
            if ((i6 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public d o(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public d q(String str) {
            this.f2601w = str;
            return this;
        }

        public d r(int i6) {
            this.O = i6;
            return this;
        }

        public d s(boolean z6) {
            this.f2602x = z6;
            return this;
        }

        public d t(Bitmap bitmap) {
            this.f2588j = f(bitmap);
            return this;
        }

        public d u(int i6, int i7, int i8) {
            int i9;
            Notification notification = this.R;
            notification.ledARGB = i6;
            notification.ledOnMS = i7;
            notification.ledOffMS = i8;
            if (i7 != 0 && i8 != 0) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            notification.flags = i9 | (notification.flags & (-2));
            return this;
        }

        public d v(boolean z6) {
            this.f2604z = z6;
            return this;
        }

        public d w(int i6) {
            this.f2590l = i6;
            return this;
        }

        public d x(boolean z6) {
            p(8, z6);
            return this;
        }

        public d y(int i6) {
            this.f2591m = i6;
            return this;
        }

        public d z(boolean z6) {
            this.f2592n = z6;
            return this;
        }

        public d(Context context) {
            this(context, null);
        }
    }
}
