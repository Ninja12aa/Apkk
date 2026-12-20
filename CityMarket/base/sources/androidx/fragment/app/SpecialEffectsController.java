package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.datastore.preferences.protobuf.C1443e;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialEffectsController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController;", "", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "a", "b", "c", "Operation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f14960g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ViewGroup f14961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f14962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f14963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14966f;

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "finalState", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "lifecycleImpact", "Landroidx/fragment/app/g;", "fragment", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/g;)V", "LifecycleImpact", "State", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public State f14967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public LifecycleImpact f14968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final ComponentCallbacksC1470g f14969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f14970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f14972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f14973g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14974h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f14975i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final ArrayList f14976j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final ArrayList f14977k;

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "(Ljava/lang/String;I)V", "NONE", "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", "", "applyState", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "a", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: androidx.fragment.app.SpecialEffectsController$Operation$State$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State$a;", "", "<init>", "()V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public static State a(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : b(view.getVisibility());
                }

                @NotNull
                public static State b(int i10) {
                    if (i10 == 0) {
                        return State.VISIBLE;
                    }
                    if (i10 == 4) {
                        return State.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return State.GONE;
                    }
                    throw new IllegalArgumentException(Dc.a.k(i10, "Unknown visibility "));
                }
            }

            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f14978a;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f14978a = iArr;
                }
            }

            @NotNull
            public static final State from(int i10) {
                INSTANCE.getClass();
                return Companion.b(i10);
            }

            public final void applyState(@NotNull View view, @NotNull ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
                }
                int i10 = b.f14978a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14979a;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14979a = iArr;
            }
        }

        public Operation(@NotNull State finalState, @NotNull LifecycleImpact lifecycleImpact, @NotNull ComponentCallbacksC1470g fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f14967a = finalState;
            this.f14968b = lifecycleImpact;
            this.f14969c = fragment;
            this.f14970d = new ArrayList();
            this.f14975i = true;
            ArrayList arrayList = new ArrayList();
            this.f14976j = arrayList;
            this.f14977k = arrayList;
        }

        public final void a(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.f14974h = false;
            if (this.f14971e) {
                return;
            }
            this.f14971e = true;
            if (this.f14976j.isEmpty()) {
                b();
                return;
            }
            for (b bVar : CollectionsKt.i0(this.f14977k)) {
                bVar.getClass();
                Intrinsics.checkNotNullParameter(container, "container");
                if (!bVar.f14981b) {
                    bVar.b(container);
                }
                bVar.f14981b = true;
            }
        }

        public void b() {
            this.f14974h = false;
            if (this.f14972f) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f14972f = true;
            Iterator it = this.f14970d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            ArrayList arrayList = this.f14976j;
            if (arrayList.remove(effect) && arrayList.isEmpty()) {
                b();
            }
        }

        public final void d(@NotNull State finalState, @NotNull LifecycleImpact lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i10 = a.f14979a[lifecycleImpact.ordinal()];
            ComponentCallbacksC1470g componentCallbacksC1470g = this.f14969c;
            if (i10 == 1) {
                if (this.f14967a == State.REMOVED) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + componentCallbacksC1470g + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f14968b + " to ADDING.");
                    }
                    this.f14967a = State.VISIBLE;
                    this.f14968b = LifecycleImpact.ADDING;
                    this.f14975i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + componentCallbacksC1470g + " mFinalState = " + this.f14967a + " -> REMOVED. mLifecycleImpact  = " + this.f14968b + " to REMOVING.");
                }
                this.f14967a = State.REMOVED;
                this.f14968b = LifecycleImpact.REMOVING;
                this.f14975i = true;
                return;
            }
            if (i10 == 3 && this.f14967a != State.REMOVED) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + componentCallbacksC1470g + " mFinalState = " + this.f14967a + " -> " + finalState + '.');
                }
                this.f14967a = finalState;
            }
        }

        public void e() {
            this.f14974h = true;
        }

        @NotNull
        public final String toString() {
            StringBuilder sbQ = C1443e.q("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbQ.append(this.f14967a);
            sbQ.append(" lifecycleImpact = ");
            sbQ.append(this.f14968b);
            sbQ.append(" fragment = ");
            sbQ.append(this.f14969c);
            sbQ.append('}');
            return sbQ.toString();
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$a;", "", "<init>", "()V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static SpecialEffectsController a(@NotNull ViewGroup container, @NotNull M factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Object tag = container.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            ((t.e) factory).getClass();
            C1467d c1467d = new C1467d(container);
            Intrinsics.checkNotNullExpressionValue(c1467d, "factory.createController(container)");
            container.setTag(R.id.special_effects_controller_view_tag, c1467d);
            return c1467d;
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$b;", "", "<init>", "()V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14981b;

        public boolean a() {
            return this instanceof C1467d.c;
        }

        public void b(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void d(@NotNull p079f.b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void e(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$c;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "finalState", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "lifecycleImpact", "Landroidx/fragment/app/z;", "fragmentStateManager", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/z;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Operation {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public final z f14982l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Operation.State finalState, @NotNull Operation.LifecycleImpact lifecycleImpact, @NotNull z fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            ComponentCallbacksC1470g componentCallbacksC1470g = fragmentStateManager.f15223c;
            Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, componentCallbacksC1470g);
            this.f14982l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void b() {
            super.b();
            this.f14969c.mTransitioning = false;
            this.f14982l.k();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void e() {
            if (this.f14974h) {
                return;
            }
            this.f14974h = true;
            Operation.LifecycleImpact lifecycleImpact = this.f14968b;
            Operation.LifecycleImpact lifecycleImpact2 = Operation.LifecycleImpact.ADDING;
            z zVar = this.f14982l;
            if (lifecycleImpact != lifecycleImpact2) {
                if (lifecycleImpact == Operation.LifecycleImpact.REMOVING) {
                    ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
                    Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g, "fragmentStateManager.fragment");
                    View viewRequireView = componentCallbacksC1470g.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + componentCallbacksC1470g);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
            Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g2, "fragmentStateManager.fragment");
            View viewFindFocus = componentCallbacksC1470g2.mView.findFocus();
            if (viewFindFocus != null) {
                componentCallbacksC1470g2.setFocusedView(viewFindFocus);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + componentCallbacksC1470g2);
                }
            }
            View viewRequireView2 = this.f14969c.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Adding fragment " + componentCallbacksC1470g2 + " view " + viewRequireView2 + " to container in onStart");
                }
                zVar.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Making view " + viewRequireView2 + " INVISIBLE in onStart");
                }
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(componentCallbacksC1470g2.getPostOnViewCreatedAlpha());
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Setting view alpha to " + componentCallbacksC1470g2.getPostOnViewCreatedAlpha() + " in onStart");
            }
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14983a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14983a = iArr;
        }
    }

    public SpecialEffectsController(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f14961a = container;
        this.f14962b = new ArrayList();
        this.f14963c = new ArrayList();
    }

    @NotNull
    public static final SpecialEffectsController m(@NotNull ViewGroup container, @NotNull t fragmentManager) {
        f14960g.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        M mJ = fragmentManager.J();
        Intrinsics.checkNotNullExpressionValue(mJ, "fragmentManager.specialEffectsControllerFactory");
        return a.a(container, mJ);
    }

    public static boolean n(ArrayList arrayList) {
        boolean z10;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Operation operation = (Operation) it.next();
                if (!operation.f14977k.isEmpty()) {
                    ArrayList arrayList2 = operation.f14977k;
                    if (arrayList2 != null && arrayList2.isEmpty()) {
                        break;
                    }
                    Iterator it2 = arrayList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            break;
                        }
                    } while (((b) it2.next()).a());
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                p174kotlin.collections.u.q(((Operation) it3.next()).f14977k, arrayList3);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(@NotNull Operation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.f14975i) {
            Operation.State state = operation.f14967a;
            View viewRequireView = operation.f14969c.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "operation.fragment.requireView()");
            state.applyState(viewRequireView, this.f14961a);
            operation.f14975i = false;
        }
    }

    public abstract void b(@NotNull ArrayList arrayList, boolean z10);

    public final void c(@NotNull ArrayList operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(((Operation) it.next()).f14977k, arrayList);
        }
        List listI0 = CollectionsKt.i0(CollectionsKt.l0(arrayList));
        int size = listI0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listI0.get(i10)).c(this.f14961a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            a((Operation) operations.get(i11));
        }
        List listI1 = CollectionsKt.i0(operations);
        int size3 = listI1.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Operation operation = (Operation) listI1.get(i12);
            if (operation.f14977k.isEmpty()) {
                operation.b();
            }
        }
    }

    public final void d(Operation.State state, Operation.LifecycleImpact lifecycleImpact, z zVar) {
        synchronized (this.f14962b) {
            try {
                ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
                Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g, "fragmentStateManager.fragment");
                Operation operationJ = j(componentCallbacksC1470g);
                if (operationJ == null) {
                    ComponentCallbacksC1470g componentCallbacksC1470g2 = zVar.f15223c;
                    if (componentCallbacksC1470g2.mTransitioning || componentCallbacksC1470g2.mRemoving) {
                        Intrinsics.checkNotNullExpressionValue(componentCallbacksC1470g2, "fragmentStateManager.fragment");
                        operationJ = k(componentCallbacksC1470g2);
                    } else {
                        operationJ = null;
                    }
                }
                if (operationJ != null) {
                    operationJ.d(state, lifecycleImpact);
                    return;
                }
                c cVar = new c(state, lifecycleImpact, zVar);
                this.f14962b.add(cVar);
                L listener = new L(this, cVar, 0);
                Intrinsics.checkNotNullParameter(listener, "listener");
                cVar.f14970d.add(listener);
                A3.f listener2 = new A3.f(22, this, cVar);
                Intrinsics.checkNotNullParameter(listener2, "listener");
                cVar.f14970d.add(listener2);
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(@NotNull Operation.State finalState, @NotNull z fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.f15223c);
        }
        d(finalState, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    public final void f(@NotNull z fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.f15223c);
        }
        d(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void g(@NotNull z fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.f15223c);
        }
        d(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    public final void h(@NotNull z fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.f15223c);
        }
        d(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void i() {
        if (this.f14966f) {
            return;
        }
        if (!this.f14961a.isAttachedToWindow()) {
            l();
            this.f14965e = false;
            return;
        }
        synchronized (this.f14962b) {
            try {
                ArrayList<Operation> arrayListJ0 = CollectionsKt.j0(this.f14963c);
                this.f14963c.clear();
                for (Operation operation : arrayListJ0) {
                    operation.f14973g = !this.f14962b.isEmpty() && operation.f14969c.mTransitioning;
                }
                for (Operation operation2 : arrayListJ0) {
                    if (this.f14964d) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + operation2);
                        }
                        operation2.b();
                    } else {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation2);
                        }
                        operation2.a(this.f14961a);
                    }
                    this.f14964d = false;
                    if (!operation2.f14972f) {
                        this.f14963c.add(operation2);
                    }
                }
                if (!this.f14962b.isEmpty()) {
                    q();
                    ArrayList arrayListJ1 = CollectionsKt.j0(this.f14962b);
                    if (arrayListJ1.isEmpty()) {
                        return;
                    }
                    this.f14962b.clear();
                    this.f14963c.addAll(arrayListJ1);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayListJ1, this.f14965e);
                    boolean zN = n(arrayListJ1);
                    Iterator it = arrayListJ1.iterator();
                    boolean z10 = true;
                    while (it.hasNext()) {
                        if (!((Operation) it.next()).f14969c.mTransitioning) {
                            z10 = false;
                        }
                    }
                    this.f14964d = z10 && !zN;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zN + " \ntransition = " + z10);
                    }
                    if (!z10) {
                        p(arrayListJ1);
                        c(arrayListJ1);
                    } else if (zN) {
                        p(arrayListJ1);
                        int size = arrayListJ1.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            a((Operation) arrayListJ1.get(i10));
                        }
                    }
                    this.f14965e = false;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Operation j(ComponentCallbacksC1470g componentCallbacksC1470g) {
        Object next;
        Iterator it = this.f14962b.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.a(operation.f14969c, componentCallbacksC1470g) && !operation.f14971e) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public final Operation k(ComponentCallbacksC1470g componentCallbacksC1470g) {
        Object next;
        Iterator it = this.f14963c.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.a(operation.f14969c, componentCallbacksC1470g) && !operation.f14971e) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public final void l() {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f14961a.isAttachedToWindow();
        synchronized (this.f14962b) {
            try {
                q();
                p(this.f14962b);
                ArrayList<Operation> arrayListJ0 = CollectionsKt.j0(this.f14963c);
                Iterator it = arrayListJ0.iterator();
                while (it.hasNext()) {
                    ((Operation) it.next()).f14973g = false;
                }
                for (Operation operation : arrayListJ0) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f14961a + " is not attached to window. ") + "Cancelling running operation " + operation);
                    }
                    operation.a(this.f14961a);
                }
                ArrayList<Operation> arrayListJ1 = CollectionsKt.j0(this.f14962b);
                Iterator it2 = arrayListJ1.iterator();
                while (it2.hasNext()) {
                    ((Operation) it2.next()).f14973g = false;
                }
                for (Operation operation2 : arrayListJ1) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f14961a + " is not attached to window. ") + "Cancelling pending operation " + operation2);
                    }
                    operation2.a(this.f14961a);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        Object objPrevious;
        synchronized (this.f14962b) {
            try {
                q();
                ArrayList arrayList = this.f14962b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.Companion companion = Operation.State.INSTANCE;
                    View view = operation.f14969c.mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    companion.getClass();
                    Operation.State stateA = Operation.State.Companion.a(view);
                    Operation.State state = operation.f14967a;
                    Operation.State state2 = Operation.State.VISIBLE;
                    if (state == state2 && stateA != state2) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                ComponentCallbacksC1470g componentCallbacksC1470g = operation2 != null ? operation2.f14969c : null;
                this.f14966f = componentCallbacksC1470g != null ? componentCallbacksC1470g.isPostponed() : false;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Operation) arrayList.get(i10)).e();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(((Operation) it.next()).f14977k, arrayList2);
        }
        List listI0 = CollectionsKt.i0(CollectionsKt.l0(arrayList2));
        int size2 = listI0.size();
        for (int i11 = 0; i11 < size2; i11++) {
            b bVar = (b) listI0.get(i11);
            bVar.getClass();
            ViewGroup container = this.f14961a;
            Intrinsics.checkNotNullParameter(container, "container");
            if (!bVar.f14980a) {
                bVar.e(container);
            }
            bVar.f14980a = true;
        }
    }

    public final void q() {
        for (Operation operation : this.f14962b) {
            if (operation.f14968b == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.f14969c.requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                Operation.State.Companion companion = Operation.State.INSTANCE;
                int visibility = viewRequireView.getVisibility();
                companion.getClass();
                operation.d(Operation.State.Companion.b(visibility), Operation.LifecycleImpact.NONE);
            }
        }
    }
}
