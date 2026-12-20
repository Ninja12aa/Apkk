package p238p0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f34258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f34259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J[] f34260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public final int f34265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f34266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PendingIntent f34267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f34268k;

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IconCompat f34269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f34270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PendingIntent f34271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f34272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f34273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ArrayList<J> f34274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f34275g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f34276h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f34277i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f34278j;

        /* JADX INFO: renamed from: p0.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class C0432a {
            private C0432a() {
            }

            public static Bundle a(Notification.Action action) {
                return action.getExtras();
            }

            public static RemoteInput[] b(Notification.Action action) {
                return action.getRemoteInputs();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class b {
            private b() {
            }

            public static Icon a(Notification.Action action) {
                return action.getIcon();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class c {
            private c() {
            }

            public static boolean a(Notification.Action action) {
                return action.getAllowGeneratedReplies();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class d {
            private d() {
            }

            public static int a(Notification.Action action) {
                return action.getSemanticAction();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class e {
            private e() {
            }

            public static boolean a(Notification.Action action) {
                return action.isContextual();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class f {
            private f() {
            }

            public static boolean a(Notification.Action action) {
                return action.isAuthenticationRequired();
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
        }

        private a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, @NonNull Bundle bundle, J[] jArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f34272d = true;
            this.f34276h = true;
            this.f34269a = iconCompat;
            this.f34270b = w.b(charSequence);
            this.f34271c = pendingIntent;
            this.f34273e = bundle;
            this.f34274f = jArr == null ? null : new ArrayList<>(Arrays.asList(jArr));
            this.f34272d = z10;
            this.f34275g = i10;
            this.f34276h = z11;
            this.f34277i = z12;
            this.f34278j = z13;
        }

        public a(@NonNull p pVar) {
            this(pVar.a(), pVar.f34266i, pVar.f34267j, new Bundle(pVar.f34258a), pVar.f34260c, pVar.f34261d, pVar.f34263f, pVar.f34262e, pVar.f34264g, pVar.f34268k);
        }

        @NonNull
        public final p a() {
            CharSequence[] charSequenceArr;
            Set<String> set;
            if (this.f34277i && this.f34271c == null) {
                throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList<J> arrayList3 = this.f34274f;
            if (arrayList3 != null) {
                for (J j10 : arrayList3) {
                    if (j10.f34221d || (!((charSequenceArr = j10.f34220c) == null || charSequenceArr.length == 0) || (set = j10.f34224g) == null || set.isEmpty())) {
                        arrayList2.add(j10);
                    } else {
                        arrayList.add(j10);
                    }
                }
            }
            return new p(this.f34269a, this.f34270b, this.f34271c, this.f34273e, arrayList2.isEmpty() ? null : (J[]) arrayList2.toArray(new J[arrayList2.size()]), arrayList.isEmpty() ? null : (J[]) arrayList.toArray(new J[arrayList.size()]), this.f34272d, this.f34275g, this.f34276h, this.f34277i, this.f34278j);
        }
    }

    public p(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent);
    }

    public p(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, J[] jArr, J[] jArr2, boolean z10, int i11, boolean z11, boolean z12, boolean z13) {
        this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent, bundle, jArr, jArr2, z10, i11, z11, z12, z13);
    }

    public p(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), (J[]) null, (J[]) null, true, 0, true, false, false);
    }

    public p(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, J[] jArr, J[] jArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
        this.f34262e = true;
        this.f34259b = iconCompat;
        if (iconCompat != null) {
            int i11 = iconCompat.f14561a;
            if ((i11 == -1 ? IconCompat.a.d(iconCompat.f14562b) : i11) == 2) {
                this.f34265h = iconCompat.e();
            }
        }
        this.f34266i = w.b(charSequence);
        this.f34267j = pendingIntent;
        this.f34258a = bundle == null ? new Bundle() : bundle;
        this.f34260c = jArr;
        this.f34261d = z10;
        this.f34263f = i10;
        this.f34262e = z11;
        this.f34264g = z12;
        this.f34268k = z13;
    }

    public final IconCompat a() {
        int i10;
        if (this.f34259b == null && (i10 = this.f34265h) != 0) {
            this.f34259b = IconCompat.d(null, "", i10);
        }
        return this.f34259b;
    }
}
