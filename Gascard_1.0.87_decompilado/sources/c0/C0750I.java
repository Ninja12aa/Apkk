package c0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0750I {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6292a;

    /* renamed from: b, reason: collision with root package name */
    public final Notification.Builder f6293b;

    /* renamed from: c, reason: collision with root package name */
    public final C0764m f6294c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f6295d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6296e;

    public C0750I(C0764m c0764m) {
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        Icon h6;
        ArrayList arrayList;
        int i6;
        Bundle bundle;
        Bundle[] bundleArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C0758g f2;
        int i7;
        int i8;
        C0758g f6;
        int i9;
        new ArrayList();
        this.f6295d = new Bundle();
        this.f6294c = c0764m;
        Context context = c0764m.f6366a;
        ArrayList arrayList5 = c0764m.f6365I;
        ArrayList arrayList6 = c0764m.f6368c;
        ArrayList arrayList7 = c0764m.f6369d;
        this.f6292a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f6293b = E2.a.c(context, c0764m.f6358B);
        } else {
            this.f6293b = new Notification.Builder(context);
        }
        Notification notification = c0764m.f6363G;
        Notification.Builder lights = this.f6293b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z3);
        if ((notification.flags & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z4);
        if ((notification.flags & 16) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z6).setDefaults(notification.defaults).setContentTitle(c0764m.f6370e).setContentText(c0764m.f6371f).setContentInfo(null).setContentIntent(c0764m.f6372g).setDeleteIntent(notification.deleteIntent);
        PendingIntent pendingIntent = c0764m.f6373h;
        if ((notification.flags & RecognitionOptions.ITF) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        deleteIntent.setFullScreenIntent(pendingIntent, z7).setNumber(c0764m.j).setProgress(c0764m.f6380p, c0764m.f6381q, c0764m.f6382r);
        Notification.Builder builder = this.f6293b;
        IconCompat iconCompat = c0764m.f6374i;
        if (iconCompat == null) {
            h6 = null;
        } else {
            h6 = iconCompat.h(context);
        }
        builder.setLargeIcon(h6);
        this.f6293b.setSubText(c0764m.f6379o).setUsesChronometer(c0764m.f6377m).setPriority(c0764m.f6375k);
        AbstractC0746E abstractC0746E = c0764m.f6378n;
        if (abstractC0746E instanceof r) {
            r rVar = (r) abstractC0746E;
            PendingIntent pendingIntent2 = rVar.f6394h;
            if (pendingIntent2 == null) {
                f2 = rVar.f(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, rVar.f6397l, R.color.call_notification_decline_color, rVar.f6395i);
            } else {
                f2 = rVar.f(R.drawable.ic_call_decline, R.string.call_notification_decline_action, rVar.f6397l, R.color.call_notification_decline_color, pendingIntent2);
            }
            PendingIntent pendingIntent3 = rVar.f6393g;
            if (pendingIntent3 == null) {
                f6 = null;
            } else {
                boolean z8 = rVar.j;
                if (z8) {
                    i7 = R.drawable.ic_call_answer_video;
                } else {
                    i7 = R.drawable.ic_call_answer;
                }
                if (z8) {
                    i8 = R.string.call_notification_answer_video_action;
                } else {
                    i8 = R.string.call_notification_answer_action;
                }
                f6 = rVar.f(i7, i8, rVar.f6396k, R.color.call_notification_answer_color, pendingIntent3);
            }
            ArrayList arrayList8 = new ArrayList(3);
            arrayList8.add(f2);
            ArrayList arrayList9 = rVar.f6288a.f6367b;
            if (arrayList9 != null) {
                Iterator it = arrayList9.iterator();
                i9 = 2;
                while (it.hasNext()) {
                    C0758g c0758g = (C0758g) it.next();
                    if (c0758g.f6347f) {
                        arrayList8.add(c0758g);
                    } else if (!c0758g.f6342a.getBoolean("key_action_priority")) {
                        arrayList8.add(c0758g);
                        i9--;
                    }
                    if (f6 != null && i9 == 1) {
                        arrayList8.add(f6);
                        i9--;
                    }
                }
            } else {
                i9 = 2;
            }
            if (f6 != null && i9 >= 1) {
                arrayList8.add(f6);
            }
            Iterator it2 = arrayList8.iterator();
            while (it2.hasNext()) {
                a((C0758g) it2.next());
            }
        } else {
            Iterator it3 = c0764m.f6367b.iterator();
            while (it3.hasNext()) {
                a((C0758g) it3.next());
            }
        }
        Bundle bundle2 = c0764m.f6389y;
        if (bundle2 != null) {
            this.f6295d.putAll(bundle2);
        }
        int i10 = Build.VERSION.SDK_INT;
        this.f6293b.setShowWhen(c0764m.f6376l);
        this.f6293b.setLocalOnly(c0764m.f6385u);
        this.f6293b.setGroup(c0764m.f6383s);
        this.f6293b.setSortKey(null);
        this.f6293b.setGroupSummary(c0764m.f6384t);
        this.f6296e = c0764m.f6361E;
        this.f6293b.setCategory(c0764m.f6388x);
        this.f6293b.setColor(c0764m.f6390z);
        this.f6293b.setVisibility(c0764m.f6357A);
        this.f6293b.setPublicVersion(null);
        this.f6293b.setSound(notification.sound, notification.audioAttributes);
        if (i10 < 28) {
            if (arrayList6 == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(arrayList6.size());
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    O o6 = (O) it4.next();
                    CharSequence charSequence = o6.f6319a;
                    String str = o6.f6321c;
                    if (str == null) {
                        if (charSequence != null) {
                            str = "name:" + ((Object) charSequence);
                        } else {
                            str = "";
                        }
                    }
                    arrayList4.add(str);
                }
            }
            if (arrayList4 != null) {
                if (arrayList5 == null) {
                    arrayList5 = arrayList4;
                } else {
                    Y.g gVar = new Y.g(arrayList5.size() + arrayList4.size());
                    gVar.addAll(arrayList4);
                    gVar.addAll(arrayList5);
                    arrayList5 = new ArrayList(gVar);
                }
            }
        }
        if (arrayList5 != null && !arrayList5.isEmpty()) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                this.f6293b.addPerson((String) it5.next());
            }
        }
        if (arrayList7.size() > 0) {
            if (c0764m.f6389y == null) {
                c0764m.f6389y = new Bundle();
            }
            Bundle bundle3 = c0764m.f6389y.getBundle("android.car.EXTENSIONS");
            bundle3 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            int i11 = 0;
            while (i11 < arrayList7.size()) {
                String num = Integer.toString(i11);
                C0758g c0758g2 = (C0758g) arrayList7.get(i11);
                Bundle bundle6 = new Bundle();
                IconCompat a6 = c0758g2.a();
                Bundle bundle7 = c0758g2.f6342a;
                if (a6 != null) {
                    i6 = a6.f();
                } else {
                    i6 = 0;
                }
                bundle6.putInt("icon", i6);
                bundle6.putCharSequence("title", c0758g2.f6349h);
                bundle6.putParcelable("actionIntent", c0758g2.f6350i);
                if (bundle7 != null) {
                    bundle = new Bundle(bundle7);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c0758g2.f6345d);
                bundle6.putBundle("extras", bundle);
                Q[] qArr = c0758g2.f6344c;
                if (qArr == null) {
                    arrayList2 = arrayList6;
                    arrayList3 = arrayList7;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qArr.length];
                    arrayList2 = arrayList6;
                    arrayList3 = arrayList7;
                    int i12 = 0;
                    while (i12 < qArr.length) {
                        Q q6 = qArr[i12];
                        int i13 = i12;
                        Bundle bundle8 = new Bundle();
                        q6.getClass();
                        Q[] qArr2 = qArr;
                        int i14 = i11;
                        bundle8.putString("resultKey", "FlutterLocalNotificationsPluginInputResult");
                        bundle8.putCharSequence("label", q6.f6326a);
                        bundle8.putCharSequenceArray("choices", q6.f6327b);
                        bundle8.putBoolean("allowFreeFormInput", q6.f6328c);
                        bundle8.putBundle("extras", q6.f6329d);
                        HashSet hashSet = q6.f6330e;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList10 = new ArrayList<>(hashSet.size());
                            Iterator it6 = hashSet.iterator();
                            while (it6.hasNext()) {
                                arrayList10.add((String) it6.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList10);
                        }
                        bundleArr[i13] = bundle8;
                        i12 = i13 + 1;
                        qArr = qArr2;
                        i11 = i14;
                    }
                }
                int i15 = i11;
                bundle6.putParcelableArray("remoteInputs", bundleArr);
                bundle6.putBoolean("showsUserInterface", c0758g2.f6346e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(num, bundle6);
                i11 = i15 + 1;
                arrayList6 = arrayList2;
                arrayList7 = arrayList3;
            }
            arrayList = arrayList6;
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (c0764m.f6389y == null) {
                c0764m.f6389y = new Bundle();
            }
            c0764m.f6389y.putBundle("android.car.EXTENSIONS", bundle3);
            this.f6295d.putBundle("android.car.EXTENSIONS", bundle4);
        } else {
            arrayList = arrayList6;
        }
        int i16 = Build.VERSION.SDK_INT;
        this.f6293b.setExtras(c0764m.f6389y);
        this.f6293b.setRemoteInputHistory(null);
        if (i16 >= 26) {
            E2.a.r(this.f6293b);
            E2.a.y(this.f6293b);
            E2.a.z(this.f6293b, c0764m.f6359C);
            E2.a.A(this.f6293b, c0764m.f6360D);
            E2.a.u(this.f6293b, c0764m.f6361E);
            if (c0764m.f6387w) {
                E2.a.s(this.f6293b, c0764m.f6386v);
            }
            if (!TextUtils.isEmpty(c0764m.f6358B)) {
                this.f6293b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i16 >= 28) {
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                O o7 = (O) it7.next();
                Notification.Builder builder2 = this.f6293b;
                o7.getClass();
                AbstractC0747F.a(builder2, AbstractC0747F.u(o7));
            }
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 29) {
            O3.u.i(this.f6293b, c0764m.f6362F);
            O3.u.j(this.f6293b);
        }
        if (i17 >= 36) {
            AbstractC0749H.f(this.f6293b);
        }
        if (c0764m.f6364H) {
            if (this.f6294c.f6384t) {
                this.f6296e = 2;
            } else {
                this.f6296e = 1;
            }
            this.f6293b.setVibrate(null);
            this.f6293b.setSound(null);
            int i18 = notification.defaults & (-4);
            notification.defaults = i18;
            this.f6293b.setDefaults(i18);
            if (i17 >= 26) {
                if (TextUtils.isEmpty(this.f6294c.f6383s)) {
                    this.f6293b.setGroup("silent");
                }
                E2.a.u(this.f6293b, this.f6296e);
            }
        }
    }

    public final void a(C0758g c0758g) {
        Bundle bundle;
        IconCompat a6 = c0758g.a();
        boolean z3 = c0758g.f6345d;
        Bundle bundle2 = c0758g.f6342a;
        Icon icon = null;
        if (a6 != null) {
            icon = a6.h(null);
        }
        Notification.Action.Builder builder = new Notification.Action.Builder(icon, c0758g.f6349h, c0758g.f6350i);
        Q[] qArr = c0758g.f6344c;
        if (qArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[qArr.length];
            for (int i6 = 0; i6 < qArr.length; i6++) {
                Q q6 = qArr[i6];
                q6.getClass();
                RemoteInput.Builder addExtras = new RemoteInput.Builder("FlutterLocalNotificationsPluginInputResult").setLabel(q6.f6326a).setChoices(q6.f6327b).setAllowFreeFormInput(q6.f6328c).addExtras(q6.f6329d);
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it = q6.f6330e.iterator();
                    while (it.hasNext()) {
                        E2.a.p(addExtras, (String) it.next());
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    O3.u.l(addExtras);
                }
                remoteInputArr[i6] = addExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        if (bundle2 != null) {
            bundle = new Bundle(bundle2);
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", z3);
        int i7 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z3);
        bundle.putInt("android.support.action.semanticAction", 0);
        if (i7 >= 28) {
            AbstractC0747F.s(builder);
        }
        if (i7 >= 29) {
            O3.u.k(builder, c0758g.f6347f);
        }
        if (i7 >= 31) {
            AbstractC0748G.d(builder);
        }
        bundle.putBoolean("android.support.action.showsUserInterface", c0758g.f6346e);
        builder.addExtras(bundle);
        this.f6293b.addAction(builder.build());
    }
}
