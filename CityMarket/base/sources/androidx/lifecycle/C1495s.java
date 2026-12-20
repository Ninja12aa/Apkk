package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0002\t\nB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/s;", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/q;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/q;Z)V", "(Landroidx/lifecycle/q;)V", "b", "a", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1495s extends Lifecycle {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f15312k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public p285s.a<InterfaceC1493p, b> f15314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public Lifecycle.State f15315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final WeakReference<InterfaceC1494q> f15316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList<Lifecycle.State> f15320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p363we.V f15321j;

    /* JADX INFO: renamed from: androidx.lifecycle.s$a */
    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/s$a;", "", "<init>", "()V", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.s$b */
    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/s$b;", "", "Landroidx/lifecycle/p;", "observer", "Landroidx/lifecycle/Lifecycle$State;", "initialState", "<init>", "(Landroidx/lifecycle/p;Landroidx/lifecycle/Lifecycle$State;)V", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public Lifecycle.State f15322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final InterfaceC1492o f15323b;

        public b(@Nullable InterfaceC1493p object, @NotNull Lifecycle.State initialState) {
            InterfaceC1492o e10;
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.c(object);
            C1498v c1498v = C1498v.f15325a;
            Intrinsics.checkNotNullParameter(object, "object");
            boolean z10 = object instanceof InterfaceC1492o;
            boolean z11 = object instanceof DefaultLifecycleObserver;
            if (z10 && z11) {
                e10 = new C1482e((DefaultLifecycleObserver) object, (InterfaceC1492o) object);
            } else if (z11) {
                e10 = new C1482e((DefaultLifecycleObserver) object, null);
            } else if (z10) {
                e10 = (InterfaceC1492o) object;
            } else {
                Class<?> cls = object.getClass();
                C1498v.f15325a.getClass();
                if (C1498v.c(cls) == 2) {
                    Object obj = C1498v.f15327c.get(cls);
                    Intrinsics.c(obj);
                    List list = (List) obj;
                    if (list.size() == 1) {
                        e10 = new P(C1498v.a((Constructor) list.get(0), object));
                    } else {
                        int size = list.size();
                        InterfaceC1484g[] interfaceC1484gArr = new InterfaceC1484g[size];
                        for (int i10 = 0; i10 < size; i10++) {
                            interfaceC1484gArr[i10] = C1498v.a((Constructor) list.get(i10), object);
                        }
                        e10 = new C1481d(interfaceC1484gArr);
                    }
                } else {
                    e10 = new E(object);
                }
            }
            this.f15323b = e10;
            this.f15322a = initialState;
        }

        public final void a(@Nullable InterfaceC1494q interfaceC1494q, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Lifecycle.State targetState = event.getTargetState();
            a aVar = C1495s.f15312k;
            Lifecycle.State state1 = this.f15322a;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(state1, "state1");
            if (targetState != null && targetState.compareTo(state1) < 0) {
                state1 = targetState;
            }
            this.f15322a = state1;
            this.f15323b.b(interfaceC1494q, event);
            this.f15322a = targetState;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1495s(@NotNull InterfaceC1494q provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    private C1495s(InterfaceC1494q interfaceC1494q, boolean z10) {
        this.f15313b = z10;
        this.f15314c = new p285s.a<>();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.f15315d = state;
        this.f15320i = new ArrayList<>();
        this.f15316e = new WeakReference<>(interfaceC1494q);
        this.f15321j = p363we.W.a(state);
    }

    public /* synthetic */ C1495s(InterfaceC1494q interfaceC1494q, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1494q, z10);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.lifecycle.Lifecycle
    public final void a(@NotNull InterfaceC1493p observer) {
        b bVar;
        InterfaceC1494q interfaceC1494q;
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("addObserver");
        Lifecycle.State state = this.f15315d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar2 = new b(observer, state2);
        p285s.a<InterfaceC1493p, b> aVar = this.f15314c;
        s.b.c<InterfaceC1493p, b> cVarB = aVar.b(observer);
        if (cVarB != null) {
            bVar = cVarB.f35726b;
        } else {
            HashMap<K, s.b.c<K, V>> map = aVar.f35720e;
            s.b.c<K, V> cVar = new s.b.c<>(observer, bVar2);
            aVar.f35724d++;
            s.b.c<K, V> cVar2 = aVar.f35722b;
            if (cVar2 == 0) {
                aVar.f35721a = cVar;
                aVar.f35722b = cVar;
            } else {
                cVar2.f35727c = cVar;
                cVar.f35728d = cVar2;
                aVar.f35722b = cVar;
            }
            map.put((K) observer, cVar);
            bVar = null;
        }
        if (bVar == null && (interfaceC1494q = this.f15316e.get()) != null) {
            boolean z10 = this.f15317f != 0 || this.f15318g;
            Lifecycle.State stateD = d(observer);
            this.f15317f++;
            while (bVar2.f15322a.compareTo(stateD) < 0 && this.f15314c.f35720e.containsKey(observer)) {
                this.f15320i.add(bVar2.f15322a);
                Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                Lifecycle.State state3 = bVar2.f15322a;
                companion.getClass();
                Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state3);
                if (eventB == null) {
                    throw new IllegalStateException("no event up from " + bVar2.f15322a);
                }
                bVar2.a(interfaceC1494q, eventB);
                ArrayList<Lifecycle.State> arrayList = this.f15320i;
                arrayList.remove(arrayList.size() - 1);
                stateD = d(observer);
            }
            if (!z10) {
                i();
            }
            this.f15317f--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Lifecycle.State getF15315d() {
        return this.f15315d;
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void c(@NotNull InterfaceC1493p observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("removeObserver");
        this.f15314c.c(observer);
    }

    public final Lifecycle.State d(InterfaceC1493p interfaceC1493p) {
        b value;
        HashMap<InterfaceC1493p, s.b.c<InterfaceC1493p, b>> map = this.f15314c.f35720e;
        s.b.c<InterfaceC1493p, b> cVar = map.containsKey(interfaceC1493p) ? map.get(interfaceC1493p).f35728d : null;
        Lifecycle.State state1 = (cVar == null || (value = cVar.getValue()) == null) ? null : value.f15322a;
        ArrayList<Lifecycle.State> arrayList = this.f15320i;
        Lifecycle.State state = arrayList.isEmpty() ? null : arrayList.get(arrayList.size() - 1);
        Lifecycle.State state2 = this.f15315d;
        f15312k.getClass();
        Intrinsics.checkNotNullParameter(state2, "state1");
        if (state1 == null || state1.compareTo(state2) >= 0) {
            state1 = state2;
        }
        Intrinsics.checkNotNullParameter(state1, "state1");
        return (state == null || state.compareTo(state1) >= 0) ? state1 : state;
    }

    public final void e(String str) {
        if (this.f15313b) {
            p269r.b.a().f35420a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(android.support.v4.media.session.c.k("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void f(@NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        e("handleLifecycleEvent");
        g(event.getTargetState());
    }

    public final void g(Lifecycle.State next) {
        if (this.f15315d == next) {
            return;
        }
        InterfaceC1494q interfaceC1494q = this.f15316e.get();
        Lifecycle.State current = this.f15315d;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(next, "next");
        if (current == Lifecycle.State.INITIALIZED && next == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + Lifecycle.State.CREATED + "' to be moved to '" + next + "' in component " + interfaceC1494q).toString());
        }
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        if (current == state && current != next) {
            throw new IllegalStateException(("State is '" + state + "' and cannot be moved to `" + next + "` in component " + interfaceC1494q).toString());
        }
        this.f15315d = next;
        if (this.f15318g || this.f15317f != 0) {
            this.f15319h = true;
            return;
        }
        this.f15318g = true;
        i();
        this.f15318g = false;
        if (this.f15315d == state) {
            this.f15314c = new p285s.a<>();
        }
    }

    public final void h(@NotNull Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        e("setCurrentState");
        g(state);
    }

    public final void i() {
        InterfaceC1494q interfaceC1494q = this.f15316e.get();
        if (interfaceC1494q == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p285s.a<InterfaceC1493p, b> aVar = this.f15314c;
            if (aVar.f35724d != 0) {
                s.b.c<InterfaceC1493p, b> cVar = aVar.f35721a;
                Intrinsics.c(cVar);
                Lifecycle.State state = cVar.getValue().f15322a;
                s.b.c<InterfaceC1493p, b> cVar2 = this.f15314c.f35722b;
                Intrinsics.c(cVar2);
                Lifecycle.State state2 = cVar2.getValue().f15322a;
                if (state == state2 && this.f15315d == state2) {
                    break;
                }
                this.f15319h = false;
                Lifecycle.State state3 = this.f15315d;
                s.b.c<InterfaceC1493p, b> cVar3 = this.f15314c.f35721a;
                Intrinsics.c(cVar3);
                if (state3.compareTo(cVar3.getValue().f15322a) < 0) {
                    p285s.a<InterfaceC1493p, b> aVar2 = this.f15314c;
                    p285s.b.C0455b c0455b = new p285s.b.C0455b(aVar2.f35722b, aVar2.f35721a);
                    aVar2.f35723c.put(c0455b, Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(c0455b, "descendingIterator(...)");
                    while (c0455b.hasNext() && !this.f15319h) {
                        Map.Entry entry = (Map.Entry) c0455b.next();
                        Intrinsics.c(entry);
                        InterfaceC1493p interfaceC1493p = (InterfaceC1493p) entry.getKey();
                        b bVar = (b) entry.getValue();
                        while (bVar.f15322a.compareTo(this.f15315d) > 0 && !this.f15319h && this.f15314c.f35720e.containsKey(interfaceC1493p)) {
                            Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                            Lifecycle.State state4 = bVar.f15322a;
                            companion.getClass();
                            Lifecycle.Event eventA = Lifecycle.Event.Companion.a(state4);
                            if (eventA == null) {
                                throw new IllegalStateException("no event down from " + bVar.f15322a);
                            }
                            this.f15320i.add(eventA.getTargetState());
                            bVar.a(interfaceC1494q, eventA);
                            ArrayList<Lifecycle.State> arrayList = this.f15320i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                s.b.c<InterfaceC1493p, b> cVar4 = this.f15314c.f35722b;
                if (!this.f15319h && cVar4 != null && this.f15315d.compareTo(cVar4.getValue().f15322a) > 0) {
                    p285s.a<InterfaceC1493p, b> aVar3 = this.f15314c;
                    aVar3.getClass();
                    s.b.d dVar = new s.b.d();
                    aVar3.f35723c.put(dVar, Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(dVar, "iteratorWithAdditions(...)");
                    while (dVar.hasNext() && !this.f15319h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        InterfaceC1493p interfaceC1493p2 = (InterfaceC1493p) entry2.getKey();
                        b bVar2 = (b) entry2.getValue();
                        while (bVar2.f15322a.compareTo(this.f15315d) < 0 && !this.f15319h && this.f15314c.f35720e.containsKey(interfaceC1493p2)) {
                            this.f15320i.add(bVar2.f15322a);
                            Lifecycle.Event.Companion companion2 = Lifecycle.Event.INSTANCE;
                            Lifecycle.State state5 = bVar2.f15322a;
                            companion2.getClass();
                            Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state5);
                            if (eventB == null) {
                                throw new IllegalStateException("no event up from " + bVar2.f15322a);
                            }
                            bVar2.a(interfaceC1494q, eventB);
                            ArrayList<Lifecycle.State> arrayList2 = this.f15320i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f15319h = false;
        this.f15321j.setValue(this.f15315d);
    }
}
