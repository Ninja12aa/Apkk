package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.s;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class p0 implements r {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2645a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f2646b;

    /* renamed from: c, reason: collision with root package name */
    private final s.e f2647c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f2648d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f2649e;

    /* renamed from: f, reason: collision with root package name */
    private final List f2650f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f2651g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f2652h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f2653i;

    p0(s.e eVar) {
        Notification.Builder builder;
        int i10;
        Notification.Builder badgeIconType;
        Notification.Builder settingsText;
        Notification.Builder shortcutId;
        Notification.Builder timeoutAfter;
        Icon icon;
        this.f2647c = eVar;
        this.f2645a = eVar.f2674a;
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            builder = f0.a(eVar.f2674a, eVar.K);
        } else {
            builder = new Notification.Builder(eVar.f2674a);
        }
        this.f2646b = builder;
        Notification notification = eVar.R;
        this.f2646b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f2682i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f2678e).setContentText(eVar.f2679f).setContentInfo(eVar.f2684k).setContentIntent(eVar.f2680g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f2681h, (notification.flags & 128) != 0).setLargeIcon(eVar.f2683j).setNumber(eVar.f2685l).setProgress(eVar.f2693t, eVar.f2694u, eVar.f2695v);
        this.f2646b.setSubText(eVar.f2690q).setUsesChronometer(eVar.f2688o).setPriority(eVar.f2686m);
        Iterator it = eVar.f2675b.iterator();
        while (it.hasNext()) {
            b((s.a) it.next());
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f2651g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f2648d = eVar.H;
        this.f2649e = eVar.I;
        this.f2646b.setShowWhen(eVar.f2687n);
        this.f2646b.setLocalOnly(eVar.f2699z).setGroup(eVar.f2696w).setGroupSummary(eVar.f2697x).setSortKey(eVar.f2698y);
        this.f2652h = eVar.O;
        this.f2646b.setCategory(eVar.C).setColor(eVar.E).setVisibility(eVar.F).setPublicVersion(eVar.G).setSound(notification.sound, notification.audioAttributes);
        List e10 = i11 < 28 ? e(g(eVar.f2676c), eVar.U) : eVar.U;
        if (e10 != null && !e10.isEmpty()) {
            Iterator it2 = e10.iterator();
            while (it2.hasNext()) {
                this.f2646b.addPerson((String) it2.next());
            }
        }
        this.f2653i = eVar.J;
        if (eVar.f2677d.size() > 0) {
            Bundle bundle2 = eVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f2677d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), q0.a((s.a) eVar.f2677d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f2651g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 23 && (icon = eVar.T) != null) {
            this.f2646b.setSmallIcon(icon);
        }
        if (i13 >= 24) {
            this.f2646b.setExtras(eVar.D).setRemoteInputHistory(eVar.f2692s);
            RemoteViews remoteViews = eVar.H;
            if (remoteViews != null) {
                this.f2646b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.I;
            if (remoteViews2 != null) {
                this.f2646b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.J;
            if (remoteViews3 != null) {
                this.f2646b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i13 >= 26) {
            badgeIconType = this.f2646b.setBadgeIconType(eVar.L);
            settingsText = badgeIconType.setSettingsText(eVar.f2691r);
            shortcutId = settingsText.setShortcutId(eVar.M);
            timeoutAfter = shortcutId.setTimeoutAfter(eVar.N);
            timeoutAfter.setGroupAlertBehavior(eVar.O);
            if (eVar.B) {
                this.f2646b.setColorized(eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f2646b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator it3 = eVar.f2676c.iterator();
            if (it3.hasNext()) {
                android.support.v4.media.session.b.a(it3.next());
                throw null;
            }
        }
        if (i13 >= 29) {
            this.f2646b.setAllowSystemGeneratedContextualActions(eVar.Q);
            this.f2646b.setBubbleMetadata(s.d.a(null));
        }
        if (i13 >= 31 && (i10 = eVar.P) != 0) {
            this.f2646b.setForegroundServiceBehavior(i10);
        }
        if (eVar.S) {
            if (this.f2647c.f2697x) {
                this.f2652h = 2;
            } else {
                this.f2652h = 1;
            }
            this.f2646b.setVibrate(null);
            this.f2646b.setSound(null);
            int i14 = notification.defaults & (-4);
            notification.defaults = i14;
            this.f2646b.setDefaults(i14);
            if (i13 >= 26) {
                if (TextUtils.isEmpty(this.f2647c.f2696w)) {
                    this.f2646b.setGroup("silent");
                }
                this.f2646b.setGroupAlertBehavior(this.f2652h);
            }
        }
    }

    private void b(s.a aVar) {
        Notification.Action.Builder builder;
        int i10 = Build.VERSION.SDK_INT;
        IconCompat d10 = aVar.d();
        if (i10 >= 23) {
            d0.a();
            builder = c0.a(d10 != null ? d10.l() : null, aVar.h(), aVar.a());
        } else {
            builder = new Notification.Action.Builder(d10 != null ? d10.e() : 0, aVar.h(), aVar.a());
        }
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : w0.b(aVar.e())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i11 >= 28) {
            builder.setSemanticAction(aVar.f());
        }
        if (i11 >= 29) {
            builder.setContextual(aVar.j());
        }
        if (i11 >= 31) {
            builder.setAuthenticationRequired(aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        builder.addExtras(bundle);
        this.f2646b.addAction(builder.build());
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.b bVar = new androidx.collection.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.r
    public Notification.Builder a() {
        return this.f2646b;
    }

    public Notification c() {
        Bundle a10;
        RemoteViews f10;
        RemoteViews d10;
        s.h hVar = this.f2647c.f2689p;
        if (hVar != null) {
            hVar.b(this);
        }
        RemoteViews e10 = hVar != null ? hVar.e(this) : null;
        Notification d11 = d();
        if (e10 != null || (e10 = this.f2647c.H) != null) {
            d11.contentView = e10;
        }
        if (hVar != null && (d10 = hVar.d(this)) != null) {
            d11.bigContentView = d10;
        }
        if (hVar != null && (f10 = this.f2647c.f2689p.f(this)) != null) {
            d11.headsUpContentView = f10;
        }
        if (hVar != null && (a10 = s.a(d11)) != null) {
            hVar.a(a10);
        }
        return d11;
    }

    protected Notification d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return this.f2646b.build();
        }
        if (i10 >= 24) {
            Notification build = this.f2646b.build();
            if (this.f2652h != 0) {
                if (build.getGroup() != null && (build.flags & 512) != 0 && this.f2652h == 2) {
                    h(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f2652h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f2646b.setExtras(this.f2651g);
        Notification build2 = this.f2646b.build();
        RemoteViews remoteViews = this.f2648d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f2649e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f2653i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f2652h != 0) {
            if (build2.getGroup() != null && (build2.flags & 512) != 0 && this.f2652h == 2) {
                h(build2);
            }
            if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f2652h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    Context f() {
        return this.f2645a;
    }
}
