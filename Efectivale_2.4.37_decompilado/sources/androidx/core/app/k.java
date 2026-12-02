package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class k implements NotificationBuilderWithBuilderAccessor {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2663a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f2664b;

    /* renamed from: c, reason: collision with root package name */
    private final NotificationCompat.d f2665c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f2666d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f2667e;

    /* renamed from: f, reason: collision with root package name */
    private final List f2668f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f2669g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f2670h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f2671i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(NotificationCompat.d dVar) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        List list;
        int i6;
        this.f2665c = dVar;
        this.f2663a = dVar.f2579a;
        if (Build.VERSION.SDK_INT >= 26) {
            j.a();
            this.f2664b = i.a(dVar.f2579a, dVar.K);
        } else {
            this.f2664b = new Notification.Builder(dVar.f2579a);
        }
        Notification notification = dVar.R;
        Notification.Builder lights = this.f2664b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, dVar.f2587i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z6);
        if ((notification.flags & 8) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z7);
        if ((notification.flags & 16) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z8).setDefaults(notification.defaults).setContentTitle(dVar.f2583e).setContentText(dVar.f2584f).setContentInfo(dVar.f2589k).setContentIntent(dVar.f2585g).setDeleteIntent(notification.deleteIntent);
        PendingIntent pendingIntent = dVar.f2586h;
        if ((notification.flags & 128) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        deleteIntent.setFullScreenIntent(pendingIntent, z9).setLargeIcon(dVar.f2588j).setNumber(dVar.f2590l).setProgress(dVar.f2598t, dVar.f2599u, dVar.f2600v);
        this.f2664b.setSubText(dVar.f2595q).setUsesChronometer(dVar.f2593o).setPriority(dVar.f2591m);
        ArrayList arrayList = dVar.f2580b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b((NotificationCompat.Action) obj);
        }
        Bundle bundle = dVar.D;
        if (bundle != null) {
            this.f2669g.putAll(bundle);
        }
        int i8 = Build.VERSION.SDK_INT;
        this.f2666d = dVar.H;
        this.f2667e = dVar.I;
        this.f2664b.setShowWhen(dVar.f2592n);
        this.f2664b.setLocalOnly(dVar.f2604z).setGroup(dVar.f2601w).setGroupSummary(dVar.f2602x).setSortKey(dVar.f2603y);
        this.f2670h = dVar.O;
        this.f2664b.setCategory(dVar.C).setColor(dVar.E).setVisibility(dVar.F).setPublicVersion(dVar.G).setSound(notification.sound, notification.audioAttributes);
        if (i8 < 28) {
            list = e(g(dVar.f2581c), dVar.U);
        } else {
            list = dVar.U;
        }
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f2664b.addPerson((String) it.next());
            }
        }
        this.f2671i = dVar.J;
        if (dVar.f2582d.size() > 0) {
            Bundle bundle2 = dVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i9 = 0; i9 < dVar.f2582d.size(); i9++) {
                bundle4.putBundle(Integer.toString(i9), l.a((NotificationCompat.Action) dVar.f2582d.get(i9)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            dVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f2669g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i10 = Build.VERSION.SDK_INT;
        Icon icon = dVar.T;
        if (icon != null) {
            this.f2664b.setSmallIcon(icon);
        }
        if (i10 >= 24) {
            this.f2664b.setExtras(dVar.D).setRemoteInputHistory(dVar.f2597s);
            RemoteViews remoteViews = dVar.H;
            if (remoteViews != null) {
                this.f2664b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = dVar.I;
            if (remoteViews2 != null) {
                this.f2664b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = dVar.J;
            if (remoteViews3 != null) {
                this.f2664b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i10 >= 26) {
            this.f2664b.setBadgeIconType(dVar.L).setSettingsText(dVar.f2596r).setShortcutId(dVar.M).setTimeoutAfter(dVar.N).setGroupAlertBehavior(dVar.O);
            if (dVar.B) {
                this.f2664b.setColorized(dVar.A);
            }
            if (!TextUtils.isEmpty(dVar.K)) {
                this.f2664b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i10 >= 28) {
            Iterator it2 = dVar.f2581c.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.session.a.a(it2.next());
                throw null;
            }
        }
        if (i10 >= 29) {
            this.f2664b.setAllowSystemGeneratedContextualActions(dVar.Q);
            this.f2664b.setBubbleMetadata(NotificationCompat.c.a(null));
        }
        if (i10 >= 31 && (i6 = dVar.P) != 0) {
            this.f2664b.setForegroundServiceBehavior(i6);
        }
        if (dVar.S) {
            if (this.f2665c.f2602x) {
                this.f2670h = 2;
            } else {
                this.f2670h = 1;
            }
            this.f2664b.setVibrate(null);
            this.f2664b.setSound(null);
            int i11 = notification.defaults & (-4);
            notification.defaults = i11;
            this.f2664b.setDefaults(i11);
            if (i10 >= 26) {
                if (TextUtils.isEmpty(this.f2665c.f2601w)) {
                    this.f2664b.setGroup("silent");
                }
                this.f2664b.setGroupAlertBehavior(this.f2670h);
            }
        }
    }

    private void b(NotificationCompat.Action action) {
        Icon icon;
        Bundle bundle;
        IconCompat d6 = action.d();
        if (d6 != null) {
            icon = d6.l();
        } else {
            icon = null;
        }
        Notification.Action.Builder builder = new Notification.Action.Builder(icon, action.h(), action.a());
        if (action.e() != null) {
            for (android.app.RemoteInput remoteInput : RemoteInput.b(action.e())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        if (action.c() != null) {
            bundle = new Bundle(action.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            builder.setAllowGeneratedReplies(action.b());
        }
        bundle.putInt("android.support.action.semanticAction", action.f());
        if (i6 >= 28) {
            builder.setSemanticAction(action.f());
        }
        if (i6 >= 29) {
            builder.setContextual(action.j());
        }
        if (i6 >= 31) {
            builder.setAuthenticationRequired(action.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.g());
        builder.addExtras(bundle);
        this.f2664b.addAction(builder.build());
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        k.b bVar = new k.b(list.size() + list2.size());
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
        android.support.v4.media.session.a.a(it.next());
        throw null;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    public Notification.Builder a() {
        return this.f2664b;
    }

    public Notification c() {
        RemoteViews remoteViews;
        Bundle a7;
        RemoteViews f6;
        RemoteViews d6;
        NotificationCompat.f fVar = this.f2665c.f2594p;
        if (fVar != null) {
            fVar.b(this);
        }
        if (fVar != null) {
            remoteViews = fVar.e(this);
        } else {
            remoteViews = null;
        }
        Notification d7 = d();
        if (remoteViews != null) {
            d7.contentView = remoteViews;
        } else {
            RemoteViews remoteViews2 = this.f2665c.H;
            if (remoteViews2 != null) {
                d7.contentView = remoteViews2;
            }
        }
        if (fVar != null && (d6 = fVar.d(this)) != null) {
            d7.bigContentView = d6;
        }
        if (fVar != null && (f6 = this.f2665c.f2594p.f(this)) != null) {
            d7.headsUpContentView = f6;
        }
        if (fVar != null && (a7 = NotificationCompat.a(d7)) != null) {
            fVar.a(a7);
        }
        return d7;
    }

    protected Notification d() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            return this.f2664b.build();
        }
        if (i6 >= 24) {
            Notification build = this.f2664b.build();
            if (this.f2670h != 0) {
                if (build.getGroup() != null && (build.flags & 512) != 0 && this.f2670h == 2) {
                    h(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f2670h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f2664b.setExtras(this.f2669g);
        Notification build2 = this.f2664b.build();
        RemoteViews remoteViews = this.f2666d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f2667e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f2671i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f2670h != 0) {
            if (build2.getGroup() != null && (build2.flags & 512) != 0 && this.f2670h == 2) {
                h(build2);
            }
            if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f2670h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f2663a;
    }
}
