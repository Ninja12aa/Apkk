package p080f0;

import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095g0.b;
import p095g0.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lf0/g;", "", "K", "V", "", "maxSize", "<init>", "(I)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class g<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<K, V> f27207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f27208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27211f;

    public g(int i10) {
        this.f27206a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f27207b = new c<>(0, 0.75f);
        this.f27208c = new b();
    }

    public static void d(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Nullable
    public V a(@NotNull K key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Nullable
    public final V b(@NotNull K key) {
        V vA;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f27208c) {
            c<K, V> cVar = this.f27207b;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            V v10 = cVar.f27430a.get(key);
            if (v10 != null) {
                this.f27210e++;
                return v10;
            }
            this.f27211f++;
            V oldValue = a(key);
            if (oldValue == null) {
                return null;
            }
            synchronized (this.f27208c) {
                try {
                    vA = this.f27207b.a(key, oldValue);
                    if (vA != null) {
                        this.f27207b.a(key, vA);
                    } else {
                        int i10 = this.f27209d;
                        d(key, oldValue);
                        this.f27209d = i10 + 1;
                        Unit unit = Unit.f31176a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (vA == null) {
                e(this.f27206a);
                return oldValue;
            }
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            return vA;
        }
    }

    @Nullable
    public final V c(@NotNull K key, @NotNull V value) {
        V oldValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.f27208c) {
            try {
                int i10 = this.f27209d;
                d(key, value);
                this.f27209d = i10 + 1;
                oldValue = this.f27207b.a(key, value);
                if (oldValue != null) {
                    int i11 = this.f27209d;
                    d(key, oldValue);
                    this.f27209d = i11 - 1;
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oldValue != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }
        e(this.f27206a);
        return oldValue;
    }

    public final void e(int i10) {
        Object key;
        Object oldValue;
        while (true) {
            synchronized (this.f27208c) {
                try {
                    if (this.f27209d < 0 || (this.f27207b.f27430a.isEmpty() && this.f27209d != 0)) {
                        break;
                    }
                    if (this.f27209d > i10 && !this.f27207b.f27430a.isEmpty()) {
                        Set<Map.Entry<K, V>> setEntrySet = this.f27207b.f27430a.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
                        Map.Entry entry = (Map.Entry) CollectionsKt.J(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        oldValue = entry.getValue();
                        c<K, V> cVar = this.f27207b;
                        cVar.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        cVar.f27430a.remove(key);
                        int i11 = this.f27209d;
                        d(key, oldValue);
                        this.f27209d = i11 - 1;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    @NotNull
    public final String toString() {
        String str;
        synchronized (this.f27208c) {
            try {
                int i10 = this.f27210e;
                int i11 = this.f27211f + i10;
                str = "LruCache[maxSize=" + this.f27206a + ",hits=" + this.f27210e + ",misses=" + this.f27211f + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
