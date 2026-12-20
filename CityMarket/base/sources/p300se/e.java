package p300se;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000eB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lse/e;", "T", "", "value", "Lse/f;", "trace", "<init>", "(Ljava/lang/Object;Lse/f;)V", "b", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "c", "(Ljava/lang/Object;)V", "a", "atomicfu"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<e<?>, Object> f35971c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f35972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public volatile T value;

    /* JADX INFO: compiled from: AtomicFU.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Rd\u0010\u0007\u001aR\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001 \u0006*(\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lse/e$a;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lse/e;", "kotlin.jvm.PlatformType", "FU", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "atomicfu"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f35971c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "b");
    }

    public e(T t10, @NotNull f trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.f35972a = trace;
        this.value = t10;
    }

    public final boolean a(T t10, T t11) {
        boolean z10;
        while (true) {
            AtomicReferenceFieldUpdater<e<?>, Object> atomicReferenceFieldUpdater = f35971c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t10, t11)) {
                z10 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != t10) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            f.a aVar = f.a.f35974a;
            f fVar = this.f35972a;
            if (fVar != aVar) {
                fVar.getClass();
                f.a("CAS(" + t10 + ", " + t11 + ')');
            }
        }
        return z10;
    }

    public final T b(T t10) {
        T t11 = (T) f35971c.getAndSet(this, t10);
        f.a aVar = f.a.f35974a;
        f fVar = this.f35972a;
        if (fVar != aVar) {
            fVar.getClass();
            f.a("getAndSet(" + t10 + "):" + t11);
        }
        return t11;
    }

    public final void c(T t10) {
        this.value = t10;
        f fVar = this.f35972a;
        if (fVar != f.a.f35974a) {
            fVar.getClass();
            f.a("set(" + t10 + ')');
        }
    }

    @NotNull
    public final String toString() {
        return String.valueOf(this.value);
    }
}
