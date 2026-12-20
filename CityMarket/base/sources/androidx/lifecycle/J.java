package androidx.lifecycle;

import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f15249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f15250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final d f15251c;

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/J$a", "Landroidx/lifecycle/U$c;", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements U.c {
        @Override // androidx.lifecycle.U.c
        public final Q c(p174kotlin.reflect.c modelClass, p049d1.b extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new L();
        }
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/J$b", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements d1.a.c<p255q1.e> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/J$c", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements d1.a.c<W> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/J$d", "Ld1/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements d1.a.c<Bundle> {
    }

    static {
        int i10 = p049d1.a.f26376b;
        f15249a = new b();
        f15250b = new c();
        f15251c = new d();
    }

    @NotNull
    public static final G a(@NotNull p049d1.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        p255q1.e eVar = (p255q1.e) bVar.a(f15249a);
        if (eVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        W w10 = (W) bVar.a(f15250b);
        if (w10 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) bVar.a(f15251c);
        String key = (String) bVar.a(U.f15282c);
        if (key == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        q1.c.b bVarB = eVar.getSavedStateRegistry().b();
        Bundle bundle2 = null;
        K k10 = bVarB instanceof K ? (K) bVarB : null;
        if (k10 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        L lC = c(w10);
        G g10 = (G) lC.f15256b.get(key);
        if (g10 != null) {
            return g10;
        }
        G.a aVar = G.f15243b;
        Intrinsics.checkNotNullParameter(key, "key");
        k10.b();
        Bundle source = k10.f15254c;
        if (source != null) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            if (source.containsKey(key)) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                Bundle source2 = source.getBundle(key);
                if (source2 == null) {
                    p174kotlin.collections.I.f();
                    source2 = A0.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    Intrinsics.checkNotNullParameter(source2, "source");
                }
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                source.remove(key);
                Intrinsics.checkNotNullParameter(source, "source");
                if (source.isEmpty()) {
                    k10.f15254c = null;
                }
                bundle2 = source2;
            }
        }
        aVar.getClass();
        G gA = G.a.a(bundle2, bundle);
        lC.f15256b.put(key, gA);
        return gA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends p255q1.e & W> void b(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Lifecycle.State f15315d = t10.getLifecycle().getF15315d();
        if (f15315d != Lifecycle.State.INITIALIZED && f15315d != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t10.getSavedStateRegistry().b() == null) {
            K k10 = new K(t10.getSavedStateRegistry(), t10);
            t10.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", k10);
            t10.getLifecycle().a(new H(k10));
        }
    }

    @NotNull
    public static final L c(@NotNull W owner) {
        Intrinsics.checkNotNullParameter(owner, "<this>");
        U.b bVar = U.f15281b;
        a factory = new a();
        p065e1.g.f26660a.getClass();
        p049d1.a extras = p065e1.g.a(owner);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        U u10 = new U(owner.getViewModelStore(), factory, extras);
        p174kotlin.reflect.c modelClass = p174kotlin.jvm.internal.J.f31221a.b(L.class);
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesVM", Constants.KEY);
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (L) u10.f15283a.a("androidx.lifecycle.internal.SavedStateHandlesVM", modelClass);
    }
}
