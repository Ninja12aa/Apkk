package p255q1;

import android.os.Bundle;
import androidx.lifecycle.C1486i;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateRegistry.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lq1/c;", "", "Lr1/b;", "impl", "<init>", "(Lr1/b;)V", "b", "a", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p271r1.b f34875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public q1.a.b f34876b;

    /* JADX INFO: compiled from: SavedStateRegistry.android.kt */
    public interface a {
        void a(@NotNull e eVar);
    }

    /* JADX INFO: compiled from: SavedStateRegistry.android.kt */
    public interface b {
        @NotNull
        Bundle a();
    }

    public c(@NotNull p271r1.b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f34875a = impl;
    }

    @Nullable
    public final Bundle a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        p271r1.b bVar = this.f34875a;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (!bVar.f35445g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle source = bVar.f35444f;
        if (source == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleA = source.containsKey(key) ? p255q1.b.a(source, key) : null;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        source.remove(key);
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isEmpty()) {
            bVar.f35444f = null;
        }
        return bundleA;
    }

    @Nullable
    public final b b() {
        b bVar;
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", Constants.KEY);
        p271r1.b bVar2 = this.f34875a;
        bVar2.getClass();
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", Constants.KEY);
        synchronized (bVar2.f35441c) {
            Iterator it = bVar2.f35442d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                b bVar3 = (b) entry.getValue();
                if (Intrinsics.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    bVar = bVar3;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final void c(@NotNull String key, @NotNull b provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        p271r1.b bVar = this.f34875a;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (bVar.f35441c) {
            if (bVar.f35442d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            bVar.f35442d.put(key, provider);
            Unit unit = Unit.f31176a;
        }
    }

    public final void d() {
        Intrinsics.checkNotNullParameter(C1486i.a.class, "clazz");
        if (!this.f34875a.f35446h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        q1.a.b bVar = this.f34876b;
        if (bVar == null) {
            bVar = new q1.a.b(this);
        }
        this.f34876b = bVar;
        try {
            C1486i.a.class.getDeclaredConstructor(null);
            q1.a.b bVar2 = this.f34876b;
            if (bVar2 != null) {
                String className = C1486i.a.class.getName();
                Intrinsics.checkNotNullExpressionValue(className, "getName(...)");
                Intrinsics.checkNotNullParameter(className, "className");
                bVar2.f34873a.add(className);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + C1486i.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
