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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new o0();

    /* renamed from: b, reason: collision with root package name */
    Bundle f10974b;

    /* renamed from: e, reason: collision with root package name */
    private Map f10975e;

    /* renamed from: f, reason: collision with root package name */
    private a f10976f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MessagePriority {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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

        private static String[] b(i0 i0Var, String str) {
            Object[] g6 = i0Var.g(str);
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

        private a(i0 i0Var) {
            this.f10977a = i0Var.p("gcm.n.title");
            this.f10978b = i0Var.h("gcm.n.title");
            this.f10979c = b(i0Var, "gcm.n.title");
            this.f10980d = i0Var.p("gcm.n.body");
            this.f10981e = i0Var.h("gcm.n.body");
            this.f10982f = b(i0Var, "gcm.n.body");
            this.f10983g = i0Var.p("gcm.n.icon");
            this.f10985i = i0Var.o();
            this.f10986j = i0Var.p("gcm.n.tag");
            this.f10987k = i0Var.p("gcm.n.color");
            this.f10988l = i0Var.p("gcm.n.click_action");
            this.f10989m = i0Var.p("gcm.n.android_channel_id");
            this.f10990n = i0Var.f();
            this.f10984h = i0Var.p("gcm.n.image");
            this.f10991o = i0Var.p("gcm.n.ticker");
            this.f10992p = i0Var.b("gcm.n.notification_priority");
            this.f10993q = i0Var.b("gcm.n.visibility");
            this.f10994r = i0Var.b("gcm.n.notification_count");
            this.f10997u = i0Var.a("gcm.n.sticky");
            this.f10998v = i0Var.a("gcm.n.local_only");
            this.f10999w = i0Var.a("gcm.n.default_sound");
            this.f11000x = i0Var.a("gcm.n.default_vibrate_timings");
            this.f11001y = i0Var.a("gcm.n.default_light_settings");
            this.f10996t = i0Var.j("gcm.n.event_time");
            this.f10995s = i0Var.e();
            this.f11002z = i0Var.q();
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

    public String u0() {
        return this.f10974b.getString("from");
    }

    public a v0() {
        if (this.f10976f == null && i0.t(this.f10974b)) {
            this.f10976f = new a(new i0(this.f10974b));
        }
        return this.f10976f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        o0.c(this, parcel, i6);
    }
}
