package O3;

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f3263a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3264b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f3265c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3266d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3267e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f3268f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3269g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3270h;

    /* renamed from: i, reason: collision with root package name */
    public final String f3271i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final String f3272k;

    /* renamed from: l, reason: collision with root package name */
    public final String f3273l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3274m;

    /* renamed from: n, reason: collision with root package name */
    public final Uri f3275n;

    /* renamed from: o, reason: collision with root package name */
    public final String f3276o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f3277p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f3278q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f3279r;

    public v(Q3.c cVar) {
        String[] strArr;
        String[] strArr2;
        this.f3263a = cVar.x("gcm.n.title");
        this.f3264b = cVar.u("gcm.n.title");
        Object[] t6 = cVar.t("gcm.n.title");
        if (t6 == null) {
            strArr = null;
        } else {
            strArr = new String[t6.length];
            for (int i6 = 0; i6 < t6.length; i6++) {
                strArr[i6] = String.valueOf(t6[i6]);
            }
        }
        this.f3265c = strArr;
        this.f3266d = cVar.x("gcm.n.body");
        this.f3267e = cVar.u("gcm.n.body");
        Object[] t7 = cVar.t("gcm.n.body");
        if (t7 == null) {
            strArr2 = null;
        } else {
            strArr2 = new String[t7.length];
            for (int i7 = 0; i7 < t7.length; i7++) {
                strArr2[i7] = String.valueOf(t7[i7]);
            }
        }
        this.f3268f = strArr2;
        this.f3269g = cVar.x("gcm.n.icon");
        String x6 = cVar.x("gcm.n.sound2");
        this.f3271i = TextUtils.isEmpty(x6) ? cVar.x("gcm.n.sound") : x6;
        this.j = cVar.x("gcm.n.tag");
        this.f3272k = cVar.x("gcm.n.color");
        this.f3273l = cVar.x("gcm.n.click_action");
        this.f3274m = cVar.x("gcm.n.android_channel_id");
        String x7 = cVar.x("gcm.n.link_android");
        x7 = TextUtils.isEmpty(x7) ? cVar.x("gcm.n.link") : x7;
        this.f3275n = TextUtils.isEmpty(x7) ? null : Uri.parse(x7);
        this.f3270h = cVar.x("gcm.n.image");
        this.f3276o = cVar.x("gcm.n.ticker");
        this.f3277p = cVar.q("gcm.n.notification_priority");
        this.f3278q = cVar.q("gcm.n.visibility");
        this.f3279r = cVar.q("gcm.n.notification_count");
        cVar.o("gcm.n.sticky");
        cVar.o("gcm.n.local_only");
        cVar.o("gcm.n.default_sound");
        cVar.o("gcm.n.default_vibrate_timings");
        cVar.o("gcm.n.default_light_settings");
        cVar.v();
        cVar.s();
        cVar.y();
    }
}
