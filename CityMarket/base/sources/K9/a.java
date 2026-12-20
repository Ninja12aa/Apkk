package K9;

import android.content.SharedPreferences;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.N;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: PreferencesService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LK9/a;", "LJ9/a;", "LM9/b;", "Ln9/e;", "_applicationService", "LN9/a;", "_time", "<init>", "(Ln9/e;LN9/a;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements J9.a, M9.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f4288f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f4289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f4290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f4291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final N f4292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f4293e;

    /* JADX INFO: renamed from: K9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferencesService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LK9/a$a;", "", "<init>", "()V", "", "WRITE_CALL_DELAY_TO_BUFFER_MS", "I", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0054a {
        private C0054a() {
        }

        public /* synthetic */ C0054a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0054a(null);
    }

    public a(@NotNull e _applicationService, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f4289a = _applicationService;
        this.f4290b = _time;
        this.f4291c = I.h(new Pair("OneSignal", new LinkedHashMap()), new Pair("GTPlayerPurchases", new LinkedHashMap()));
        this.f4292d = new N();
    }

    @Override // J9.a
    @Nullable
    public final Boolean a(@NotNull String store, @NotNull String key, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        return (Boolean) i(store, key, Boolean.TYPE, bool);
    }

    @Override // J9.a
    @Nullable
    public final String b(@NotNull String store, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) i(store, key, String.class, str);
    }

    @Override // J9.a
    @Nullable
    public final Long c(@NotNull String key, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter("OneSignal", "store");
        Intrinsics.checkNotNullParameter(key, "key");
        return (Long) i("OneSignal", key, Long.TYPE, l9);
    }

    @Override // J9.a
    public final void d(@Nullable LinkedHashSet linkedHashSet, @NotNull String key) throws Exception {
        Intrinsics.checkNotNullParameter("OneSignal", "store");
        Intrinsics.checkNotNullParameter(key, "key");
        j("OneSignal", key, linkedHashSet);
    }

    @Override // J9.a
    public final void e(@NotNull String key, @Nullable Long l9) throws Exception {
        Intrinsics.checkNotNullParameter("OneSignal", "store");
        Intrinsics.checkNotNullParameter(key, "key");
        j("OneSignal", key, l9);
    }

    @Override // J9.a
    public final void f(@NotNull String store, @NotNull String key, @Nullable String str) throws Exception {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        j(store, key, str);
    }

    @Override // J9.a
    @Nullable
    public final Set g(@NotNull String key) {
        Intrinsics.checkNotNullParameter("OneSignal", "store");
        Intrinsics.checkNotNullParameter(key, "key");
        return (Set) i("OneSignal", key, Set.class, null);
    }

    @Override // J9.a
    public final void h(@NotNull String store, @NotNull String key, @Nullable Boolean bool) throws Exception {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        j(store, key, bool);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public final Object i(String str, String str2, Class<?> cls, Object obj) throws Exception {
        SharedPreferences sharedPreferences;
        if (!this.f4291c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f4291c.get(str);
        Intrinsics.c(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            Object obj3 = map.get(str2);
            if (obj3 == null && !map.containsKey(str2)) {
                Unit unit = Unit.f31176a;
                synchronized (this) {
                    try {
                        sharedPreferences = this.f4289a.f().getSharedPreferences(str, 0);
                    } catch (Throwable unused) {
                        sharedPreferences = null;
                    }
                }
                if (sharedPreferences != null) {
                    try {
                        if (Intrinsics.a(cls, String.class)) {
                            return sharedPreferences.getString(str2, (String) obj);
                        }
                        if (Intrinsics.a(cls, Boolean.TYPE)) {
                            Boolean bool = (Boolean) obj;
                            return Boolean.valueOf(sharedPreferences.getBoolean(str2, bool != null ? bool.booleanValue() : false));
                        }
                        if (Intrinsics.a(cls, Integer.TYPE)) {
                            Integer num = (Integer) obj;
                            return Integer.valueOf(sharedPreferences.getInt(str2, num != null ? num.intValue() : 0));
                        }
                        if (Intrinsics.a(cls, Long.TYPE)) {
                            Long l9 = (Long) obj;
                            return Long.valueOf(sharedPreferences.getLong(str2, l9 != null ? l9.longValue() : 0L));
                        }
                        if (Intrinsics.a(cls, Set.class)) {
                            return sharedPreferences.getStringSet(str2, (Set) obj);
                        }
                        return null;
                    } catch (Exception unused2) {
                    }
                }
                if (Intrinsics.a(cls, String.class)) {
                    return (String) obj;
                }
                if (Intrinsics.a(cls, Boolean.TYPE)) {
                    Boolean bool2 = (Boolean) obj;
                    return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                }
                if (Intrinsics.a(cls, Integer.TYPE)) {
                    Integer num2 = (Integer) obj;
                    return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                }
                if (Intrinsics.a(cls, Long.TYPE)) {
                    Long l10 = (Long) obj;
                    return Long.valueOf(l10 != null ? l10.longValue() : 0L);
                }
                if (Intrinsics.a(cls, Set.class)) {
                    return (Set) obj;
                }
                return null;
            }
            return obj3;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public final void j(String str, String str2, Object obj) throws Exception {
        if (!this.f4291c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f4291c.get(str);
        Intrinsics.c(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            map.put(str2, obj);
            Unit unit = Unit.f31176a;
        }
        S9.a.b("OneSignal: PreferencesService queued write for store=" + str + " key=" + str2);
        this.f4292d.b();
    }

    @Override // M9.b
    public final void start() {
        S9.a.b("OneSignal: PreferencesService starting async write loop");
        F.b(new b(this, null));
    }
}
