package k0;

import B.AbstractC0020i;
import C0.AbstractC0038a;
import C0.C0058o;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.appevents.internal.Constants;
import h0.C1435f;
import java.util.ArrayList;
import java.util.Iterator;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10416a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f10420e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f10421f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f10422g;

    /* renamed from: h, reason: collision with root package name */
    public IconCompat f10423h;

    /* renamed from: i, reason: collision with root package name */
    public int f10424i;
    public int j;

    /* renamed from: l, reason: collision with root package name */
    public K3.e f10426l;

    /* renamed from: n, reason: collision with root package name */
    public Bundle f10428n;

    /* renamed from: q, reason: collision with root package name */
    public String f10431q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f10432r;

    /* renamed from: s, reason: collision with root package name */
    public final Notification f10433s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f10434t;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10417b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10418c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10419d = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public boolean f10425k = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10427m = false;

    /* renamed from: o, reason: collision with root package name */
    public int f10429o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f10430p = 0;

    public k(Context context, String str) {
        Notification notification = new Notification();
        this.f10433s = notification;
        this.f10416a = context;
        this.f10431q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.f10434t = new ArrayList();
        this.f10432r = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        int i5;
        ArrayList arrayList;
        int i6;
        C0058o c0058o = new C0058o();
        c0058o.f703V = new Bundle();
        c0058o.f702U = this;
        Context context = this.f10416a;
        c0058o.f700S = context;
        if (Build.VERSION.SDK_INT >= 26) {
            c0058o.f701T = AbstractC0038a.a(context, this.f10431q);
        } else {
            c0058o.f701T = new Notification.Builder(this.f10416a);
        }
        Notification notification = this.f10433s;
        int i7 = 0;
        ((Notification.Builder) c0058o.f701T).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f10420e).setContentText(this.f10421f).setContentInfo(null).setContentIntent(this.f10422g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(this.f10424i).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) c0058o.f701T;
        IconCompat iconCompat = this.f10423h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.f(context));
        ((Notification.Builder) c0058o.f701T).setSubText(null).setUsesChronometer(false).setPriority(this.j);
        Iterator it = this.f10417b.iterator();
        while (it.hasNext()) {
            C1486g c1486g = (C1486g) it.next();
            if (c1486g.f10406b == null && (i6 = c1486g.f10409e) != 0) {
                c1486g.f10406b = IconCompat.b(i6);
            }
            IconCompat iconCompat2 = c1486g.f10406b;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.f(null) : null, c1486g.f10410f, c1486g.f10411g);
            Bundle bundle2 = c1486g.f10405a;
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            boolean z2 = c1486g.f10407c;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z2);
            int i8 = Build.VERSION.SDK_INT;
            builder2.setAllowGeneratedReplies(z2);
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i8 >= 28) {
                l.r(builder2);
            }
            if (i8 >= 29) {
                Z.a.h(builder2);
            }
            if (i8 >= 31) {
                E.a.e(builder2);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", c1486g.f10408d);
            builder2.addExtras(bundle3);
            ((Notification.Builder) c0058o.f701T).addAction(builder2.build());
        }
        Bundle bundle4 = this.f10428n;
        if (bundle4 != null) {
            ((Bundle) c0058o.f703V).putAll(bundle4);
        }
        ((Notification.Builder) c0058o.f701T).setShowWhen(this.f10425k);
        ((Notification.Builder) c0058o.f701T).setLocalOnly(this.f10427m);
        ((Notification.Builder) c0058o.f701T).setGroup(null);
        ((Notification.Builder) c0058o.f701T).setSortKey(null);
        ((Notification.Builder) c0058o.f701T).setGroupSummary(false);
        ((Notification.Builder) c0058o.f701T).setCategory(null);
        ((Notification.Builder) c0058o.f701T).setColor(this.f10429o);
        ((Notification.Builder) c0058o.f701T).setVisibility(this.f10430p);
        ((Notification.Builder) c0058o.f701T).setPublicVersion(null);
        ((Notification.Builder) c0058o.f701T).setSound(notification.sound, notification.audioAttributes);
        int i9 = Build.VERSION.SDK_INT;
        ArrayList arrayList2 = this.f10434t;
        ArrayList arrayList3 = this.f10418c;
        if (i9 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    throw AbstractC0020i.h(it2);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C1435f c1435f = new C1435f(arrayList2.size() + arrayList.size());
                    c1435f.addAll(arrayList);
                    c1435f.addAll(arrayList2);
                    arrayList2 = new ArrayList(c1435f);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((Notification.Builder) c0058o.f701T).addPerson((String) it3.next());
            }
        }
        ArrayList arrayList4 = this.f10419d;
        if (arrayList4.size() > 0) {
            if (this.f10428n == null) {
                this.f10428n = new Bundle();
            }
            Bundle bundle5 = this.f10428n.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList4.size()) {
                String num = Integer.toString(i10);
                C1486g c1486g2 = (C1486g) arrayList4.get(i10);
                Bundle bundle8 = new Bundle();
                if (c1486g2.f10406b == null && (i5 = c1486g2.f10409e) != 0) {
                    c1486g2.f10406b = IconCompat.b(i5);
                }
                IconCompat iconCompat3 = c1486g2.f10406b;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.c() : i7);
                bundle8.putCharSequence(Constants.GP_IAP_TITLE, c1486g2.f10410f);
                bundle8.putParcelable("actionIntent", c1486g2.f10411g);
                Bundle bundle9 = c1486g2.f10405a;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", c1486g2.f10407c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c1486g2.f10408d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i10++;
                i7 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.f10428n == null) {
                this.f10428n = new Bundle();
            }
            this.f10428n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) c0058o.f703V).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i11 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c0058o.f701T).setExtras(this.f10428n);
        ((Notification.Builder) c0058o.f701T).setRemoteInputHistory(null);
        if (i11 >= 26) {
            AbstractC0038a.p((Notification.Builder) c0058o.f701T);
            AbstractC0038a.v((Notification.Builder) c0058o.f701T);
            AbstractC0038a.w((Notification.Builder) c0058o.f701T);
            AbstractC0038a.x((Notification.Builder) c0058o.f701T);
            AbstractC0038a.r((Notification.Builder) c0058o.f701T);
            if (!TextUtils.isEmpty(this.f10431q)) {
                ((Notification.Builder) c0058o.f701T).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i11 >= 28) {
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                throw AbstractC0020i.h(it4);
            }
        }
        if (i11 >= 29) {
            Z.a.f((Notification.Builder) c0058o.f701T, this.f10432r);
            Z.a.g((Notification.Builder) c0058o.f701T);
        }
        if (i11 >= 36) {
            m.f((Notification.Builder) c0058o.f701T);
        }
        k kVar = (k) c0058o.f702U;
        K3.e eVar = kVar.f10426l;
        if (eVar != null) {
            eVar.q(c0058o);
        }
        int i12 = Build.VERSION.SDK_INT;
        Notification.Builder builder3 = (Notification.Builder) c0058o.f701T;
        Notification build = i12 >= 26 ? builder3.build() : builder3.build();
        if (eVar != null) {
            kVar.f10426l.getClass();
        }
        if (eVar != null && (bundle = build.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", eVar.u());
        }
        return build;
    }

    public final void c(int i5, boolean z2) {
        Notification notification = this.f10433s;
        if (z2) {
            notification.flags = i5 | notification.flags;
        } else {
            notification.flags = (~i5) & notification.flags;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f10416a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f5606k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f5608b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f10423h = iconCompat;
    }

    public final void e(K3.e eVar) {
        if (this.f10426l != eVar) {
            this.f10426l = eVar;
            if (((k) eVar.f2277S) != this) {
                eVar.f2277S = this;
                e(eVar);
            }
        }
    }
}
