package J5;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f3965a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3966b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f3967c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3968d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3969e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f3970f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3971g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3972h;

    /* renamed from: i, reason: collision with root package name */
    public final String f3973i;

    /* renamed from: j, reason: collision with root package name */
    public final String f3974j;

    /* renamed from: k, reason: collision with root package name */
    public final String f3975k;
    public final String l;
    public final String m;

    /* renamed from: n, reason: collision with root package name */
    public final Uri f3976n;

    /* renamed from: o, reason: collision with root package name */
    public final String f3977o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f3978p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f3979q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f3980r;

    public z(E0.x xVar) {
        String[] strArr;
        String[] strArr2;
        this.f3965a = xVar.y("gcm.n.title");
        this.f3966b = xVar.t("gcm.n.title");
        Object[] s5 = xVar.s("gcm.n.title");
        if (s5 == null) {
            strArr = null;
        } else {
            strArr = new String[s5.length];
            for (int i9 = 0; i9 < s5.length; i9++) {
                strArr[i9] = String.valueOf(s5[i9]);
            }
        }
        this.f3967c = strArr;
        this.f3968d = xVar.y("gcm.n.body");
        this.f3969e = xVar.t("gcm.n.body");
        Object[] s9 = xVar.s("gcm.n.body");
        if (s9 == null) {
            strArr2 = null;
        } else {
            strArr2 = new String[s9.length];
            for (int i10 = 0; i10 < s9.length; i10++) {
                strArr2[i10] = String.valueOf(s9[i10]);
            }
        }
        this.f3970f = strArr2;
        this.f3971g = xVar.y("gcm.n.icon");
        String y8 = xVar.y("gcm.n.sound2");
        this.f3973i = TextUtils.isEmpty(y8) ? xVar.y("gcm.n.sound") : y8;
        this.f3974j = xVar.y("gcm.n.tag");
        this.f3975k = xVar.y("gcm.n.color");
        this.l = xVar.y("gcm.n.click_action");
        this.m = xVar.y("gcm.n.android_channel_id");
        String y9 = xVar.y("gcm.n.link_android");
        y9 = TextUtils.isEmpty(y9) ? xVar.y("gcm.n.link") : y9;
        this.f3976n = TextUtils.isEmpty(y9) ? null : Uri.parse(y9);
        this.f3972h = xVar.y("gcm.n.image");
        this.f3977o = xVar.y("gcm.n.ticker");
        this.f3978p = xVar.p("gcm.n.notification_priority");
        this.f3979q = xVar.p("gcm.n.visibility");
        this.f3980r = xVar.p("gcm.n.notification_count");
        xVar.n("gcm.n.sticky");
        xVar.n("gcm.n.local_only");
        xVar.n("gcm.n.default_sound");
        xVar.n("gcm.n.default_vibrate_timings");
        xVar.n("gcm.n.default_light_settings");
        xVar.v();
        xVar.r();
        xVar.A();
    }
}
