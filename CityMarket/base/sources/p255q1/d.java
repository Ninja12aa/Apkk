package p255q1;

import A.C0521f;
import A0.c;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p271r1.b;

/* JADX INFO: compiled from: SavedStateRegistryController.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lq1/d;", "", "Lr1/b;", "impl", "<init>", "(Lr1/b;)V", "a", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f34877c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f34878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f34879b;

    /* JADX INFO: compiled from: SavedStateRegistryController.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lq1/d$a;", "", "<init>", "()V", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static d a(@NotNull e owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new d(new b(owner, new C0521f(owner, 12)), null);
        }
    }

    private d(b bVar) {
        this.f34878a = bVar;
        this.f34879b = new c(bVar);
    }

    public /* synthetic */ d(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    public final void a(@Nullable Bundle source) {
        b bVar = this.f34878a;
        if (!bVar.f35443e) {
            bVar.a();
        }
        e eVar = bVar.f35439a;
        if (eVar.getLifecycle().getF15315d().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + eVar.getLifecycle().getF15315d()).toString());
        }
        if (bVar.f35445g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleA = null;
        if (source != null) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter("androidx.lifecycle.BundlableSavedStateRegistry.key", Constants.KEY);
            if (source.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleA = b.a(source, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        bVar.f35444f = bundleA;
        bVar.f35445g = true;
    }

    public final void b(@NotNull Bundle source) {
        Intrinsics.checkNotNullParameter(source, "outBundle");
        b bVar = this.f34878a;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(source, "outBundle");
        I.f();
        Bundle value = c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Intrinsics.checkNotNullParameter(value, "source");
        Bundle from = bVar.f35444f;
        if (from != null) {
            Intrinsics.checkNotNullParameter(from, "from");
            value.putAll(from);
        }
        synchronized (bVar.f35441c) {
            try {
                for (Map.Entry entry : bVar.f35442d.entrySet()) {
                    String key = (String) entry.getKey();
                    Bundle value2 = ((c.b) entry.getValue()).a();
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value2, "value");
                    value.putBundle(key, value2);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Intrinsics.checkNotNullParameter(value, "source");
        if (value.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter("androidx.lifecycle.BundlableSavedStateRegistry.key", Constants.KEY);
        Intrinsics.checkNotNullParameter(value, "value");
        source.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", value);
    }
}
