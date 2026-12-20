package p174kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public class c implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Lock f32675b;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public c(@NotNull Lock lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f32675b = lock;
    }

    public /* synthetic */ c(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.k
    public void lock() {
        this.f32675b.lock();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.storage.k
    public final void unlock() {
        this.f32675b.unlock();
    }
}
