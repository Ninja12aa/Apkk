package p238p0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p270r0.c;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f34298A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Bundle f34299B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f34300C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f34301D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Notification f34302E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f34303F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f34304G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f34305H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final c f34306I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f34307J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f34308K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f34309L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final v f34310M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Notification f34311N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f34312O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Icon f34313P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    @Deprecated
    public final ArrayList<String> f34314Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<p> f34316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ArrayList<H> f34317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<p> f34318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f34319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f34320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f34321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f34322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IconCompat f34323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f34324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f34325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34328n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B f34329o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f34330p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CharSequence f34331q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34332r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34333s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34334t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34335u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f34336v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f34337w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f34338x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f34339y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f34340z;

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        private a() {
        }

        public static AudioAttributes a(AudioAttributes.Builder builder) {
            return builder.build();
        }

        public static AudioAttributes.Builder b() {
            return new AudioAttributes.Builder();
        }

        public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
            return builder.setContentType(i10);
        }

        public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
            return builder.setLegacyStreamType(i10);
        }

        public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
            return builder.setUsage(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {
        private b() {
        }

        public static Icon a(Notification notification) {
            return notification.getLargeIcon();
        }

        public static Icon b(Notification notification) {
            return notification.getSmallIcon();
        }
    }

    @Deprecated
    public w(@NonNull Context context) {
        this(context, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0104  */
    public w(@NonNull Context context, @NonNull Notification notification) {
        c cVar;
        v vVarA;
        Bundle bundle;
        String str;
        Bundle bundle2;
        Bundle[] bundleArr;
        Bundle[] bundleArr2;
        ArrayList parcelableArrayList;
        p.a aVar;
        Notification.BubbleMetadata bubbleMetadataB;
        LocusId locusIdD;
        this(context, r.b(notification));
        Bundle bundle3 = notification.extras;
        B bD = B.d(notification);
        this.f34319e = b(notification.extras.getCharSequence("android.title"));
        this.f34320f = b(notification.extras.getCharSequence("android.text"));
        this.f34324j = b(notification.extras.getCharSequence("android.infoText"));
        this.f34330p = b(notification.extras.getCharSequence("android.subText"));
        this.f34331q = b(r.d(notification));
        h(bD);
        this.f34335u = q.e(notification);
        this.f34336v = (notification.flags & 512) != 0;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || (locusIdD = s.d(notification)) == null) {
            cVar = null;
        } else {
            String strB = c.a.b(locusIdD);
            if (TextUtils.isEmpty(strB)) {
                throw new IllegalArgumentException("id cannot be empty");
            }
            cVar = new c(strB);
        }
        this.f34306I = cVar;
        this.f34311N.when = notification.when;
        this.f34327m = notification.extras.getBoolean("android.showWhen");
        this.f34328n = notification.extras.getBoolean("android.showChronometer");
        d(16, (notification.flags & 16) != 0);
        d(8, (notification.flags & 8) != 0);
        d(2, (notification.flags & 2) != 0);
        this.f34338x = (notification.flags & 256) != 0;
        e(notification.largeIcon);
        this.f34304G = r.a(notification);
        this.f34298A = notification.category;
        if (i10 < 29 || (bubbleMetadataB = s.b(notification)) == null) {
            vVarA = null;
        } else if (i10 >= 30) {
            vVarA = v.b.a(bubbleMetadataB);
        } else if (i10 == 29) {
            vVarA = v.a.a(bubbleMetadataB);
        } else {
            vVarA = null;
        }
        this.f34310M = vVarA;
        this.f34325k = notification.number;
        i(notification.tickerText);
        this.f34321g = notification.contentIntent;
        this.f34311N.deleteIntent = notification.deleteIntent;
        PendingIntent pendingIntent = notification.fullScreenIntent;
        boolean z10 = (notification.flags & 128) != 0;
        this.f34322h = pendingIntent;
        d(128, z10);
        Uri uri = notification.sound;
        int i11 = notification.audioStreamType;
        Notification notification2 = this.f34311N;
        notification2.sound = uri;
        notification2.audioStreamType = i11;
        this.f34311N.audioAttributes = a.a(a.d(a.c(a.b(), 4), i11));
        this.f34311N.vibrate = notification.vibrate;
        f(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        c(notification.defaults);
        this.f34326l = notification.priority;
        this.f34300C = notification.color;
        this.f34301D = notification.visibility;
        this.f34302E = notification.publicVersion;
        this.f34337w = q.i(notification);
        this.f34307J = r.f(notification);
        this.f34305H = r.e(notification);
        int i12 = bundle3.getInt("android.progressMax");
        int i13 = bundle3.getInt("android.progress");
        boolean z11 = bundle3.getBoolean("android.progressIndeterminate");
        this.f34332r = i12;
        this.f34333s = i13;
        this.f34334t = z11;
        this.f34309L = i10 >= 29 ? s.a(notification) : false;
        int i14 = notification.icon;
        int i15 = notification.iconLevel;
        Notification notification3 = this.f34311N;
        notification3.icon = i14;
        notification3.iconLevel = i15;
        String str2 = "android.chronometerCountDown";
        String str3 = "android.people";
        String str4 = "android.colorized";
        if (notification.extras == null) {
            str = "invisible_actions";
            bundle = null;
        } else {
            bundle = new Bundle(notification.extras);
            bundle.remove("android.title");
            bundle.remove("android.text");
            bundle.remove("android.infoText");
            bundle.remove("android.subText");
            bundle.remove("android.intent.extra.CHANNEL_ID");
            bundle.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle.remove("android.showWhen");
            bundle.remove("android.progress");
            bundle.remove("android.progressMax");
            bundle.remove("android.progressIndeterminate");
            bundle.remove("android.chronometerCountDown");
            bundle.remove("android.colorized");
            bundle.remove("android.people.list");
            bundle.remove("android.people");
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle4 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle4 != null) {
                Bundle bundle5 = new Bundle(bundle4);
                str = "invisible_actions";
                bundle5.remove(str);
                bundle.putBundle("android.car.EXTENSIONS", bundle5);
            } else {
                str = "invisible_actions";
            }
            if (bD != null) {
                bD.c(bundle);
            }
        }
        String str5 = "android.people.list";
        if (bundle != null) {
            Bundle bundle6 = this.f34299B;
            if (bundle6 == null) {
                this.f34299B = new Bundle(bundle);
            } else {
                bundle6.putAll(bundle);
            }
        }
        this.f34313P = b.b(notification);
        Icon iconA = b.a(notification);
        if (iconA != null) {
            PorterDuff.Mode mode = IconCompat.f14560k;
            this.f34323i = IconCompat.a.a(iconA);
        }
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null && actionArr.length != 0) {
            int length = actionArr.length;
            int i16 = 0;
            while (i16 < length) {
                Notification.Action action = actionArr[i16];
                if (p.a.b.a(action) != null) {
                    Icon iconA2 = p.a.b.a(action);
                    PorterDuff.Mode mode2 = IconCompat.f14560k;
                    aVar = new p.a((IconCompat.a.d(iconA2) == 2 && IconCompat.a.b(iconA2) == 0) ? null : IconCompat.a.a(iconA2), action.title, action.actionIntent);
                } else {
                    aVar = new p.a(action.icon, action.title, action.actionIntent);
                }
                RemoteInput[] remoteInputArrB = p.a.C0432a.b(action);
                if (remoteInputArrB != null && remoteInputArrB.length != 0) {
                    int length2 = remoteInputArrB.length;
                    int i17 = 0;
                    while (i17 < length2) {
                        RemoteInput remoteInput = remoteInputArrB[i17];
                        Notification.Action[] actionArr2 = actionArr;
                        RemoteInput[] remoteInputArr = remoteInputArrB;
                        J.d dVar = new J.d(remoteInput.getResultKey());
                        dVar.f34228d = remoteInput.getLabel();
                        dVar.f34229e = remoteInput.getChoices();
                        dVar.f34230f = remoteInput.getAllowFreeFormInput();
                        Bundle extras = remoteInput.getExtras();
                        int i18 = length;
                        if (extras != null) {
                            dVar.f34227c.putAll(extras);
                        }
                        Set<String> setB = J.b.b(remoteInput);
                        HashSet hashSet = dVar.f34226b;
                        if (setB != null) {
                            for (Iterator<String> it = setB.iterator(); it.hasNext(); it = it) {
                                hashSet.add(it.next());
                            }
                        }
                        int i19 = length2;
                        if (Build.VERSION.SDK_INT >= 29) {
                            dVar.f34231g = J.c.a(remoteInput);
                        }
                        String str6 = str4;
                        String str7 = str2;
                        String str8 = str5;
                        String str9 = str3;
                        J j10 = new J(dVar.f34225a, dVar.f34228d, dVar.f34229e, dVar.f34230f, dVar.f34231g, dVar.f34227c, hashSet);
                        if (aVar.f34274f == null) {
                            aVar.f34274f = new ArrayList<>();
                        }
                        aVar.f34274f.add(j10);
                        i17++;
                        str4 = str6;
                        actionArr = actionArr2;
                        remoteInputArrB = remoteInputArr;
                        length = i18;
                        length2 = i19;
                        str2 = str7;
                        str5 = str8;
                        str3 = str9;
                    }
                }
                Notification.Action[] actionArr3 = actionArr;
                String str10 = str3;
                String str11 = str4;
                String str12 = str2;
                String str13 = str5;
                int i20 = length;
                int i21 = Build.VERSION.SDK_INT;
                aVar.f34272d = p.a.c.a(action);
                if (i21 >= 28) {
                    aVar.f34275g = p.a.d.a(action);
                }
                if (i21 >= 29) {
                    aVar.f34277i = p.a.e.a(action);
                }
                if (i21 >= 31) {
                    aVar.f34278j = p.a.f.a(action);
                }
                Bundle bundleA = p.a.C0432a.a(action);
                if (bundleA != null) {
                    aVar.f34273e.putAll(bundleA);
                }
                this.f34316b.add(aVar.a());
                i16++;
                str4 = str11;
                actionArr = actionArr3;
                length = i20;
                str2 = str12;
                str5 = str13;
                str3 = str10;
            }
        }
        String str14 = str3;
        String str15 = str4;
        String str16 = str2;
        String str17 = str5;
        ArrayList<p> arrayList = new ArrayList();
        Bundle bundle7 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle7 != null && (bundle2 = bundle7.getBundle(str)) != null) {
            for (int i22 = 0; i22 < bundle2.size(); i22++) {
                Bundle bundle8 = bundle2.getBundle(Integer.toString(i22));
                Bundle bundle9 = bundle8.getBundle("extras");
                boolean z12 = bundle9 != null ? bundle9.getBoolean("android.support.allowGeneratedReplies", false) : false;
                int i23 = bundle8.getInt("icon");
                CharSequence charSequence = bundle8.getCharSequence("title");
                PendingIntent pendingIntent2 = (PendingIntent) bundle8.getParcelable("actionIntent");
                Bundle bundle10 = bundle8.getBundle("extras");
                Parcelable[] parcelableArray = bundle8.getParcelableArray("remoteInputs");
                if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
                    bundleArr = (Bundle[]) parcelableArray;
                } else {
                    bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
                    bundle8.putParcelableArray("remoteInputs", bundleArr);
                }
                J[] jArrA = D.a(bundleArr);
                Parcelable[] parcelableArray2 = bundle8.getParcelableArray("dataOnlyRemoteInputs");
                if ((parcelableArray2 instanceof Bundle[]) || parcelableArray2 == null) {
                    bundleArr2 = (Bundle[]) parcelableArray2;
                } else {
                    bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArray2, parcelableArray2.length, Bundle[].class);
                    bundle8.putParcelableArray("dataOnlyRemoteInputs", bundleArr2);
                }
                arrayList.add(new p(i23, charSequence, pendingIntent2, bundle10, jArrA, D.a(bundleArr2), z12, bundle8.getInt("semanticAction"), bundle8.getBoolean("showsUserInterface"), false, false));
            }
        }
        if (!arrayList.isEmpty()) {
            for (p pVar : arrayList) {
                if (pVar != null) {
                    this.f34318d.add(pVar);
                }
            }
        }
        String[] stringArray = notification.extras.getStringArray(str14);
        if (stringArray != null && stringArray.length != 0) {
            for (String str18 : stringArray) {
                if (str18 != null && !str18.isEmpty()) {
                    this.f34314Q.add(str18);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList(str17)) != null && !parcelableArrayList.isEmpty()) {
            Iterator it2 = parcelableArrayList.iterator();
            while (it2.hasNext()) {
                H hA = H.a.a(C0.c.f(it2.next()));
                if (hA != null) {
                    this.f34317c.add(hA);
                }
            }
        }
        if (bundle3.containsKey(str16)) {
            boolean z13 = bundle3.getBoolean(str16);
            if (this.f34299B == null) {
                this.f34299B = new Bundle();
            }
            this.f34299B.putBoolean(str16, z13);
        }
        if (bundle3.containsKey(str15)) {
            this.f34339y = bundle3.getBoolean(str15);
            this.f34340z = true;
        }
    }

    public w(@NonNull Context context, @NonNull String str) {
        this.f34316b = new ArrayList<>();
        this.f34317c = new ArrayList<>();
        this.f34318d = new ArrayList<>();
        this.f34327m = true;
        this.f34338x = false;
        this.f34300C = 0;
        this.f34301D = 0;
        this.f34304G = 0;
        this.f34308K = 0;
        Notification notification = new Notification();
        this.f34311N = notification;
        this.f34315a = context;
        this.f34303F = str;
        notification.when = System.currentTimeMillis();
        this.f34311N.audioStreamType = -1;
        this.f34326l = 0;
        this.f34314Q = new ArrayList<>();
        this.f34309L = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    @NonNull
    public final Notification a() {
        Bundle bundle;
        C c10 = new C(this);
        w wVar = c10.f34180c;
        B b10 = wVar.f34329o;
        if (b10 != null) {
            b10.b(c10);
        }
        Notification notificationBuild = c10.f34179b.build();
        if (b10 != null) {
            wVar.f34329o.getClass();
        }
        if (b10 != null && (bundle = notificationBuild.extras) != null) {
            b10.a(bundle);
        }
        return notificationBuild;
    }

    @NonNull
    public final void c(int i10) {
        Notification notification = this.f34311N;
        notification.defaults = i10;
        if ((i10 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void d(int i10, boolean z10) {
        if (z10) {
            Notification notification = this.f34311N;
            notification.flags = i10 | notification.flags;
        } else {
            Notification notification2 = this.f34311N;
            notification2.flags = (~i10) & notification2.flags;
        }
    }

    @NonNull
    public final void e(Bitmap bitmap) {
        IconCompat iconCompatC;
        if (bitmap == null) {
            iconCompatC = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f34315a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            iconCompatC = IconCompat.c(bitmap);
        }
        this.f34323i = iconCompatC;
    }

    @NonNull
    public final void f(int i10, int i11, int i12) {
        Notification notification = this.f34311N;
        notification.ledARGB = i10;
        notification.ledOnMS = i11;
        notification.ledOffMS = i12;
        notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
    }

    @NonNull
    public final void g(Uri uri) {
        Notification notification = this.f34311N;
        notification.sound = uri;
        notification.audioStreamType = -1;
        AudioAttributes.Builder builderE = a.e(a.c(a.b(), 4), 5);
        this.f34311N.audioAttributes = a.a(builderE);
    }

    @NonNull
    public final void h(B b10) {
        if (this.f34329o != b10) {
            this.f34329o = b10;
            if (b10 != null) {
                b10.g(this);
            }
        }
    }

    @NonNull
    public final void i(CharSequence charSequence) {
        this.f34311N.tickerText = b(charSequence);
    }
}
