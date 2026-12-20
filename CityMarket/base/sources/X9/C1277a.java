package X9;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.onesignal.inAppMessages.internal.Trigger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InAppMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nB7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0013¨\u0006\u0015"}, d2 = {"LX9/a;", "LW9/a;", "", "messageId", "LN9/a;", CrashHianalyticsData.TIME, "<init>", "(Ljava/lang/String;LN9/a;)V", "", "isPreview", "(ZLN9/a;)V", "", "clickIds", "displayedInSession", "LX9/h;", "redisplayStats", "(Ljava/lang/String;Ljava/util/Set;ZLX9/h;LN9/a;)V", "Lorg/json/JSONObject;", "json", "(Lorg/json/JSONObject;LN9/a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C1277a implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f9626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f9627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f9628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f9629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f9630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Date f9634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f9636l;

    /* JADX INFO: renamed from: X9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppMessage.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"LX9/a$a;", "", "<init>", "()V", "", "DISPLAY_DURATION", "Ljava/lang/String;", "END_TIME", "HAS_LIQUID", "IAM_ID", "IAM_REDISPLAY_STATS", "IAM_TRIGGERS", "IAM_VARIANTS", "ID", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0131a {
        private C0131a() {
        }

        public /* synthetic */ C0131a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0131a(null);
    }

    public C1277a(@NotNull String messageId, @NotNull N9.a time) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(time, "time");
        this.f9625a = messageId;
        this.f9626b = I.f();
        this.f9627c = EmptyList.f31207a;
        this.f9628d = new LinkedHashSet();
        this.f9629e = new h(time);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1277a(@NotNull String messageId, @NotNull Set<String> clickIds, boolean z10, @NotNull h redisplayStats, @NotNull N9.a time) {
        this(messageId, time);
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(clickIds, "clickIds");
        Intrinsics.checkNotNullParameter(redisplayStats, "redisplayStats");
        Intrinsics.checkNotNullParameter(time, "time");
        this.f9628d = CollectionsKt.k0(clickIds);
        this.f9631g = z10;
        this.f9629e = redisplayStats;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1277a(@NotNull JSONObject json, @NotNull N9.a time) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(time, "time");
        String string = json.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this(string, time);
        JSONObject jSONObject = json.getJSONObject("variants");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            HashMap map2 = new HashMap();
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.c(next2);
                String string2 = jSONObject2.getString(next2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                map2.put(next2, string2);
            }
            Intrinsics.c(next);
            map.put(next, map2);
        }
        this.f9626b = map;
        JSONArray jSONArray = json.getJSONArray("triggers");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i10);
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                arrayList2.add(new Trigger(jSONObject3));
            }
            arrayList.add(arrayList2);
        }
        this.f9627c = arrayList;
        Date date = null;
        try {
            String string3 = json.getString("end_time");
            Intrinsics.c(string3);
            if (!string3.equals("null")) {
                try {
                    p041c9.b.f16539a.getClass();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    date = simpleDateFormat.parse(string3);
                } catch (ParseException e10) {
                    e10.printStackTrace();
                }
            }
        } catch (JSONException unused) {
        }
        this.f9634j = date;
        if (json.has("has_liquid")) {
            this.f9636l = json.getBoolean("has_liquid");
        }
        if (json.has("redisplay")) {
            JSONObject jSONObject4 = json.getJSONObject("redisplay");
            Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
            this.f9629e = new h(jSONObject4, time);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1277a(boolean z10, @NotNull N9.a time) {
        this("", time);
        Intrinsics.checkNotNullParameter(time, "time");
        this.f9635k = z10;
    }

    @Override // W9.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF9625a() {
        return this.f9625a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1277a.class.equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.a(this.f9625a, ((C1277a) obj).f9625a);
    }

    public final int hashCode() {
        return this.f9625a.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OSInAppMessage{messageId='");
        sb2.append(this.f9625a);
        sb2.append("', variants=");
        sb2.append(this.f9626b);
        sb2.append(", triggers=");
        sb2.append(this.f9627c);
        sb2.append(", clickedClickIds=");
        sb2.append(this.f9628d);
        sb2.append(", redisplayStats=");
        sb2.append(this.f9629e);
        sb2.append(", displayDuration=");
        sb2.append(this.f9630f);
        sb2.append(", displayedInSession=");
        sb2.append(this.f9631g);
        sb2.append(", triggerChanged=");
        sb2.append(this.f9632h);
        sb2.append(", actionTaken=");
        sb2.append(this.f9633i);
        sb2.append(", isPreview=");
        sb2.append(this.f9635k);
        sb2.append(", endTime=");
        sb2.append(this.f9634j);
        sb2.append(", hasLiquid=");
        return p183l7.i.j(sb2, this.f9636l, '}');
    }
}
