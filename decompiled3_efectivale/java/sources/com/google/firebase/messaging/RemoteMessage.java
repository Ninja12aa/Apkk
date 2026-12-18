package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new p0();

    /* renamed from: b, reason: collision with root package name */
    Bundle f10974b;

    /* renamed from: e, reason: collision with root package name */
    private Map f10975e;

    /* renamed from: f, reason: collision with root package name */
    private a f10976f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MessagePriority {
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f10977a;

        /* renamed from: b, reason: collision with root package name */
        private final String f10978b;

        /* renamed from: c, reason: collision with root package name */
        private final String[] f10979c;

        /* renamed from: d, reason: collision with root package name */
        private final String f10980d;

        /* renamed from: e, reason: collision with root package name */
        private final String f10981e;

        /* renamed from: f, reason: collision with root package name */
        private final String[] f10982f;

        /* renamed from: g, reason: collision with root package name */
        private final String f10983g;

        /* renamed from: h, reason: collision with root package name */
        private final String f10984h;

        /* renamed from: i, reason: collision with root package name */
        private final String f10985i;

        /* renamed from: j, reason: collision with root package name */
        private final String f10986j;

        /* renamed from: k, reason: collision with root package name */
        private final String f10987k;

        /* renamed from: l, reason: collision with root package name */
        private final String f10988l;

        /* renamed from: m, reason: collision with root package name */
        private final String f10989m;

        /* renamed from: n, reason: collision with root package name */
        private final Uri f10990n;

        /* renamed from: o, reason: collision with root package name */
        private final String f10991o;

        /* renamed from: p, reason: collision with root package name */
        private final Integer f10992p;

        /* renamed from: q, reason: collision with root package name */
        private final Integer f10993q;

        /* renamed from: r, reason: collision with root package name */
        private final Integer f10994r;

        /* renamed from: s, reason: collision with root package name */
        private final int[] f10995s;

        /* renamed from: t, reason: collision with root package name */
        private final Long f10996t;

        /* renamed from: u, reason: collision with root package name */
        private final boolean f10997u;

        /* renamed from: v, reason: collision with root package name */
        private final boolean f10998v;

        /* renamed from: w, reason: collision with root package name */
        private final boolean f10999w;

        /* renamed from: x, reason: collision with root package name */
        private final boolean f11000x;

        /* renamed from: y, reason: collision with root package name */
        private final boolean f11001y;

        /* renamed from: z, reason: collision with root package name */
        private final long[] f11002z;

        private static String[] b(j0 j0Var, String str) {
            Object[] g6 = j0Var.g(str);
            if (g6 == null) {
                return null;
            }
            String[] strArr = new String[g6.length];
            for (int i6 = 0; i6 < g6.length; i6++) {
                strArr[i6] = String.valueOf(g6[i6]);
            }
            return strArr;
        }

        public String a() {
            return this.f10980d;
        }

        public String c() {
            return this.f10977a;
        }

        private a(j0 j0Var) {
            this.f10977a = j0Var.p("gcm.n.title");
            this.f10978b = j0Var.h("gcm.n.title");
            this.f10979c = b(j0Var, "gcm.n.title");
            this.f10980d = j0Var.p("gcm.n.body");
            this.f10981e = j0Var.h("gcm.n.body");
            this.f10982f = b(j0Var, "gcm.n.body");
            this.f10983g = j0Var.p("gcm.n.icon");
            this.f10985i = j0Var.o();
            this.f10986j = j0Var.p("gcm.n.tag");
            this.f10987k = j0Var.p("gcm.n.color");
            this.f10988l = j0Var.p("gcm.n.click_action");
            this.f10989m = j0Var.p("gcm.n.android_channel_id");
            this.f10990n = j0Var.f();
            this.f10984h = j0Var.p("gcm.n.image");
            this.f10991o = j0Var.p("gcm.n.ticker");
            this.f10992p = j0Var.b("gcm.n.notification_priority");
            this.f10993q = j0Var.b("gcm.n.visibility");
            this.f10994r = j0Var.b("gcm.n.notification_count");
            this.f10997u = j0Var.a("gcm.n.sticky");
            this.f10998v = j0Var.a("gcm.n.local_only");
            this.f10999w = j0Var.a("gcm.n.default_sound");
            this.f11000x = j0Var.a("gcm.n.default_vibrate_timings");
            this.f11001y = j0Var.a("gcm.n.default_light_settings");
            this.f10996t = j0Var.j("gcm.n.event_time");
            this.f10995s = j0Var.e();
            this.f11002z = j0Var.q();
        }
    }

    public RemoteMessage(Bundle bundle) {
        this.f10974b = bundle;
    }

    public Map t0() {
        if (this.f10975e == null) {
            this.f10975e = c.a.a(this.f10974b);
        }
        return this.f10975e;
    }

    public a u0() {
        if (this.f10976f == null && j0.t(this.f10974b)) {
            this.f10976f = new a(new j0(this.f10974b));
        }
        return this.f10976f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        p0.c(this, parcel, i6);
    }
}
