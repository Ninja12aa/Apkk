package p174kotlin.reflect.jvm.internal.impl.storage;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.C3051i;
import p174kotlin.reflect.jvm.internal.impl.types.C3052j;
import p174kotlin.reflect.jvm.internal.impl.types.C3053k;
import p174kotlin.text.StringsKt;
import p220ne.m;

/* JADX INFO: loaded from: classes3.dex */
public class LockBasedStorageManager implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f32656d = StringsKt.V(LockBasedStorageManager.class.getCanonicalName(), "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f32657e = new a("NO_LOCKS", d.f32661a, p174kotlin.reflect.jvm.internal.impl.storage.d.f32676b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.k f32658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f32659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32660c;

    public enum NotValue {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    public static class a extends LockBasedStorageManager {
        public a(String str, d dVar, p174kotlin.reflect.jvm.internal.impl.storage.k kVar) {
            super(str, dVar, kVar, null);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        @NotNull
        public final l k(Object obj, @NotNull String str) {
            return l.a();
        }
    }

    public static class b<K, V> extends c<K, V> implements p174kotlin.reflect.jvm.internal.impl.storage.a<K, V> {
        /* JADX WARN: Illegal instructions before constructor call */
        private b(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<e<K, V>, Object> concurrentMap) {
            a aVar = null;
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (concurrentMap != null) {
                super(lockBasedStorageManager, concurrentMap, aVar);
            } else {
                b(1);
                throw null;
            }
        }

        public /* synthetic */ b(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        public static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }
    }

    public static class c<K, V> extends j<e<K, V>, V> {

        public class a implements Function1<e<K, V>, V> {
            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((e) obj).f32663b.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private c(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<e<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (concurrentMap != null) {
            } else {
                b(1);
                throw null;
            }
        }

        public /* synthetic */ c(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        public static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f32661a = new a();

        public static class a implements d {
        }
    }

    public static class e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f32662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Function0<? extends V> f32663b;

        public e(K k10, Function0<? extends V> function0) {
            this.f32662a = k10;
            this.f32663b = function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f32662a.equals(((e) obj).f32662a);
        }

        public final int hashCode() {
            return this.f32662a.hashCode();
        }
    }

    public static class f<T> implements p174kotlin.reflect.jvm.internal.impl.storage.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockBasedStorageManager f32664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Function0<? extends T> f32665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public volatile Object f32666c;

        public f(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (function0 == null) {
                b(1);
                throw null;
            }
            this.f32666c = NotValue.NOT_COMPUTED;
            this.f32664a = lockBasedStorageManager;
            this.f32665b = function0;
        }

        public static /* synthetic */ void b(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final boolean d() {
            return (this.f32666c == NotValue.NOT_COMPUTED || this.f32666c == NotValue.COMPUTING) ? false : true;
        }

        public void e(T t10) {
        }

        @NotNull
        public l<T> f(boolean z10) {
            l<T> lVarK = this.f32664a.k(null, "in a lazy value");
            if (lVarK != null) {
                return lVarK;
            }
            b(2);
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006d, B:34:0x007b, B:35:0x007c, B:36:0x0082, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006d, B:34:0x007b, B:35:0x007c, B:36:0x0082, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006d, B:34:0x007b, B:35:0x007c, B:36:0x0082, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006d, B:34:0x007b, B:35:0x007c, B:36:0x0082, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        @Override // p174kotlin.jvm.functions.Function0
        public T invoke() throws Throwable {
            l<T> lVarF;
            T t10 = (T) this.f32666c;
            if (!(t10 instanceof NotValue)) {
                m.b(t10);
                return t10;
            }
            this.f32664a.f32658a.lock();
            try {
                T tInvoke = (T) this.f32666c;
                if (tInvoke instanceof NotValue) {
                    NotValue notValue = NotValue.COMPUTING;
                    if (tInvoke == notValue) {
                        this.f32666c = NotValue.RECURSION_WAS_DETECTED;
                        l<T> lVarF2 = f(true);
                        if (!lVarF2.f32672b) {
                            tInvoke = lVarF2.f32671a;
                        } else if (tInvoke == NotValue.RECURSION_WAS_DETECTED) {
                            lVarF = f(false);
                            if (lVarF.f32672b) {
                                this.f32666c = notValue;
                                try {
                                    tInvoke = this.f32665b.invoke();
                                    e(tInvoke);
                                    this.f32666c = tInvoke;
                                } catch (Throwable e10) {
                                    if (p220ne.d.a(e10)) {
                                        this.f32666c = NotValue.NOT_COMPUTED;
                                        throw e10;
                                    }
                                    if (this.f32666c == NotValue.COMPUTING) {
                                        m.a aVar = m.f33756a;
                                        this.f32666c = new m.b(e10, null);
                                    }
                                    ((d.a) this.f32664a.f32659b).getClass();
                                    Intrinsics.checkNotNullParameter(e10, "e");
                                    throw e10;
                                }
                            } else {
                                tInvoke = lVarF.f32671a;
                            }
                        } else {
                            this.f32666c = notValue;
                            tInvoke = this.f32665b.invoke();
                            e(tInvoke);
                            this.f32666c = tInvoke;
                        }
                    } else if (tInvoke == NotValue.RECURSION_WAS_DETECTED) {
                        lVarF = f(false);
                        if (lVarF.f32672b) {
                            tInvoke = lVarF.f32671a;
                        } else {
                            this.f32666c = notValue;
                            tInvoke = this.f32665b.invoke();
                            e(tInvoke);
                            this.f32666c = tInvoke;
                        }
                    } else {
                        this.f32666c = notValue;
                        tInvoke = this.f32665b.invoke();
                        e(tInvoke);
                        this.f32666c = tInvoke;
                    }
                } else {
                    m.b(tInvoke);
                }
                this.f32664a.f32658a.unlock();
                return tInvoke;
            } catch (Throwable th) {
                this.f32664a.f32658a.unlock();
                throw th;
            }
        }
    }

    public static abstract class g<T> extends f<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public volatile p174kotlin.reflect.jvm.internal.impl.storage.l<T> f32667d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (function0 == null) {
                b(1);
                throw null;
            }
            this.f32667d = null;
        }

        public static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
        public final void e(T t10) {
            this.f32667d = new p174kotlin.reflect.jvm.internal.impl.storage.l<>(t10);
            try {
                h(t10);
            } finally {
                this.f32667d = null;
            }
        }

        public abstract void h(T t10);

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, p174kotlin.jvm.functions.Function0
        public T invoke() {
            p174kotlin.reflect.jvm.internal.impl.storage.l<T> lVar = this.f32667d;
            if (lVar == null || lVar.f32683b != Thread.currentThread()) {
                return (T) super.invoke();
            }
            if (lVar.f32683b == Thread.currentThread()) {
                return lVar.f32682a;
            }
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
    }

    public static class h<T> extends f<T> implements p174kotlin.reflect.jvm.internal.impl.storage.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (function0 != null) {
            } else {
                b(1);
                throw null;
            }
        }

        public static /* synthetic */ void b(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, p174kotlin.jvm.functions.Function0
        @NotNull
        public final T invoke() {
            T t10 = (T) super.invoke();
            if (t10 != null) {
                return t10;
            }
            b(2);
            throw null;
        }
    }

    public static abstract class i<T> extends g<T> implements p174kotlin.reflect.jvm.internal.impl.storage.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (function0 != null) {
            } else {
                b(1);
                throw null;
            }
        }

        public static /* synthetic */ void b(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, p174kotlin.jvm.functions.Function0
        @NotNull
        public final T invoke() {
            T t10 = (T) super.invoke();
            if (t10 != null) {
                return t10;
            }
            b(2);
            throw null;
        }
    }

    public static class j<K, V> implements p174kotlin.reflect.jvm.internal.impl.storage.h<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockBasedStorageManager f32668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentMap<K, Object> f32669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Function1<? super K, ? extends V> f32670c;

        public j(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (concurrentMap == null) {
                b(1);
                throw null;
            }
            if (function1 == null) {
                b(2);
                throw null;
            }
            this.f32668a = lockBasedStorageManager;
            this.f32669b = concurrentMap;
            this.f32670c = function1;
        }

        public static /* synthetic */ void b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final AssertionError d(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Inconsistent key detected. " + NotValue.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k10 + " under " + this.f32668a);
            LockBasedStorageManager.l(assertionError);
            return assertionError;
        }

        public final boolean e(p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
            Object obj = this.f32669b.get(cVar);
            return (obj == null || obj == NotValue.COMPUTING) ? false : true;
        }

        @NotNull
        public final AssertionError f(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f32668a);
            LockBasedStorageManager.l(assertionError);
            return assertionError;
        }

        public final AssertionError h(K k10, Throwable th) {
            AssertionError assertionError = new AssertionError("Unable to remove " + k10 + " under " + this.f32668a, th);
            LockBasedStorageManager.l(assertionError);
            return assertionError;
        }

        /* JADX WARN: Type inference failed for: r11v7, types: [T, V] */
        /* JADX WARN: Type inference failed for: r11v8, types: [T, V] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public V invoke(K k10) throws Throwable {
            AssertionError assertionErrorF;
            Object obj;
            ConcurrentMap<K, Object> concurrentMap = this.f32669b;
            V v10 = (V) concurrentMap.get(k10);
            V v11 = null;
            if (v10 != null && v10 != NotValue.COMPUTING) {
                m.b(v10);
                if (v10 == m.f33756a) {
                    return null;
                }
                return v10;
            }
            LockBasedStorageManager lockBasedStorageManager = this.f32668a;
            p174kotlin.reflect.jvm.internal.impl.storage.k kVar = lockBasedStorageManager.f32658a;
            p174kotlin.reflect.jvm.internal.impl.storage.k kVar2 = lockBasedStorageManager.f32658a;
            kVar.lock();
            try {
                Object obj2 = concurrentMap.get(k10);
                NotValue notValue = NotValue.COMPUTING;
                if (obj2 == notValue) {
                    obj2 = NotValue.RECURSION_WAS_DETECTED;
                    l lVarK = lockBasedStorageManager.k(k10, "");
                    if (lVarK == null) {
                        b(3);
                        throw null;
                    }
                    if (!lVarK.f32672b) {
                        ?? r11 = lVarK.f32671a;
                        kVar2.unlock();
                        return r11;
                    }
                }
                if (obj2 == NotValue.RECURSION_WAS_DETECTED) {
                    l lVarK2 = lockBasedStorageManager.k(k10, "");
                    if (lVarK2 == null) {
                        b(3);
                        throw null;
                    }
                    if (!lVarK2.f32672b) {
                        ?? r12 = lVarK2.f32671a;
                        kVar2.unlock();
                        return r12;
                    }
                }
                if (obj2 != null) {
                    m.b(obj2);
                    if (obj2 != m.f33756a) {
                        v11 = (V) obj2;
                    }
                    kVar2.unlock();
                    return v11;
                }
                try {
                    concurrentMap.put(k10, notValue);
                    V vInvoke = this.f32670c.invoke(k10);
                    try {
                        if (vInvoke == null) {
                            obj = m.f33756a;
                            if (obj == null) {
                                m.a(1);
                                throw null;
                            }
                        } else {
                            m.a aVar = m.f33756a;
                            obj = vInvoke;
                        }
                        Object objPut = concurrentMap.put(k10, obj);
                        if (objPut == notValue) {
                            kVar2.unlock();
                            return vInvoke;
                        }
                        assertionErrorF = f(k10, objPut);
                        try {
                            throw assertionErrorF;
                        } catch (Throwable th) {
                            e = th;
                        }
                    } catch (Throwable th2) {
                        e = th2;
                        assertionErrorF = null;
                    }
                } catch (Throwable th3) {
                    e = th3;
                }
                assertionErrorF = null;
                if (p220ne.d.a(e)) {
                    try {
                        Object objRemove = concurrentMap.remove(k10);
                        if (objRemove != NotValue.COMPUTING) {
                            throw d(k10, objRemove);
                        }
                        throw e;
                    } catch (Throwable th4) {
                        throw h(k10, th4);
                    }
                }
                d dVar = lockBasedStorageManager.f32659b;
                if (e == assertionErrorF) {
                    try {
                        concurrentMap.remove(k10);
                        ((d.a) dVar).getClass();
                        Intrinsics.checkNotNullParameter(e, "e");
                        throw e;
                    } catch (Throwable th5) {
                        throw h(k10, th5);
                    }
                }
                m.a aVar2 = m.f33756a;
                Object objPut2 = concurrentMap.put(k10, new m.b(e, null));
                if (objPut2 != NotValue.COMPUTING) {
                    throw f(k10, objPut2);
                }
                ((d.a) dVar).getClass();
                Intrinsics.checkNotNullParameter(e, "e");
                throw e;
                kVar2.unlock();
                throw th;
            } catch (Throwable th6) {
                kVar2.unlock();
                throw th6;
            }
        }
    }

    public static class k<K, V> extends j<K, V> implements p174kotlin.reflect.jvm.internal.impl.storage.g<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                b(0);
                throw null;
            }
            if (concurrentMap == null) {
                b(1);
                throw null;
            }
            if (function1 != null) {
            } else {
                b(2);
                throw null;
            }
        }

        public static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.j, p174kotlin.jvm.functions.Function1
        @NotNull
        public final V invoke(K k10) {
            V v10 = (V) super.invoke(k10);
            if (v10 != null) {
                return v10;
            }
            b(3);
            throw null;
        }
    }

    public static class l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f32671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32672b;

        private l(T t10, boolean z10) {
            this.f32671a = t10;
            this.f32672b = z10;
        }

        @NotNull
        public static <T> l<T> a() {
            return new l<>(null, true);
        }

        @NotNull
        public static <T> l<T> b(T t10) {
            return new l<>(t10, false);
        }

        public final String toString() {
            return this.f32672b ? "FALL_THROUGH" : String.valueOf(this.f32671a);
        }
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, Unit>) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LockBasedStorageManager(String str, @Nullable Runnable runnable, @Nullable Function1<InterruptedException, Unit> function1) {
        d.a aVar = d.f32661a;
        p174kotlin.reflect.jvm.internal.impl.storage.k.f32680a.getClass();
        this(str, aVar, (runnable == null || function1 == null) ? new p174kotlin.reflect.jvm.internal.impl.storage.c(null, 1, null) : new p174kotlin.reflect.jvm.internal.impl.storage.b(runnable, function1));
    }

    private LockBasedStorageManager(@NotNull String str, @NotNull d dVar, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.k kVar) {
        if (str == null) {
            j(4);
            throw null;
        }
        if (dVar == null) {
            j(5);
            throw null;
        }
        if (kVar == null) {
            j(6);
            throw null;
        }
        this.f32658a = kVar;
        this.f32659b = dVar;
        this.f32660c = str;
    }

    public /* synthetic */ LockBasedStorageManager(String str, d dVar, p174kotlin.reflect.jvm.internal.impl.storage.k kVar, a aVar) {
        this(str, dVar, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    public static /* synthetic */ void j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case Build.API_LEVELS.API_22 /* 22 */:
                    objArr[0] = "map";
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 26:
                case 28:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_34 /* 34 */:
                    objArr[0] = "computable";
                    break;
                case 29:
                case Build.API_LEVELS.API_33 /* 33 */:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static void l(@NotNull AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f32656d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    public final Object a(@NotNull p378xd.k kVar) {
        p174kotlin.reflect.jvm.internal.impl.storage.k kVar2 = this.f32658a;
        kVar2.lock();
        try {
            kVar.invoke();
            kVar2.unlock();
            return null;
        } catch (Throwable e10) {
            try {
                ((d.a) this.f32659b).getClass();
                Intrinsics.checkNotNullParameter(e10, "e");
                throw e10;
            } catch (Throwable th) {
                kVar2.unlock();
                throw th;
            }
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final c b() {
        return new c(this, new ConcurrentHashMap(3, 1.0f, 2), null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.e c(@NotNull Function0 function0, @NotNull EmptyList emptyList) {
        if (emptyList != null) {
            return new p174kotlin.reflect.jvm.internal.impl.storage.e(this, this, function0, emptyList);
        }
        j(27);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final b d() {
        return new b(this, new ConcurrentHashMap(3, 1.0f, 2), null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final h e(@NotNull Function0 function0) {
        if (function0 != null) {
            return new h(this, function0);
        }
        j(23);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.f f(@NotNull C3051i c3051i, C3052j c3052j, @NotNull C3053k c3053k) {
        return new p174kotlin.reflect.jvm.internal.impl.storage.f(this, this, c3051i, c3052j, c3053k);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final f g(@NotNull Function0 function0) {
        return new f(this, function0);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final k h(@NotNull Function1 function1) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), function1);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final j i(@NotNull Function1 function1) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), function1);
    }

    @NotNull
    public l k(Object obj, @NotNull String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        l(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return p246p8.a.h(this.f32660c, ")", sb2);
    }
}
