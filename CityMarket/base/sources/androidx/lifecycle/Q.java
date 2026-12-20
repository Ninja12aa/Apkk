package androidx.lifecycle;

import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewModel.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B%\b\u0016\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\fB\u001d\b\u0017\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0007\"\u00020\r¢\u0006\u0004\b\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/Q;", "", "<init>", "()V", "Lte/G;", "viewModelScope", "(Lte/G;)V", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(Lte/G;[Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", "([Ljava/io/Closeable;)V", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final p065e1.e f15274a;

    public Q() {
        this.f15274a = new p065e1.e();
    }

    public Q(@NotNull p316te.G viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.f15274a = new p065e1.e(viewModelScope);
    }

    public Q(@NotNull p316te.G viewModelScope, @NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.f15274a = new p065e1.e(viewModelScope, (AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public /* synthetic */ Q(Closeable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.f15274a = new p065e1.e((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public Q(@NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.f15274a = new p065e1.e((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public final void a() {
        p065e1.e eVar = this.f15274a;
        if (eVar != null && !eVar.f26655d) {
            eVar.f26655d = true;
            synchronized (eVar.f26652a) {
                try {
                    Iterator it = eVar.f26653b.values().iterator();
                    while (it.hasNext()) {
                        p065e1.e.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = eVar.f26654c.iterator();
                    while (it2.hasNext()) {
                        p065e1.e.b((AutoCloseable) it2.next());
                    }
                    eVar.f26654c.clear();
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c();
    }

    @Nullable
    public final <T extends AutoCloseable> T b(@NotNull String key) {
        T t10;
        Intrinsics.checkNotNullParameter(key, "key");
        p065e1.e eVar = this.f15274a;
        if (eVar == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (eVar.f26652a) {
            t10 = (T) eVar.f26653b.get(key);
        }
        return t10;
    }

    public void c() {
    }
}
