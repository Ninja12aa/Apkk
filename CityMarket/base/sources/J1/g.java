package J1;

import H1.k;
import H1.m;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MulticastConsumer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LJ1/g;", "LD0/a;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "Landroidx/window/extensions/core/util/function/Consumer;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g implements D0.a<WindowLayoutInfo>, Consumer<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f3387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ReentrantLock f3388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public m f3389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f3390d;

    public g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3387a = context;
        this.f3388b = new ReentrantLock();
        this.f3390d = new LinkedHashSet();
    }

    @Override // D0.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(@NotNull WindowLayoutInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ReentrantLock reentrantLock = this.f3388b;
        reentrantLock.lock();
        try {
            f fVar = f.f3386a;
            Context context = this.f3387a;
            fVar.getClass();
            this.f3389c = f.c(context, value);
            Iterator it = this.f3390d.iterator();
            while (it.hasNext()) {
                ((D0.a) it.next()).accept(this.f3389c);
            }
            Unit unit = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(@NotNull k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantLock reentrantLock = this.f3388b;
        reentrantLock.lock();
        try {
            m mVar = this.f3389c;
            if (mVar != null) {
                listener.accept(mVar);
            }
            this.f3390d.add(listener);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c() {
        return this.f3390d.isEmpty();
    }

    public final void d(@NotNull D0.a<m> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantLock reentrantLock = this.f3388b;
        reentrantLock.lock();
        try {
            this.f3390d.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }
}
