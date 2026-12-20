package p300se;

import android.support.v4.media.session.c;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lse/d;", "", "", "value", "Lse/f;", "trace", "<init>", "(JLse/f;)V", "b", "J", "getValue", "()J", "setValue", "(J)V", "a", "atomicfu"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicLongFieldUpdater<d> f35968c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f35969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public volatile long value;

    /* JADX INFO: compiled from: AtomicFU.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R8\u0010\u0007\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lse/d$a;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "Lse/d;", "kotlin.jvm.PlatformType", "FU", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "atomicfu"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f35968c = AtomicLongFieldUpdater.newUpdater(d.class, "b");
    }

    public d(long j10, @NotNull f trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.f35969a = trace;
        this.value = j10;
    }

    public final boolean a(long j10, long j11) {
        boolean zCompareAndSet = f35968c.compareAndSet(this, j10, j11);
        if (zCompareAndSet) {
            f.a aVar = f.a.f35974a;
            f fVar = this.f35969a;
            if (fVar != aVar) {
                StringBuilder sbM = c.m(j10, "CAS(", ", ");
                sbM.append(j11);
                sbM.append(')');
                String string = sbM.toString();
                fVar.getClass();
                f.a(string);
            }
        }
        return zCompareAndSet;
    }

    public final long b() {
        long jIncrementAndGet = f35968c.incrementAndGet(this);
        f.a aVar = f.a.f35974a;
        f fVar = this.f35969a;
        if (fVar != aVar) {
            fVar.getClass();
            f.a("incAndGet():" + jIncrementAndGet);
        }
        return jIncrementAndGet;
    }

    @NotNull
    public final String toString() {
        return String.valueOf(this.value);
    }
}
