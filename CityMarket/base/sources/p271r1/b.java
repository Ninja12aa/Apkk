package p271r1;

import Je.l;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC1492o;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p255q1.e;

/* JADX INFO: compiled from: SavedStateRegistryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lr1/b;", "", "Lq1/e;", "owner", "Lkotlin/Function0;", "", "onAttach", "<init>", "(Lq1/e;Lkotlin/jvm/functions/Function0;)V", "a", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f35438i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f35439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f35440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f35441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f35442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Bundle f35444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35446h;

    /* JADX INFO: compiled from: SavedStateRegistryImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lr1/b$a;", "", "<init>", "()V", "", "SAVED_COMPONENTS_KEY", "Ljava/lang/String;", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public b(@NotNull e owner, @NotNull Function0<Unit> onAttach) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onAttach, "onAttach");
        this.f35439a = owner;
        this.f35440b = onAttach;
        this.f35441c = new c();
        this.f35442d = new LinkedHashMap();
        this.f35446h = true;
    }

    public /* synthetic */ b(e eVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i10 & 2) != 0 ? new l(16) : function0);
    }

    public final void a() {
        e eVar = this.f35439a;
        if (eVar.getLifecycle().getF15315d() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f35443e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f35440b.invoke();
        eVar.getLifecycle().a(new InterfaceC1492o() { // from class: r1.a
            @Override // androidx.lifecycle.InterfaceC1492o
            public final void b(InterfaceC1494q interfaceC1494q, Lifecycle.Event event) {
                int i10 = b.f35438i;
                Intrinsics.checkNotNullParameter(interfaceC1494q, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "event");
                Lifecycle.Event event2 = Lifecycle.Event.ON_START;
                b bVar = this.f35437a;
                if (event == event2) {
                    bVar.f35446h = true;
                } else if (event == Lifecycle.Event.ON_STOP) {
                    bVar.f35446h = false;
                }
            }
        });
        this.f35443e = true;
    }
}
