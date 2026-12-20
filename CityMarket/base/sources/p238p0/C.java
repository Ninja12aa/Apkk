package p238p0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Notification.Builder f34179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f34180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f34181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34182e;

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class a {
        private a() {
        }

        public static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        public static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        public static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        public static String f(Notification notification) {
            return notification.getGroup();
        }

        public static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        public static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        public static Notification.Builder i(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        public static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class b {
        private b() {
        }

        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        public static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        public static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        public static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        public static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class c {
        private c() {
        }

        public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        public static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        public static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class d {
        private d() {
        }

        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        public static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        public static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class e {
        private e() {
        }

        public static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        public static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        public static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        public static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        public static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class f {
        private f() {
        }

        public static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class g {
        private g() {
        }

        public static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        public static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    public static class h {
        private h() {
        }

        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x045f  */
    public C(w wVar) {
        Notification notification;
        ArrayList<H> arrayList;
        Notification.BubbleMetadata bubbleMetadataB;
        Bundle[] bundleArr;
        ArrayList<H> arrayList2;
        ArrayList<String> arrayList3;
        p pVarH;
        int i10;
        C c10 = this;
        new ArrayList();
        c10.f34181d = new Bundle();
        c10.f34180c = wVar;
        Context context = wVar.f34315a;
        c10.f34178a = context;
        Notification.Builder builderA = e.a(context, wVar.f34303F);
        c10.f34179b = builderA;
        Notification notification2 = wVar.f34311N;
        builderA.setWhen(notification2.when).setSmallIcon(notification2.icon, notification2.iconLevel).setContent(notification2.contentView).setTicker(notification2.tickerText, null).setVibrate(notification2.vibrate).setLights(notification2.ledARGB, notification2.ledOnMS, notification2.ledOffMS).setOngoing((notification2.flags & 2) != 0).setOnlyAlertOnce((notification2.flags & 8) != 0).setAutoCancel((notification2.flags & 16) != 0).setDefaults(notification2.defaults).setContentTitle(wVar.f34319e).setContentText(wVar.f34320f).setContentInfo(wVar.f34324j).setContentIntent(wVar.f34321g).setDeleteIntent(notification2.deleteIntent).setFullScreenIntent(wVar.f34322h, (notification2.flags & 128) != 0).setNumber(wVar.f34325k).setProgress(wVar.f34332r, wVar.f34333s, wVar.f34334t);
        IconCompat iconCompat = wVar.f34323i;
        c.b(builderA, iconCompat == null ? null : IconCompat.a.g(iconCompat, context));
        builderA.setSubText(wVar.f34330p).setUsesChronometer(wVar.f34328n).setPriority(wVar.f34326l);
        B b10 = wVar.f34329o;
        if (b10 instanceof x) {
            x xVar = (x) b10;
            PendingIntent pendingIntent = xVar.f34344h;
            p pVarH2 = pendingIntent == null ? xVar.h(2131230899, R.string.call_notification_hang_up_action, xVar.f34348l, R.color.call_notification_decline_color, xVar.f34345i) : xVar.h(2131230899, R.string.call_notification_decline_action, xVar.f34348l, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = xVar.f34343g;
            if (pendingIntent2 == null) {
                pVarH = null;
            } else {
                boolean z10 = xVar.f34346j;
                pVarH = xVar.h(z10 ? 2131230897 : 2131230895, z10 ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, xVar.f34347k, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList4 = new ArrayList(3);
            arrayList4.add(pVarH2);
            ArrayList<p> arrayList5 = xVar.f34174a.f34316b;
            if (arrayList5 != null) {
                i10 = 2;
                for (p pVar : arrayList5) {
                    if (pVar.f34264g) {
                        arrayList4.add(pVar);
                    } else if (!pVar.f34258a.getBoolean("key_action_priority") && i10 > 1) {
                        arrayList4.add(pVar);
                        i10--;
                    }
                    if (pVarH != null && i10 == 1) {
                        arrayList4.add(pVarH);
                        i10--;
                    }
                }
            } else {
                i10 = 2;
            }
            if (pVarH != null && i10 >= 1) {
                arrayList4.add(pVarH);
            }
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                c10.a((p) it.next());
            }
        } else {
            Iterator<p> it2 = wVar.f34316b.iterator();
            while (it2.hasNext()) {
                c10.a(it2.next());
            }
        }
        Bundle bundle = wVar.f34299B;
        if (bundle != null) {
            c10.f34181d.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        c10.f34179b.setShowWhen(wVar.f34327m);
        a.i(c10.f34179b, wVar.f34338x);
        a.g(c10.f34179b, wVar.f34335u);
        a.j(c10.f34179b, wVar.f34337w);
        a.h(c10.f34179b, wVar.f34336v);
        c10.f34182e = wVar.f34308K;
        b.b(c10.f34179b, wVar.f34298A);
        b.c(c10.f34179b, wVar.f34300C);
        b.f(c10.f34179b, wVar.f34301D);
        b.d(c10.f34179b, wVar.f34302E);
        b.e(c10.f34179b, notification2.sound, notification2.audioAttributes);
        ArrayList<String> arrayList6 = wVar.f34314Q;
        ArrayList<H> arrayList7 = wVar.f34317c;
        if (i11 < 28) {
            if (arrayList7 == null) {
                arrayList3 = null;
            } else {
                arrayList3 = new ArrayList<>(arrayList7.size());
                for (H h10 : arrayList7) {
                    String str = h10.f34207c;
                    if (str == null) {
                        CharSequence charSequence = h10.f34205a;
                        str = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList3.add(str);
                }
            }
            if (arrayList3 != null) {
                if (arrayList6 == null) {
                    arrayList6 = arrayList3;
                } else {
                    p080f0.b bVar = new p080f0.b(arrayList6.size() + arrayList3.size());
                    bVar.addAll(arrayList3);
                    bVar.addAll(arrayList6);
                    arrayList6 = new ArrayList<>(bVar);
                }
            }
        }
        if (arrayList6 != null && !arrayList6.isEmpty()) {
            Iterator<String> it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                b.a(c10.f34179b, it3.next());
            }
        }
        ArrayList<p> arrayList8 = wVar.f34318d;
        if (arrayList8.size() > 0) {
            if (wVar.f34299B == null) {
                wVar.f34299B = new Bundle();
            }
            Bundle bundle2 = wVar.f34299B.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i12 = 0;
            while (i12 < arrayList8.size()) {
                String string = Integer.toString(i12);
                p pVar2 = arrayList8.get(i12);
                Bundle bundle5 = new Bundle();
                IconCompat iconCompatA = pVar2.a();
                bundle5.putInt("icon", iconCompatA != null ? iconCompatA.e() : 0);
                bundle5.putCharSequence("title", pVar2.f34266i);
                bundle5.putParcelable("actionIntent", pVar2.f34267j);
                Bundle bundle6 = pVar2.f34258a;
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", pVar2.f34261d);
                bundle5.putBundle("extras", bundle7);
                J[] jArr = pVar2.f34260c;
                if (jArr == null) {
                    arrayList2 = arrayList7;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[jArr.length];
                    int i13 = 0;
                    while (i13 < jArr.length) {
                        J j10 = jArr[i13];
                        J[] jArr2 = jArr;
                        Bundle bundle8 = new Bundle();
                        ArrayList<H> arrayList9 = arrayList7;
                        bundle8.putString("resultKey", j10.f34218a);
                        bundle8.putCharSequence("label", j10.f34219b);
                        bundle8.putCharSequenceArray("choices", j10.f34220c);
                        bundle8.putBoolean("allowFreeFormInput", j10.f34221d);
                        bundle8.putBundle("extras", j10.f34223f);
                        Set<String> set = j10.f34224g;
                        if (set != null && !set.isEmpty()) {
                            ArrayList<String> arrayList10 = new ArrayList<>(set.size());
                            Iterator<String> it4 = set.iterator();
                            while (it4.hasNext()) {
                                arrayList10.add(it4.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList10);
                        }
                        bundleArr[i13] = bundle8;
                        i13++;
                        jArr = jArr2;
                        arrayList7 = arrayList9;
                    }
                    arrayList2 = arrayList7;
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", pVar2.f34262e);
                bundle5.putInt("semanticAction", pVar2.f34263f);
                bundle4.putBundle(string, bundle5);
                i12++;
                arrayList8 = arrayList8;
                notification2 = notification2;
                arrayList7 = arrayList2;
            }
            notification = notification2;
            arrayList = arrayList7;
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (wVar.f34299B == null) {
                wVar.f34299B = new Bundle();
            }
            wVar.f34299B.putBundle("android.car.EXTENSIONS", bundle2);
            c10 = this;
            c10.f34181d.putBundle("android.car.EXTENSIONS", bundle3);
        } else {
            notification = notification2;
            arrayList = arrayList7;
        }
        int i14 = Build.VERSION.SDK_INT;
        Icon icon = wVar.f34313P;
        if (icon != null) {
            c.c(c10.f34179b, icon);
        }
        c10.f34179b.setExtras(wVar.f34299B);
        d.e(c10.f34179b, null);
        e.b(c10.f34179b, wVar.f34304G);
        e.e(c10.f34179b, wVar.f34331q);
        e.f(c10.f34179b, wVar.f34305H);
        e.g(c10.f34179b, wVar.f34307J);
        e.d(c10.f34179b, wVar.f34308K);
        if (wVar.f34340z) {
            e.c(c10.f34179b, wVar.f34339y);
        }
        if (!TextUtils.isEmpty(wVar.f34303F)) {
            c10.f34179b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i14 >= 28) {
            for (H h11 : arrayList) {
                Notification.Builder builder = c10.f34179b;
                h11.getClass();
                f.a(builder, H.a.b(h11));
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            g.a(c10.f34179b, wVar.f34309L);
            Notification.Builder builder2 = c10.f34179b;
            v vVar = wVar.f34310M;
            if (vVar == null) {
                bubbleMetadataB = null;
            } else if (i15 >= 30) {
                bubbleMetadataB = v.b.b(vVar);
            } else if (i15 == 29) {
                bubbleMetadataB = v.a.b(vVar);
            } else {
                bubbleMetadataB = null;
            }
            g.b(builder2, bubbleMetadataB);
            p270r0.c cVar = wVar.f34306I;
            if (cVar != null) {
                g.d(c10.f34179b, cVar.f35436b);
            }
        }
        if (wVar.f34312O) {
            if (c10.f34180c.f34336v) {
                c10.f34182e = 2;
            } else {
                c10.f34182e = 1;
            }
            c10.f34179b.setVibrate(null);
            c10.f34179b.setSound(null);
            Notification notification3 = notification;
            int i16 = notification3.defaults & (-4);
            notification3.defaults = i16;
            c10.f34179b.setDefaults(i16);
            if (TextUtils.isEmpty(c10.f34180c.f34335u)) {
                a.g(c10.f34179b, "silent");
            }
            e.d(c10.f34179b, c10.f34182e);
        }
    }

    public final void a(p pVar) {
        IconCompat iconCompatA = pVar.a();
        RemoteInput[] remoteInputArr = null;
        Notification.Action.Builder builderA = c.a(iconCompatA != null ? IconCompat.a.g(iconCompatA, null) : null, pVar.f34266i, pVar.f34267j);
        J[] jArr = pVar.f34260c;
        if (jArr != null) {
            if (jArr != null) {
                remoteInputArr = new RemoteInput[jArr.length];
                for (int i10 = 0; i10 < jArr.length; i10++) {
                    remoteInputArr[i10] = J.a(jArr[i10]);
                }
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = pVar.f34258a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z10 = pVar.f34261d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z10);
        int i11 = Build.VERSION.SDK_INT;
        d.a(builderA, z10);
        int i12 = pVar.f34263f;
        bundle2.putInt("android.support.action.semanticAction", i12);
        if (i11 >= 28) {
            f.b(builderA, i12);
        }
        if (i11 >= 29) {
            g.c(builderA, pVar.f34264g);
        }
        if (i11 >= 31) {
            h.a(builderA, pVar.f34268k);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", pVar.f34262e);
        a.b(builderA, bundle2);
        a.a(this.f34179b, a.d(builderA));
    }
}
