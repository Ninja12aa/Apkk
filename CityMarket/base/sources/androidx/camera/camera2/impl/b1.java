package androidx.camera.camera2.impl;

import E.C0560a;
import E.C0561b;
import E.C0562c;
import E.InterfaceC0571l;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.C1386n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: UseCaseCameraState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\b\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/b1;", "", "LB/y;", "useCaseGraphContext", "LA/G;", "templateParamsOverride", "<init>", "(LB/y;LA/G;)V", "b", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B.y f12043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final A.G f12044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f12045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public C3304t f12046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p300se.c f12047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<b> f12048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public E.N f12054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public C0560a f12055m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public C0561b f12056n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public C0562c f12057o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f12058p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final p300se.c f12059q;

    /* JADX INFO: compiled from: UseCaseCameraState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/b1$a;", "Landroidx/camera/camera2/pipe/t$a;", "<init>", "(Landroidx/camera/camera2/impl/b1;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements androidx.camera.camera2.pipe.t.a {
        public a() {
        }

        @Override // androidx.camera.camera2.pipe.t.a
        public final void e(@NotNull E.L requestMetadata, long j10, @NotNull E.K requestFailure) {
            Integer num;
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
            if (b1.this.f12059q.value == 0 || (num = (Integer) requestMetadata.a(O0.f11863b)) == null) {
                return;
            }
            b1 b1Var = b1.this;
            int iIntValue = num.intValue();
            synchronized (b1Var.f12045c) {
                try {
                    ArrayDeque<b> arrayDeque = b1Var.f12048f;
                    String str = " with CaptureFailure.reason = " + requestFailure.getF12929c();
                    if (str == null) {
                        str = "";
                    }
                    Throwable th = new Throwable("Failed in framework level".concat(str));
                    while (!arrayDeque.isEmpty() && arrayDeque.first().f12061a <= iIntValue) {
                        arrayDeque.first().f12062b.S(th);
                        Intrinsics.checkNotNullParameter(arrayDeque, "<this>");
                        if (arrayDeque.isEmpty()) {
                            throw new NoSuchElementException("List is empty.");
                        }
                        arrayDeque.remove(0);
                        b1.this.f12059q.a();
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.camera.camera2.pipe.t.a
        public final void u(@NotNull E.L requestMetadata, long j10, @NotNull C1386n totalCaptureResult) {
            Integer num;
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
            Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
            if (b1.this.f12059q.value == 0 || (num = (Integer) requestMetadata.a(O0.f11863b)) == null) {
                return;
            }
            b1 b1Var = b1.this;
            int iIntValue = num.intValue();
            synchronized (b1Var.f12045c) {
                ArrayDeque<b> arrayDeque = b1Var.f12048f;
                while (!arrayDeque.isEmpty() && arrayDeque.first().f12061a <= iIntValue) {
                    arrayDeque.first().f12062b.f0(Unit.f31176a);
                    Intrinsics.checkNotNullParameter(arrayDeque, "<this>");
                    if (arrayDeque.isEmpty()) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    arrayDeque.remove(0);
                    b1.this.f12059q.a();
                }
                Unit unit = Unit.f31176a;
            }
        }
    }

    /* JADX INFO: compiled from: UseCaseCameraState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/impl/b1$b;", "", "", "requestNo", "Lte/s;", "", "signal", "<init>", "(ILte/s;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final InterfaceC3302s<Unit> f12062b;

        public b(int i10, @NotNull InterfaceC3302s<Unit> signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f12061a = i10;
            this.f12062b = signal;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f12061a == bVar.f12061a && Intrinsics.a(this.f12062b, bVar.f12062b);
        }

        public final int hashCode() {
            return this.f12062b.hashCode() + (Integer.hashCode(this.f12061a) * 31);
        }

        @NotNull
        public final String toString() {
            return "RequestSignal(requestNo=" + this.f12061a + ", signal=" + this.f12062b + ')';
        }
    }

    public b1(@NotNull B.y useCaseGraphContext, @NotNull A.G templateParamsOverride) {
        Intrinsics.checkNotNullParameter(useCaseGraphContext, "useCaseGraphContext");
        Intrinsics.checkNotNullParameter(templateParamsOverride, "templateParamsOverride");
        this.f12043a = useCaseGraphContext;
        this.f12044b = templateParamsOverride;
        this.f12045c = new Object();
        this.f12047e = p300se.b.b(0);
        this.f12048f = new ArrayDeque<>();
        this.f12050h = new LinkedHashMap();
        this.f12051i = new LinkedHashMap();
        this.f12052j = new LinkedHashSet();
        this.f12053k = new LinkedHashSet();
        this.f12058p = new a();
        this.f12059q = p300se.b.b(0);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168 A[Catch: all -> 0x0172, TryCatch #2 {all -> 0x0172, blocks: (B:71:0x0164, B:73:0x0168, B:76:0x0174), top: B:89:0x0164 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x014e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, te.t] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, te.s, te.t] */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, androidx.camera.camera2.pipe.t] */
    public final Object a(p077ed.c cVar) throws Exception {
        c1 c1Var;
        p174kotlin.jvm.internal.I i10;
        ?? r10;
        int iB;
        if (cVar instanceof c1) {
            c1Var = (c1) cVar;
            int i11 = c1Var.f12117d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1Var.f12117d = i11 - Integer.MIN_VALUE;
            } else {
                c1Var = new c1(this, cVar);
            }
        } else {
            c1Var = new c1(this, cVar);
        }
        Object objX0 = c1Var.f12115b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c1Var.f12117d;
        if (i12 == 0) {
            kotlin.q.b(objX0);
            p174kotlin.jvm.internal.I i13 = new p174kotlin.jvm.internal.I();
            try {
                CameraGraph cameraGraphA = this.f12043a.a();
                c1Var.f12114a = i13;
                c1Var.f12117d = 1;
                objX0 = cameraGraphA.X0(c1Var);
                if (objX0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i13;
            } catch (CancellationException e10) {
                e = e10;
                i10 = i13;
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire session at " + this, e);
                }
                synchronized (this.f12045c) {
                    if (this.f12049g) {
                        this.f12049g = false;
                        i10.f31220a = this.f12046d;
                        this.f12046d = null;
                    }
                    Unit unit = Unit.f31176a;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c1Var.f12114a;
            try {
                kotlin.q.b(objX0);
            } catch (CancellationException e11) {
                e = e11;
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Cannot acquire session at " + this, e);
                }
                synchronized (this.f12045c) {
                    try {
                        if (this.f12049g) {
                            this.f12049g = false;
                            i10.f31220a = this.f12046d;
                            this.f12046d = null;
                        }
                        Unit unit2 = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        AutoCloseable autoCloseable = (AutoCloseable) objX0;
        try {
            CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
            p174kotlin.jvm.internal.I i14 = new p174kotlin.jvm.internal.I();
            p174kotlin.jvm.internal.I i15 = new p174kotlin.jvm.internal.I();
            synchronized (this.f12045c) {
                try {
                    if (this.f12052j.isEmpty()) {
                        i14.f31220a = null;
                    } else {
                        E.N n10 = this.f12054l;
                        List listI0 = CollectionsKt.i0(this.f12052j);
                        LinkedHashMap linkedHashMapJ = p174kotlin.collections.I.j(this.f12044b.a(this.f12054l), p174kotlin.collections.I.o(this.f12050h));
                        LinkedHashMap linkedHashMapQ = p174kotlin.collections.I.q(this.f12051i);
                        linkedHashMapQ.put(O0.f11863b, new Integer(this.f12047e.b()));
                        ArrayList arrayListJ0 = CollectionsKt.j0(this.f12053k);
                        arrayListJ0.add(this.f12058p);
                        i14.f31220a = new androidx.camera.camera2.pipe.t(listI0, linkedHashMapJ, linkedHashMapQ, arrayListJ0, n10, null, 32, null);
                    }
                    r10 = this.f12046d;
                    i15.f31220a = r10;
                    this.f12049g = false;
                    this.f12046d = null;
                    Unit unit3 = Unit.f31176a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i14.f31220a == 0) {
                eVar.stopRepeating();
                i10.f31220a = i15.f31220a;
            } else {
                if (r10 != 0) {
                    synchronized (this.f12045c) {
                        this.f12048f.addLast(new b(this.f12047e.value, r10));
                        iB = this.f12059q.b();
                    }
                    new Integer(iB);
                }
                String str3 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Update RepeatingRequest: " + i14.f31220a);
                }
                eVar.I0((androidx.camera.camera2.pipe.t) i14.f31220a);
                b(eVar, ((androidx.camera.camera2.pipe.t) i14.f31220a).f13403b);
            }
            p172kd.a.a(autoCloseable, null);
            InterfaceC3302s interfaceC3302s = (InterfaceC3302s) i10.f31220a;
            if (interfaceC3302s != null) {
                interfaceC3302s.f0(Unit.f31176a);
            }
            return Unit.f31176a;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                p172kd.a.a(autoCloseable, th3);
                throw th4;
            }
        }
    }

    public final void b(CameraGraph.e eVar, Map<CaptureRequest.Key<?>, ? extends Object> map) {
        C0560a c0560aA;
        C0561b c0561b;
        Object next;
        CaptureRequest.Key CONTROL_AE_MODE = CaptureRequest.CONTROL_AE_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_MODE, "CONTROL_AE_MODE");
        C0562c c0562c = null;
        Object obj = null;
        Object obj2 = map != null ? map.get(CONTROL_AE_MODE) : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            int iIntValue = num.intValue();
            C0560a.f1387b.getClass();
            c0560aA = C0560a.C0017a.a(iIntValue);
        } else {
            c0560aA = null;
        }
        CaptureRequest.Key CONTROL_AF_MODE = CaptureRequest.CONTROL_AF_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_MODE, "CONTROL_AF_MODE");
        Object obj3 = map != null ? map.get(CONTROL_AF_MODE) : null;
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            C0561b.f1391b.getClass();
            Iterator<T> it = C0561b.f1393d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C0561b) next).f1394a != iIntValue2);
            c0561b = (C0561b) next;
        } else {
            c0561b = null;
        }
        CaptureRequest.Key CONTROL_AWB_MODE = CaptureRequest.CONTROL_AWB_MODE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
        Object obj4 = map != null ? map.get(CONTROL_AWB_MODE) : null;
        Integer num3 = obj4 instanceof Integer ? (Integer) obj4 : null;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            C0562c.f1395b.getClass();
            for (Object obj5 : C0562c.f1396c) {
                if (((C0562c) obj5).f1397a == iIntValue3) {
                    obj = obj5;
                    break;
                }
            }
            c0562c = (C0562c) obj;
        }
        boolean z10 = false;
        boolean z11 = (c0560aA == null || c0560aA.equals(this.f12055m)) ? false : true;
        boolean z12 = (c0561b == null || c0561b.equals(this.f12056n)) ? false : true;
        if (c0562c != null && !c0562c.equals(this.f12057o)) {
            z10 = true;
        }
        if (z11 || z12 || z10) {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "UseCaseCameraState: Updating 3A modes: AE(" + c0560aA + ", changed=" + z11 + "), AF(" + c0561b + ", changed=" + z12 + "), AWB(" + c0562c + ", changed=" + z10 + ')');
            }
            InterfaceC0571l.a(eVar, c0560aA, c0561b, c0562c, null, null, null, 56);
            if (c0560aA != null) {
                this.f12055m = c0560aA;
            }
            if (c0561b != null) {
                this.f12056n = c0561b;
            }
            if (c0562c != null) {
                this.f12057o = c0562c;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.Object, te.t] */
    @Nullable
    public final Object c(@Nullable LinkedHashMap linkedHashMap, @Nullable Map map, @Nullable Set set, @Nullable E.N n10, @Nullable Set set2, @NotNull p077ed.c cVar) {
        d1 d1Var;
        p174kotlin.jvm.internal.I i10;
        if (cVar instanceof d1) {
            d1Var = (d1) cVar;
            int i11 = d1Var.f12129d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                d1Var.f12129d = i11 - Integer.MIN_VALUE;
            } else {
                d1Var = new d1(this, cVar);
            }
        } else {
            d1Var = new d1(this, cVar);
        }
        Object obj = d1Var.f12127b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = d1Var.f12129d;
        if (i12 == 0) {
            kotlin.q.b(obj);
            p174kotlin.jvm.internal.I i13 = new p174kotlin.jvm.internal.I();
            synchronized (this.f12045c) {
                try {
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "UseCaseCameraState#updateState: parameters = " + linkedHashMap + ", internalParameters = " + map + ", streams = " + set + ", template = " + n10);
                    }
                    if (linkedHashMap != null) {
                        this.f12050h.clear();
                        this.f12050h.putAll(linkedHashMap);
                    }
                    if (map != null) {
                        this.f12051i.clear();
                        this.f12051i.putAll(map);
                    }
                    if (set != null) {
                        this.f12052j.clear();
                        this.f12052j.addAll(set);
                    }
                    if (n10 != null) {
                        this.f12054l = n10;
                    }
                    if (set2 != null) {
                        this.f12053k.clear();
                        this.f12053k.addAll(set2);
                    }
                    if (this.f12046d == null) {
                        this.f12046d = C3279g.b();
                    }
                    if (this.f12049g) {
                        C3304t c3304t = this.f12046d;
                        Intrinsics.c(c3304t);
                        return c3304t;
                    }
                    this.f12049g = true;
                    ?? r10 = this.f12046d;
                    Intrinsics.c(r10);
                    i13.f31220a = r10;
                    Unit unit = Unit.f31176a;
                    d1Var.f12126a = i13;
                    d1Var.f12129d = 1;
                    if (a(d1Var) == obj2) {
                        return obj2;
                    }
                    i10 = i13;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = d1Var.f12126a;
            kotlin.q.b(obj);
        }
        return i10.f31220a;
    }
}
