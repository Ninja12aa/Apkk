package Ka;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.onesignal.common.threading.O;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Notification.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0016\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\r¨\u0006\u000f"}, d2 = {"LKa/c;", "", "Lorg/json/JSONObject;", "payload", "LN9/a;", CrashHianalyticsData.TIME, "<init>", "(Lorg/json/JSONObject;LN9/a;)V", "", "groupedNotifications", "jsonPayload", "", "androidNotificationId", "(Ljava/util/List;Lorg/json/JSONObject;ILN9/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements Ha.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public final String f4298A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final O<Boolean> f4299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final List<c> f4300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f4302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f4303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f4304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f4305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f4306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final JSONObject f4307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f4308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f4309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f4310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final String f4311m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final String f4312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f4313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f4314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4315q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final String f4316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final String f4317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public ArrayList f4318t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public final String f4319u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final Ha.a f4320v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final String f4321w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4322x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f4323y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4324z;

    /* JADX INFO: compiled from: Notification.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKa/c$a;", "LHa/b;", "", "id", "text", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Ha.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f4325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f4326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f4327c;

        public a() {
            this(null, null, null, 7, null);
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f4325a = str;
            this.f4326b = str2;
            this.f4327c = str3;
        }

        public /* synthetic */ a(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }

        @Override // Ha.b
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF4326b() {
            return this.f4326b;
        }

        @Override // Ha.b
        @Nullable
        /* JADX INFO: renamed from: getIcon, reason: from getter */
        public final String getF4327c() {
            return this.f4327c;
        }

        @Override // Ha.b
        @Nullable
        /* JADX INFO: renamed from: getId, reason: from getter */
        public final String getF4325a() {
            return this.f4325a;
        }
    }

    public c(@Nullable List<c> list, @NotNull JSONObject jsonObject, int i10, @NotNull N9.a time) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonPayload");
        Intrinsics.checkNotNullParameter(time, "time");
        this.f4299a = new O<>();
        this.f4315q = 1;
        this.f4298A = "";
        try {
            Ya.e.f10116a.getClass();
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            JSONObject jSONObject = new JSONObject(jsonObject.optString("custom"));
            long jB = time.b();
            if (jsonObject.has("google.ttl")) {
                this.f4323y = jsonObject.optLong("google.sent_time", jB) / ((long) 1000);
                this.f4324z = jsonObject.optInt("google.ttl", 259200);
            } else if (jsonObject.has("hms.ttl")) {
                this.f4323y = jsonObject.optLong("hms.sent_time", jB) / ((long) 1000);
                this.f4324z = jsonObject.optInt("hms.ttl", 259200);
            } else {
                this.f4323y = jB / ((long) 1000);
                this.f4324z = 259200;
            }
            this.f4302d = p041c9.h.i("i", jSONObject);
            this.f4304f = p041c9.h.i("ti", jSONObject);
            this.f4303e = p041c9.h.i("tn", jSONObject);
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            this.f4298A = string;
            this.f4307i = p041c9.h.g("a", jSONObject);
            this.f4312n = p041c9.h.i("u", jSONObject);
            this.f4306h = p041c9.h.i("alert", jsonObject);
            this.f4305g = p041c9.h.i("title", jsonObject);
            this.f4308j = p041c9.h.i("sicon", jsonObject);
            this.f4310l = p041c9.h.i("bicon", jsonObject);
            this.f4309k = p041c9.h.i("licon", jsonObject);
            this.f4313o = p041c9.h.i("sound", jsonObject);
            this.f4316r = p041c9.h.i("grp", jsonObject);
            this.f4317s = p041c9.h.i("grp_msg", jsonObject);
            this.f4311m = p041c9.h.i("bgac", jsonObject);
            this.f4314p = p041c9.h.i("ledc", jsonObject);
            String strI = p041c9.h.i("vis", jsonObject);
            if (strI != null) {
                this.f4315q = Integer.parseInt(strI);
            }
            this.f4319u = p041c9.h.i("from", jsonObject);
            this.f4322x = jsonObject.optInt("pri", 0);
            String strI2 = p041c9.h.i("collapse_key", jsonObject);
            if (!"do_not_collapse".equals(strI2)) {
                this.f4321w = strI2;
            }
            try {
                u();
            } catch (Throwable th) {
                S9.a.c("Error assigning OSNotificationReceivedEvent.actionButtons values!", th);
            }
            try {
                String strI3 = p041c9.h.i("bg_img", jsonObject);
                if (strI3 != null) {
                    JSONObject jSONObject2 = new JSONObject(strI3);
                    this.f4320v = new Ha.a(p041c9.h.i("img", jSONObject2), p041c9.h.i("tc", jSONObject2), p041c9.h.i("bc", jSONObject2));
                }
            } catch (Throwable th2) {
                S9.a.c("Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th2);
            }
        } catch (Throwable th3) {
            S9.a.c("Error assigning OSNotificationReceivedEvent payload values!", th3);
        }
        this.f4300b = list;
        this.f4301c = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull JSONObject payload, @NotNull N9.a time) {
        this(null, payload, 0, time);
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(time, "time");
    }

    @Override // Ha.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF4322x() {
        return this.f4322x;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF4302d() {
        return this.f4302d;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final JSONObject getF4307i() {
        return this.f4307i;
    }

    @Override // Ha.c
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF4315q() {
        return this.f4315q;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF4316r() {
        return this.f4316r;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF4312n() {
        return this.f4312n;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF4311m() {
        return this.f4311m;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: getBody, reason: from getter */
    public final String getF4306h() {
        return this.f4306h;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public final String getF4305g() {
        return this.f4305g;
    }

    @Override // Ha.c
    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getF4301c() {
        return this.f4301c;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF4309k() {
        return this.f4309k;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getF4313o() {
        return this.f4313o;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getF4319u() {
        return this.f4319u;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getF4317s() {
        return this.f4317s;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF4308j() {
        return this.f4308j;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getF4310l() {
        return this.f4310l;
    }

    @Override // Ha.c
    @Nullable
    public final List<c> o() {
        return this.f4300b;
    }

    @Override // Ha.c
    @Nullable
    public final List<Ha.b> p() {
        return this.f4318t;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getF4321w() {
        return this.f4321w;
    }

    @Override // Ha.c
    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getF4314p() {
        return this.f4314p;
    }

    @Override // Ha.c
    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getF4298A() {
        return this.f4298A;
    }

    public final void t() {
        this.f4299a.b(Boolean.TRUE);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OSNotification{notificationExtender=null, groupedNotifications=");
        sb2.append(this.f4300b);
        sb2.append(", androidNotificationId=");
        sb2.append(this.f4301c);
        sb2.append(", notificationId='");
        sb2.append(this.f4302d);
        sb2.append("', templateName='");
        sb2.append(this.f4303e);
        sb2.append("', templateId='");
        sb2.append(this.f4304f);
        sb2.append("', title='");
        sb2.append(this.f4305g);
        sb2.append("', body='");
        sb2.append(this.f4306h);
        sb2.append("', additionalData=");
        sb2.append(this.f4307i);
        sb2.append(", smallIcon='");
        sb2.append(this.f4308j);
        sb2.append("', largeIcon='");
        sb2.append(this.f4309k);
        sb2.append("', bigPicture='");
        sb2.append(this.f4310l);
        sb2.append("', smallIconAccentColor='");
        sb2.append(this.f4311m);
        sb2.append("', launchURL='");
        sb2.append(this.f4312n);
        sb2.append("', sound='");
        sb2.append(this.f4313o);
        sb2.append("', ledColor='");
        sb2.append(this.f4314p);
        sb2.append("', lockScreenVisibility=");
        sb2.append(this.f4315q);
        sb2.append(", groupKey='");
        sb2.append(this.f4316r);
        sb2.append("', groupMessage='");
        sb2.append(this.f4317s);
        sb2.append("', actionButtons=");
        sb2.append(this.f4318t);
        sb2.append(", fromProjectNumber='");
        sb2.append(this.f4319u);
        sb2.append("', backgroundImageLayout=");
        sb2.append(this.f4320v);
        sb2.append(", collapseId='");
        sb2.append(this.f4321w);
        sb2.append("', priority=");
        sb2.append(this.f4322x);
        sb2.append(", rawPayload='");
        return p246p8.a.h(this.f4298A, "'}", sb2);
    }

    public final void u() throws JSONException {
        JSONObject jSONObject = this.f4307i;
        if (jSONObject == null || !jSONObject.has("actionButtons")) {
            return;
        }
        JSONObject jSONObject2 = this.f4307i;
        Intrinsics.c(jSONObject2);
        JSONArray jSONArray = jSONObject2.getJSONArray("actionButtons");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
            Intrinsics.c(jSONObject3);
            arrayList.add(new a(p041c9.h.i("id", jSONObject3), p041c9.h.i("text", jSONObject3), p041c9.h.i("icon", jSONObject3)));
        }
        this.f4318t = arrayList;
        JSONObject jSONObject4 = this.f4307i;
        Intrinsics.c(jSONObject4);
        jSONObject4.remove("actionId");
        JSONObject jSONObject5 = this.f4307i;
        Intrinsics.c(jSONObject5);
        jSONObject5.remove("actionButtons");
    }
}
