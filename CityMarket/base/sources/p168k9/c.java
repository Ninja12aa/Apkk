package p168k9;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lk9/c;", "Lk9/a;", "", "Lk9/d;", "registrations", "<init>", "(Ljava/util/List;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements p168k9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f31076a;

    /* JADX INFO: compiled from: ServiceProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lk9/c$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public c(@NotNull List<? extends d<?>> registrations) {
        Intrinsics.checkNotNullParameter(registrations, "registrations");
        this.f31076a = new LinkedHashMap();
        for (d<?> dVar : registrations) {
            for (Class cls : dVar.f31077a) {
                if (this.f31076a.containsKey(cls)) {
                    Object obj = this.f31076a.get(cls);
                    Intrinsics.c(obj);
                    ((List) obj).add(dVar);
                } else {
                    this.f31076a.put(cls, p.i(dVar));
                }
            }
        }
    }

    @NotNull
    public final ArrayList a(@NotNull Class c10) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(c10, "c");
        synchronized (this.f31076a) {
            try {
                arrayList = new ArrayList();
                if (this.f31076a.containsKey(c10)) {
                    LinkedHashMap linkedHashMap = this.f31076a;
                    Intrinsics.c(linkedHashMap);
                    Object obj = linkedHashMap.get(c10);
                    Intrinsics.c(obj);
                    for (d dVar : (List) obj) {
                        Object objB = dVar.b(this);
                        if (objB == null) {
                            throw new Exception("Could not instantiate service: " + dVar);
                        }
                        arrayList.add(objB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Nullable
    public final <T> T b(@NotNull Class<T> c10) {
        T t10;
        d dVar;
        Intrinsics.checkNotNullParameter(c10, "c");
        synchronized (this.f31076a) {
            List list = (List) this.f31076a.get(c10);
            t10 = (list == null || (dVar = (d) CollectionsKt.P(list)) == null) ? null : (T) dVar.b(this);
        }
        return t10;
    }

    public final <T> boolean c(@NotNull Class<T> c10) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(c10, "c");
        synchronized (this.f31076a) {
            zContainsKey = this.f31076a.containsKey(c10);
        }
        return zContainsKey;
    }

    @Override // p168k9.a
    public final <T> T g(@NotNull Class<T> c10) throws Exception {
        Intrinsics.checkNotNullParameter(c10, "c");
        T t10 = (T) b(c10);
        if (t10 != null) {
            return t10;
        }
        throw new Exception("Service " + c10 + " could not be instantiated");
    }
}
