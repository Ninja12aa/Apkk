package androidx.camera.camera2.pipe.internal;

import E.A;
import E.C0578t;
import E.I;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutputDistributor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0002\f\rB'\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/internal/s;", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "maximumCachedOutputs", "Landroidx/camera/camera2/pipe/media/h;", "outputFinalizer", "Landroidx/camera/camera2/pipe/internal/t;", "outputMatcher", "<init>", "(ILandroidx/camera/camera2/pipe/media/h;Landroidx/camera/camera2/pipe/internal/t;)V", "a", "b", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s<T> implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.media.h<T> f13264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final t f13265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f13266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f13272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final ArrayList f13273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13274l;

    /* JADX INFO: compiled from: OutputDistributor.kt */
    public interface a<T> {
        void a(@NotNull Object obj);
    }

    /* JADX INFO: compiled from: OutputDistributor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/internal/s$b;", "T", "", "", "isOutOfOrder", "LE/A;", "cameraFrameNumber", "LE/t;", "cameraTimestamp", "", "cameraOutputSequence", "cameraOutputNumber", "Landroidx/camera/camera2/pipe/internal/s$a;", "outputListener", "<init>", "(ZJJJJLandroidx/camera/camera2/pipe/internal/s$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f13275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f13277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f13278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f13279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final a<T> f13280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final p300se.a f13281g;

        private b(boolean z10, long j10, long j11, long j12, long j13, a<T> outputListener) {
            Intrinsics.checkNotNullParameter(outputListener, "outputListener");
            this.f13275a = z10;
            this.f13276b = j10;
            this.f13277c = j11;
            this.f13278d = j12;
            this.f13279e = j13;
            this.f13280f = outputListener;
            this.f13281g = p300se.b.a(false);
        }

        public /* synthetic */ b(boolean z10, long j10, long j11, long j12, long j13, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, j10, j11, j12, j13, aVar);
        }

        public final void a(long j10, @NotNull Object obj) {
            if (this.f13281g.a()) {
                this.f13280f.a(obj);
                return;
            }
            StringBuilder sb2 = new StringBuilder("Output ");
            sb2.append(this.f13278d);
            sb2.append(" at ");
            sb2.append((Object) A.b(this.f13276b));
            sb2.append(" for ");
            throw new IllegalStateException(android.support.v4.media.session.c.l(sb2, j10, " was completed multiple times!").toString());
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f13275a == bVar.f13275a && this.f13276b == bVar.f13276b && this.f13277c == bVar.f13277c && this.f13278d == bVar.f13278d && this.f13279e == bVar.f13279e && Intrinsics.a(this.f13280f, bVar.f13280f);
        }

        public final int hashCode() {
            return this.f13280f.hashCode() + B.l.h(this.f13279e, B.l.h(this.f13278d, B.l.h(this.f13277c, B.l.h(this.f13276b, Boolean.hashCode(this.f13275a) * 31, 31), 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            return "StartedOutput(isOutOfOrder=" + this.f13275a + ", cameraFrameNumber=" + ((Object) A.b(this.f13276b)) + ", cameraTimestamp=" + ((Object) C0578t.a(this.f13277c)) + ", cameraOutputSequence=" + this.f13278d + ", cameraOutputNumber=" + this.f13279e + ", outputListener=" + this.f13280f + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(int i10, @NotNull androidx.camera.camera2.pipe.media.h<? super T> outputFinalizer, @NotNull t outputMatcher) {
        Intrinsics.checkNotNullParameter(outputFinalizer, "outputFinalizer");
        Intrinsics.checkNotNullParameter(outputMatcher, "outputMatcher");
        this.f13263a = i10;
        this.f13264b = outputFinalizer;
        this.f13265c = outputMatcher;
        this.f13266d = new Object();
        this.f13268f = 1L;
        this.f13269g = Long.MIN_VALUE;
        this.f13270h = Long.MIN_VALUE;
        this.f13271i = Long.MIN_VALUE;
        this.f13272j = Long.MIN_VALUE;
        this.f13273k = new ArrayList();
        this.f13274l = new LinkedHashMap();
    }

    public /* synthetic */ s(int i10, androidx.camera.camera2.pipe.media.h hVar, t tVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 3 : i10, hVar, tVar);
    }

    public final void a(long j10) {
        synchronized (this.f13266d) {
            try {
                if (this.f13267e) {
                    return;
                }
                this.f13271i = j10;
                Iterator it = this.f13273k.iterator();
                b bVar = null;
                boolean z10 = false;
                Object obj = null;
                while (true) {
                    if (!it.hasNext()) {
                        if (z10) {
                            break;
                        }
                    } else {
                        Object next = it.next();
                        if (((b) next).f13276b == j10) {
                            if (!z10) {
                                obj = next;
                                z10 = true;
                            }
                        }
                    }
                    obj = null;
                    break;
                }
                b bVar2 = (b) obj;
                if (bVar2 != null) {
                    this.f13272j = bVar2.f13279e;
                    this.f13273k.remove(bVar2);
                    Unit unit = Unit.f31176a;
                    bVar = bVar2;
                }
                if (bVar != null) {
                    I.f1339b.getClass();
                    int i10 = I.f1342e;
                    int i11 = u.f13286b;
                    bVar.a(-1L, I.a(i10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(long j10, @NotNull Object obj) {
        Object objA;
        ArrayList<b> arrayListE;
        Object next;
        synchronized (this.f13266d) {
            try {
                if (this.f13267e || this.f13265c.a(this.f13272j, j10)) {
                    objA = u.a(obj);
                } else {
                    Iterator it = this.f13273k.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!this.f13265c.a(((b) next).f13279e, j10));
                    b bVar = (b) next;
                    if (bVar != null) {
                        arrayListE = e(bVar.f13278d, bVar.f13279e, bVar.f13275a);
                        bVar.a(j10, obj);
                        this.f13273k.remove(bVar);
                        objA = null;
                    } else {
                        this.f13274l.put(Long.valueOf(j10), u.a(obj));
                        if (this.f13274l.size() > this.f13263a) {
                            objA = this.f13274l.remove(Long.valueOf(((Number) CollectionsKt.H(this.f13274l.keySet())).longValue()));
                        } else {
                            objA = null;
                            arrayListE = null;
                        }
                    }
                    Unit unit = Unit.f31176a;
                }
                arrayListE = null;
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        u uVar = (u) objA;
        if (uVar != null) {
            Object obj2 = uVar.f13287a;
            Object obj3 = u.b(obj2) ? obj2 : null;
            if (obj3 != null) {
                this.f13264b.a((T) obj3);
            }
        }
        if (arrayListE != null) {
            for (b bVar2 : arrayListE) {
                I.f1339b.getClass();
                int i10 = I.f1344g;
                bVar2.getClass();
                int i11 = u.f13286b;
                bVar2.a(-1L, I.a(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x017c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186 A[LOOP:2: B:82:0x0180->B:84:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01be  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void c(long j10, long j11, long j12, @NotNull a<T> outputListener) {
        Object next;
        T next2;
        p174kotlin.jvm.internal.I i10;
        Object objRemove;
        ArrayList<b> arrayListE;
        boolean z10;
        u uVar;
        u uVar2;
        Object objA;
        Object obj;
        boolean z11;
        T next3;
        Intrinsics.checkNotNullParameter(outputListener, "outputListener");
        p174kotlin.jvm.internal.I i11 = new p174kotlin.jvm.internal.I();
        Object obj2 = this.f13266d;
        synchronized (obj2) {
            try {
                Iterator it = this.f13273k.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((b) next).f13276b == j10));
                b bVar = (b) next;
                if (bVar == null) {
                    boolean z12 = this.f13267e;
                    long j13 = this.f13268f;
                    this.f13268f = 1 + j13;
                    try {
                        if (!z12 && this.f13271i != j10 && this.f13272j != j12) {
                            boolean z13 = j10 < this.f13270h;
                            if (!z13) {
                                this.f13270h = j10;
                            }
                            boolean z14 = j12 < this.f13269g;
                            if (!z14) {
                                this.f13269g = j12;
                            }
                            boolean z15 = z13 || z14;
                            Iterator<T> it2 = this.f13274l.keySet().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z11 = z15;
                                    next3 = (T) null;
                                    break;
                                } else {
                                    next3 = it2.next();
                                    z11 = z15;
                                    if (this.f13265c.a(j12, ((Number) next3).longValue())) {
                                        break;
                                    } else {
                                        z15 = z11;
                                    }
                                }
                            }
                            Long l9 = next3;
                            if (l9 != null) {
                                objRemove = this.f13274l.remove(l9);
                                arrayListE = e(j13, j12, z11);
                                i10 = i11;
                            } else {
                                obj2 = obj2;
                                z12 = z12;
                                this.f13273k.add(new b(z11, j10, j11, j13, j12, outputListener, null));
                                objRemove = null;
                                arrayListE = null;
                                i10 = i11;
                                z10 = false;
                            }
                            Unit unit = Unit.f31176a;
                            if (arrayListE != null) {
                                for (b bVar2 : arrayListE) {
                                    I.f1339b.getClass();
                                    int i12 = I.f1344g;
                                    bVar2.getClass();
                                    int i13 = u.f13286b;
                                    bVar2.a(-1L, I.a(i12));
                                }
                            }
                            uVar = (u) i10.f31220a;
                            if (uVar != null) {
                                obj = uVar.f13287a;
                                if (!u.b(obj)) {
                                    obj = null;
                                }
                                if (obj != null) {
                                    this.f13264b.a((T) obj);
                                }
                            }
                            if (z10) {
                                if (z12) {
                                    int i14 = u.f13286b;
                                    I.f1339b.getClass();
                                    objA = I.a(I.f1343f);
                                } else {
                                    uVar2 = (u) objRemove;
                                    if (uVar2 != null) {
                                        objA = uVar2.f13287a;
                                    } else {
                                        int i15 = u.f13286b;
                                        I.f1339b.getClass();
                                        objA = I.a(I.f1342e);
                                    }
                                }
                                outputListener.a(objA);
                                return;
                            }
                            return;
                        }
                        Iterator<T> it3 = this.f13274l.keySet().iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = (T) null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!this.f13265c.a(j12, ((Number) next2).longValue()));
                        Long l10 = next2;
                        T t10 = l10 != null ? (T) ((u) this.f13274l.remove(l10)) : null;
                        i10 = i11;
                        i10.f31220a = t10;
                        objRemove = null;
                        arrayListE = null;
                        z10 = true;
                        Unit unit2 = Unit.f31176a;
                        if (arrayListE != null) {
                            while (r1.hasNext()) {
                                I.f1339b.getClass();
                                int i16 = I.f1344g;
                                bVar2.getClass();
                                int i17 = u.f13286b;
                                bVar2.a(-1L, I.a(i16));
                            }
                        }
                        uVar = (u) i10.f31220a;
                        if (uVar != null) {
                            obj = uVar.f13287a;
                            if (!u.b(obj)) {
                                obj = null;
                            }
                            if (obj != null) {
                                this.f13264b.a((T) obj);
                            }
                        }
                        if (z10) {
                            if (z12) {
                                int i18 = u.f13286b;
                                I.f1339b.getClass();
                                objA = I.a(I.f1343f);
                            } else {
                                uVar2 = (u) objRemove;
                                if (uVar2 != null) {
                                    objA = uVar2.f13287a;
                                } else {
                                    int i19 = u.f13286b;
                                    I.f1339b.getClass();
                                    objA = I.a(I.f1342e);
                                }
                            }
                            outputListener.a(objA);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "onOutputStarted was invoked multiple times with a previously started output!onOutputStarted with " + ((Object) A.b(j10)) + ", " + ((Object) C0578t.a(j11)) + ", " + j12 + ". Previously started output: " + bVar + ". Ignoring.");
                }
            } catch (Throwable th2) {
                th = th2;
                obj2 = obj2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f13266d) {
            if (this.f13267e) {
                return;
            }
            this.f13267e = true;
            ArrayList arrayListJ0 = CollectionsKt.j0(this.f13274l.values());
            this.f13274l.clear();
            ArrayList<b> arrayListJ1 = CollectionsKt.j0(this.f13273k);
            this.f13273k.clear();
            Unit unit = Unit.f31176a;
            Iterator it = arrayListJ0.iterator();
            while (it.hasNext()) {
                Object obj = ((u) it.next()).f13287a;
                androidx.camera.camera2.pipe.media.h<T> hVar = this.f13264b;
                if (!u.b(obj)) {
                    obj = null;
                }
                hVar.a((T) obj);
            }
            for (b bVar : arrayListJ1) {
                I.f1339b.getClass();
                int i10 = I.f1343f;
                bVar.getClass();
                int i11 = u.f13286b;
                bVar.a(-1L, I.a(i10));
            }
        }
    }

    public final ArrayList e(long j10, long j11, boolean z10) {
        ArrayList arrayList = this.f13273k;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            b bVar = (b) obj;
            if (bVar.f13275a == z10 && bVar.f13278d < j10 && bVar.f13279e < j11) {
                arrayList2.add(obj);
            }
        }
        arrayList.removeAll(arrayList2);
        return arrayList2;
    }
}
