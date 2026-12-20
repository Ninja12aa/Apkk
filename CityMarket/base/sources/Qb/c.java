package Qb;

import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p025b9.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: JwtTokenStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LQb/c;", "", "LJ9/a;", "_prefs", "<init>", "(LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f6332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f6333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p104g9.b<Qb.a> f6335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p104g9.b<d> f6336e;

    /* JADX INFO: compiled from: JwtTokenStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQb/a;", "it", "", "invoke", "(LQb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Qb.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6337a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f6337a = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Qb.a aVar) {
            Qb.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.z(this.f6337a);
            return Unit.f31176a;
        }
    }

    public c(@NotNull J9.a _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f6332a = _prefs;
        this.f6333b = new LinkedHashMap();
        this.f6335d = new p104g9.b<>();
        this.f6336e = new p104g9.b<>();
    }

    public final void a() {
        if (this.f6334c) {
            return;
        }
        String strB = this.f6332a.b("OneSignal", "PREFS_OS_JWT_TOKENS", null);
        if (strB != null) {
            try {
                JSONObject jSONObject = new JSONObject(strB);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    LinkedHashMap linkedHashMap = this.f6333b;
                    Intrinsics.c(next);
                    String string = jSONObject.getString(next);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    linkedHashMap.put(next, string);
                }
            } catch (JSONException e10) {
                S9.a.i("JwtTokenStore: failed to parse persisted tokens, starting fresh: " + e10.getMessage(), null);
            }
        }
        this.f6334c = true;
    }

    @Nullable
    public final String b(@NotNull String externalId) {
        String str;
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        synchronized (this.f6333b) {
            a();
            str = (String) this.f6333b.get(externalId);
        }
        return str;
    }

    public final void c(@NotNull String externalId, @Nullable String str) {
        boolean zA;
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        if (str == null) {
            return;
        }
        synchronized (this.f6333b) {
            a();
            zA = Intrinsics.a(this.f6333b.get(externalId), str);
            this.f6333b.put(externalId, str);
            if (!zA) {
                this.f6332a.f("OneSignal", "PREFS_OS_JWT_TOKENS", new JSONObject(I.o(this.f6333b)).toString());
            }
            Unit unit = Unit.f31176a;
        }
        if (zA) {
            return;
        }
        this.f6335d.a(new a(externalId));
    }
}
