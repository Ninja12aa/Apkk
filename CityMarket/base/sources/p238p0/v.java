package p238p0;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f34284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f34285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IconCompat f34286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34290g;

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        private a() {
        }

        public static v a(Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                return null;
            }
            PendingIntent intent = bubbleMetadata.getIntent();
            Icon icon = bubbleMetadata.getIcon();
            PorterDuff.Mode mode = IconCompat.f14560k;
            c cVar = new c(intent, IconCompat.a.a(icon));
            cVar.b(1, bubbleMetadata.getAutoExpandBubble());
            cVar.f34296f = bubbleMetadata.getDeleteIntent();
            cVar.b(2, bubbleMetadata.isNotificationSuppressed());
            if (bubbleMetadata.getDesiredHeight() != 0) {
                cVar.f34293c = Math.max(bubbleMetadata.getDesiredHeight(), 0);
                cVar.f34294d = 0;
            }
            if (bubbleMetadata.getDesiredHeightResId() != 0) {
                cVar.f34294d = bubbleMetadata.getDesiredHeightResId();
                cVar.f34293c = 0;
            }
            return cVar.a();
        }

        public static Notification.BubbleMetadata b(v vVar) {
            PendingIntent pendingIntent;
            if (vVar == null || (pendingIntent = vVar.f34284a) == null) {
                return null;
            }
            Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder();
            IconCompat iconCompat = vVar.f34286c;
            iconCompat.getClass();
            Notification.BubbleMetadata.Builder suppressNotification = builder.setIcon(IconCompat.a.g(iconCompat, null)).setIntent(pendingIntent).setDeleteIntent(vVar.f34285b).setAutoExpandBubble((vVar.f34289f & 1) != 0).setSuppressNotification((vVar.f34289f & 2) != 0);
            int i10 = vVar.f34287d;
            if (i10 != 0) {
                suppressNotification.setDesiredHeight(i10);
            }
            int i11 = vVar.f34288e;
            if (i11 != 0) {
                suppressNotification.setDesiredHeightResId(i11);
            }
            return suppressNotification.build();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {
        private b() {
        }

        public static v a(Notification.BubbleMetadata bubbleMetadata) {
            c cVar;
            if (bubbleMetadata == null) {
                return null;
            }
            if (bubbleMetadata.getShortcutId() != null) {
                cVar = new c(bubbleMetadata.getShortcutId());
            } else {
                PendingIntent intent = bubbleMetadata.getIntent();
                Icon icon = bubbleMetadata.getIcon();
                PorterDuff.Mode mode = IconCompat.f14560k;
                cVar = new c(intent, IconCompat.a.a(icon));
            }
            cVar.b(1, bubbleMetadata.getAutoExpandBubble());
            cVar.f34296f = bubbleMetadata.getDeleteIntent();
            cVar.b(2, bubbleMetadata.isNotificationSuppressed());
            if (bubbleMetadata.getDesiredHeight() != 0) {
                cVar.f34293c = Math.max(bubbleMetadata.getDesiredHeight(), 0);
                cVar.f34294d = 0;
            }
            if (bubbleMetadata.getDesiredHeightResId() != 0) {
                cVar.f34294d = bubbleMetadata.getDesiredHeightResId();
                cVar.f34293c = 0;
            }
            return cVar.a();
        }

        public static Notification.BubbleMetadata b(v vVar) {
            Notification.BubbleMetadata.Builder builder;
            if (vVar == null) {
                return null;
            }
            String str = vVar.f34290g;
            if (str != null) {
                builder = new Notification.BubbleMetadata.Builder(str);
            } else {
                IconCompat iconCompat = vVar.f34286c;
                iconCompat.getClass();
                builder = new Notification.BubbleMetadata.Builder(vVar.f34284a, IconCompat.a.g(iconCompat, null));
            }
            builder.setDeleteIntent(vVar.f34285b).setAutoExpandBubble((vVar.f34289f & 1) != 0).setSuppressNotification((vVar.f34289f & 2) != 0);
            int i10 = vVar.f34287d;
            if (i10 != 0) {
                builder.setDesiredHeight(i10);
            }
            int i11 = vVar.f34288e;
            if (i11 != 0) {
                builder.setDesiredHeightResId(i11);
            }
            return builder.build();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PendingIntent f34291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IconCompat f34292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f34294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f34295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PendingIntent f34296f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f34297g;

        @Deprecated
        public c() {
        }

        public c(@NonNull PendingIntent pendingIntent, @NonNull IconCompat iconCompat) {
            if (pendingIntent == null) {
                throw new NullPointerException("Bubble requires non-null pending intent");
            }
            if (iconCompat == null) {
                throw new NullPointerException("Bubbles require non-null icon");
            }
            this.f34291a = pendingIntent;
            this.f34292b = iconCompat;
        }

        public c(@NonNull String str) {
            if (TextUtils.isEmpty(str)) {
                throw new NullPointerException("Bubble requires a non-null shortcut id");
            }
            this.f34297g = str;
        }

        @NonNull
        public final v a() {
            String str = this.f34297g;
            if (str == null && this.f34291a == null) {
                throw new NullPointerException("Must supply pending intent or shortcut to bubble");
            }
            if (str == null && this.f34292b == null) {
                throw new NullPointerException("Must supply an icon or shortcut for the bubble");
            }
            v vVar = new v(this.f34291a, this.f34296f, this.f34292b, this.f34293c, this.f34294d, this.f34295e, str);
            vVar.f34289f = this.f34295e;
            return vVar;
        }

        @NonNull
        public final void b(int i10, boolean z10) {
            if (z10) {
                this.f34295e = i10 | this.f34295e;
            } else {
                this.f34295e = (~i10) & this.f34295e;
            }
        }
    }

    private v(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i10, int i11, int i12, String str) {
        this.f34284a = pendingIntent;
        this.f34286c = iconCompat;
        this.f34287d = i10;
        this.f34288e = i11;
        this.f34285b = pendingIntent2;
        this.f34289f = i12;
        this.f34290g = str;
    }
}
