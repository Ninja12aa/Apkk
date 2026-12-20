package androidx.camera.camera2.pipe.internal;

import E.D;
import E.H;
import E.I;
import E.K;
import E.L;
import E.Q;
import E.w;
import E.x;
import H.y;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.media.ImageReaderImageSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameDistributor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001\u000eB'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/camera/camera2/pipe/internal/k;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroidx/camera/camera2/pipe/t$a;", "LH/y;", "streamGraphImpl", "Landroidx/camera/camera2/pipe/internal/h;", "frameCaptureQueue", "", "isCameraTimebaseRealtime", "", "realtimeToMonotonicOffsetNs", "<init>", "(LH/y;Landroidx/camera/camera2/pipe/internal/h;ZJ)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k implements AutoCloseable, androidx.camera.camera2.pipe.t.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f13225g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final y f13226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f13227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final s<x> f13228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Set<androidx.camera.camera2.pipe.k> f13230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final j f13231f;

    /* JADX INFO: compiled from: FrameDistributor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/internal/k$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FrameDistributor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.camera.camera2.pipe.media.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map<H, s<androidx.camera.camera2.pipe.media.r>> f13232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.camera.camera2.pipe.media.m f13233b;

        public b(Map<H, s<androidx.camera.camera2.pipe.media.r>> map, androidx.camera.camera2.pipe.media.m mVar) {
            this.f13232a = map;
            this.f13233b = mVar;
        }

        @Override // androidx.camera.camera2.pipe.media.i
        public final void a(int i10, int i11, long j10, ImageReaderImageSource._o image) {
            s<androidx.camera.camera2.pipe.media.r> sVar = this.f13232a.get(H.a(i11));
            if (sVar == null) {
                throw new IllegalStateException(("Received unexpected images on " + this.f13233b + " from (" + ((Object) Q.b(i10)) + ", " + ((Object) H.b(i11)) + ')').toString());
            }
            s<androidx.camera.camera2.pipe.media.r> sVar2 = sVar;
            if (image == null) {
                int i12 = u.f13286b;
                I.f1339b.getClass();
                sVar2.b(j10, I.a(I.f1345h));
            } else {
                int i13 = u.f13286b;
                androidx.camera.camera2.pipe.media.r.f13341U2.getClass();
                Intrinsics.checkNotNullParameter(image, "image");
                sVar2.b(j10, image);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0134 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8 A[EDGE_INSN: B:90:0x01f8->B:91:0x01ff BREAK  A[LOOP:5: B:79:0x01a9->B:83:0x01c0]] */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0162, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17, types: [androidx.camera.camera2.pipe.internal.i] */
    public k(@NotNull y streamGraphImpl, @NotNull h frameCaptureQueue, boolean z10, long j10) {
        t tVar;
        int i10;
        List<androidx.camera.camera2.pipe.s.a> list;
        Iterator<T> it;
        androidx.camera.camera2.pipe.s.h hVar;
        Intrinsics.checkNotNullParameter(streamGraphImpl, "streamGraphImpl");
        Intrinsics.checkNotNullParameter(frameCaptureQueue, "frameCaptureQueue");
        this.f13226a = streamGraphImpl;
        this.f13227b = frameCaptureQueue;
        androidx.camera.camera2.pipe.media.q qVar = androidx.camera.camera2.pipe.media.q.f13340a;
        t.f13282c.getClass();
        this.f13228c = new s<>(0, qVar, t.f13283d, 1, null);
        p013ad.d dVar = streamGraphImpl.f2693g;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p174kotlin.collections.H.c(dVar.f10787i));
        Iterator it2 = ((p013ad.e) dVar.entrySet()).iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            int i11 = ((Q) entry.getKey()).f1385a;
            androidx.camera.camera2.pipe.media.m mVar = (androidx.camera.camera2.pipe.media.m) entry.getValue();
            final androidx.camera.camera2.pipe.k kVarA = this.f13226a.a(i11);
            if (kVarA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            androidx.camera.camera2.pipe.k.a aVarK = this.f13226a.k(i11);
            Intrinsics.c(aVarK);
            D d10 = aVarK.f13293b;
            Intrinsics.c(d10);
            f13225g.getClass();
            List<androidx.camera.camera2.pipe.s.a> list2 = aVarK.f13292a;
            if (!z10) {
                if (Build.VERSION.SDK_INT < 33) {
                    t.f13282c.getClass();
                    tVar = t.f13283d;
                    break;
                }
                List<androidx.camera.camera2.pipe.s.a> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it3 = list3.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            t.f13282c.getClass();
                            tVar = t.f13283d;
                            break;
                        }
                        androidx.camera.camera2.pipe.s.h hVar2 = ((androidx.camera.camera2.pipe.s.a) it3.next()).f13371e;
                        androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                        int i12 = androidx.camera.camera2.pipe.s.h.f13400d;
                        if (hVar2 != null && hVar2.f13401a == i12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                Log.d("CXCP", "Configuring " + ((Object) Q.b(i11)) + " with inexact monotonic-to-realtime timestamp matching rules.");
                            }
                            t.f13282c.getClass();
                            tVar = new t(-j10, 8333333L);
                            break;
                        }
                    }
                } else {
                    t.f13282c.getClass();
                    tVar = t.f13283d;
                    break;
                }
            } else if (Build.VERSION.SDK_INT >= 33) {
                List<androidx.camera.camera2.pipe.s.a> list4 = list2;
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    i10 = Build.VERSION.SDK_INT;
                    Long l9 = d10.f1327b;
                    if (i10 >= 29) {
                        t.f13282c.getClass();
                        tVar = t.f13283d;
                    } else {
                        t.f13282c.getClass();
                        tVar = t.f13283d;
                    }
                } else {
                    Iterator<T> it4 = list4.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            androidx.camera.camera2.pipe.s.h hVar3 = ((androidx.camera.camera2.pipe.s.a) it4.next()).f13371e;
                            if (hVar3 != null) {
                                androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                if (hVar3.f13401a == 0) {
                                }
                            }
                        } else {
                            i10 = Build.VERSION.SDK_INT;
                            Long l10 = d10.f1327b;
                            if ((i10 >= 29 || l10 == null || (l10.longValue() & 65536) == 0) && (i10 < 33 || l10 == null || (l10.longValue() & 2048) == 0)) {
                                t.f13282c.getClass();
                                tVar = t.f13283d;
                            }
                        }
                        if (Build.VERSION.SDK_INT >= 33) {
                            List<androidx.camera.camera2.pipe.s.a> list5 = list2;
                            if ((list5 instanceof Collection) && list5.isEmpty()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    list = list2;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                hVar = ((androidx.camera.camera2.pipe.s.a) it.next()).f13371e;
                                                androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                                int i13 = androidx.camera.camera2.pipe.s.h.f13399c;
                                                if (hVar == null) {
                                                    t.f13282c.getClass();
                                                    tVar = t.f13283d;
                                                }
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                hVar = ((androidx.camera.camera2.pipe.s.a) it.next()).f13371e;
                                                androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                                int i14 = androidx.camera.camera2.pipe.s.h.f13399c;
                                                if (hVar == null) {
                                                    t.f13282c.getClass();
                                                    tVar = t.f13283d;
                                                }
                                            }
                                        }
                                    }
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", "Configuring " + ((Object) Q.b(i11)) + " with inexact realtime-to-monotonic timestamp matching rules.");
                                }
                                t.f13282c.getClass();
                                tVar = new t(j10, 8333333L);
                            } else {
                                Iterator<T> it5 = list5.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        androidx.camera.camera2.pipe.s.h hVar4 = ((androidx.camera.camera2.pipe.s.a) it5.next()).f13371e;
                                        androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                        int i15 = androidx.camera.camera2.pipe.s.h.f13400d;
                                        if (hVar4 != null && hVar4.f13401a == i15) {
                                        }
                                    } else {
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            list = list2;
                                            if ((list instanceof Collection) || !list.isEmpty()) {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        hVar = ((androidx.camera.camera2.pipe.s.a) it.next()).f13371e;
                                                        androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                                        int i16 = androidx.camera.camera2.pipe.s.h.f13399c;
                                                        if (hVar == null && hVar.f13401a == i16) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            Log.d("CXCP", "Configuring " + ((Object) Q.b(i11)) + " with inexact realtime-to-monotonic timestamp matching rules.");
                                        }
                                        t.f13282c.getClass();
                                        tVar = new t(j10, 8333333L);
                                    }
                                    t.f13282c.getClass();
                                    tVar = t.f13283d;
                                }
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 33) {
                                list = list2;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            hVar = ((androidx.camera.camera2.pipe.s.a) it.next()).f13371e;
                                            androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                            int i17 = androidx.camera.camera2.pipe.s.h.f13399c;
                                            if (hVar == null) {
                                                t.f13282c.getClass();
                                                tVar = t.f13283d;
                                            }
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            hVar = ((androidx.camera.camera2.pipe.s.a) it.next()).f13371e;
                                            androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                                            int i18 = androidx.camera.camera2.pipe.s.h.f13399c;
                                            if (hVar == null) {
                                                t.f13282c.getClass();
                                                tVar = t.f13283d;
                                            }
                                        }
                                    }
                                }
                            }
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                Log.d("CXCP", "Configuring " + ((Object) Q.b(i11)) + " with inexact realtime-to-monotonic timestamp matching rules.");
                            }
                            t.f13282c.getClass();
                            tVar = new t(j10, 8333333L);
                        }
                    }
                }
            } else {
                i10 = Build.VERSION.SDK_INT;
                Long l11 = d10.f1327b;
                if (i10 >= 29) {
                    t.f13282c.getClass();
                    tVar = t.f13283d;
                } else {
                    t.f13282c.getClass();
                    tVar = t.f13283d;
                }
            }
            p013ad.d builder = new p013ad.d();
            Iterator<androidx.camera.camera2.pipe.s> it6 = kVarA.f13290b.iterator();
            while (it6.hasNext()) {
                builder.put(H.a(it6.next().getF2714a()), new s(0, androidx.camera.camera2.pipe.media.f.f13337a, tVar, 1, null));
                it2 = it2;
            }
            Iterator it7 = it2;
            Intrinsics.checkNotNullParameter(builder, "builder");
            final p013ad.d dVarC = builder.c();
            mVar.T0(new b(dVarC, mVar));
            mVar.r0(new androidx.camera.camera2.pipe.media.g() { // from class: androidx.camera.camera2.pipe.internal.i
                @Override // androidx.camera.camera2.pipe.media.g
                public final void a(long j11, Set outputIds) {
                    k.a aVar = k.f13225g;
                    Intrinsics.checkNotNullParameter(outputIds, "outputIds");
                    List<androidx.camera.camera2.pipe.s> list6 = kVarA.f13290b;
                    int size = list6.size();
                    for (int i19 = 0; i19 < size; i19++) {
                        int iP = list6.get(i19).getF2714a();
                        if (!outputIds.contains(H.a(iP))) {
                            Object obj = dVarC.get(H.a(iP));
                            if (obj == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            int i20 = u.f13286b;
                            I.f1339b.getClass();
                            ((s) obj).b(j11, I.a(I.f1341d));
                        }
                    }
                }
            });
            linkedHashMap.put(key, dVarC);
            it2 = it7;
        }
        this.f13229d = linkedHashMap;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(setKeySet, 10));
        Iterator it8 = setKeySet.iterator();
        while (it8.hasNext()) {
            androidx.camera.camera2.pipe.k kVarA2 = this.f13226a.a(((Q) it8.next()).f1385a);
            if (kVarA2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(kVarA2);
        }
        this.f13230e = CollectionsKt.l0(arrayList);
        this.f13231f = new j(0);
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(@NotNull L requestMetadata, long j10, @NotNull C1386n result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        int i10 = u.f13286b;
        this.f13228c.b(j10, result);
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void M(@NotNull androidx.camera.camera2.pipe.t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        h.a aVarA = this.f13227b.a(request);
        if (aVarA != null) {
            I.f1339b.getClass();
            aVarA.a(I.f1343f);
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void S(@NotNull L requestMetadata, long j10, long j11) {
        h.a aVarA;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        FrameState frameState = new FrameState(requestMetadata, j10, j11, this.f13230e, null);
        this.f13228c.c(j10, j11, j10, frameState.f13177e);
        int f10762b = frameState.f13178f.getF31201c();
        for (int i10 = 0; i10 < f10762b; i10++) {
            FrameState.d dVar = (FrameState.d) frameState.f13178f.get(i10);
            Object obj = this.f13229d.get(Q.a(dVar.f13185c));
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object obj2 = ((Map) obj).get(H.a(dVar.f13186d));
            if (obj2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            s sVar = (s) obj2;
            sVar.c(j10, j11, j11, dVar);
            if (!requestMetadata.f().keySet().contains(Q.a(dVar.f13185c))) {
                sVar.a(frameState.f13174b);
            }
        }
        l frame = new l(frameState, null, 2, null);
        this.f13231f.getClass();
        Intrinsics.checkNotNullParameter(frame, "it");
        if (requestMetadata.getF11728b() || (aVarA = this.f13227b.a(requestMetadata.getF11729c())) == null) {
            frame.a();
            return;
        }
        Intrinsics.checkNotNullParameter(frame, "frame");
        int i11 = u.f13286b;
        if (!aVarA.f13219c.W(u.a(frame))) {
            frame.a();
            return;
        }
        synchronized (aVarA) {
            arrayList = aVarA.f13220d;
            aVarA.f13220d = null;
            Unit unit = Unit.f31176a;
        }
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                w.a listener = (w.a) arrayList.get(i12);
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (frame.f13236c.b()) {
                    throw new IllegalStateException(("Cannot add Frame.Listener, " + frame + " is closed!").toString());
                }
                FrameState frameState2 = frame.f13234a;
                frameState2.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                r rVar = new r(listener);
                frameState2.f13181i.add(rVar);
                int i13 = FrameState.e.f13189a[frameState2.f13179g.value.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        rVar.a(frameState2.f13174b, frameState2.f13175c);
                    } else if (i13 == 3) {
                        rVar.b(frameState2.f13174b, frameState2.f13175c);
                    } else {
                        if (i13 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        long j12 = frameState2.f13174b;
                        long j13 = frameState2.f13175c;
                        rVar.b(j12, j13);
                        rVar.a(j12, j13);
                        if (rVar.f13262e.a()) {
                            rVar.f13258a.d();
                        }
                    }
                } else if (rVar.f13259b.a()) {
                    rVar.f13258a.a();
                }
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13227b.close();
        this.f13228c.close();
        Iterator it = this.f13229d.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((s) it2.next()).close();
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void e(@NotNull L requestMetadata, long j10, @NotNull K requestFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        int i10 = u.f13286b;
        I.f1339b.getClass();
        this.f13228c.b(j10, I.a(I.f1342e));
        if (requestFailure.getF12930d()) {
            return;
        }
        Iterator<Q> it = requestMetadata.f().keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f13229d.get(Q.a(it.next().f1385a));
            if (map != null) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    ((s) it2.next()).a(j10);
                }
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void m(@NotNull L requestMetadata, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Map map = (Map) this.f13229d.get(Q.a(i10));
        if (map == null) {
            return;
        }
        if (this.f13226a.k(i10) == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (!map.containsKey(H.a(i11))) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((s) it.next()).a(j10);
        }
    }
}
