package androidx.camera.camera2.pipe.internal;

import E.H;
import E.Q;
import E.w;
import android.util.Log;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/internal/l;", "LE/w;", "Landroidx/camera/camera2/pipe/internal/FrameState;", "frameState", "", "LE/Q;", "imageStreams", "<init>", "(Landroidx/camera/camera2/pipe/internal/FrameState;Ljava/util/Set;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FrameState f13234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Set<Q> f13235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.a f13236c;

    public l(@NotNull FrameState frameState, @NotNull Set<Q> imageStreams) {
        Intrinsics.checkNotNullParameter(frameState, "frameState");
        Intrinsics.checkNotNullParameter(imageStreams, "imageStreams");
        this.f13234a = frameState;
        this.f13235b = imageStreams;
        p013ad.b bVar = frameState.f13178f;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(bVar, 10));
        ListIterator listIterator = bVar.listIterator(0);
        while (true) {
            ad.b.c cVar = (ad.b.c) listIterator;
            if (!cVar.hasNext()) {
                CollectionsKt.l0(arrayList);
                this.f13236c = p300se.b.a(false);
                return;
            }
            arrayList.add(H.a(((FrameState.d) cVar.next()).f13186d));
        }
    }

    public l(FrameState frameState, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            p013ad.b bVar = frameState.f13178f;
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(bVar, 10));
            ListIterator listIterator = bVar.listIterator(0);
            while (true) {
                ad.b.c cVar = (ad.b.c) listIterator;
                if (!cVar.hasNext()) {
                    break;
                } else {
                    arrayList.add(Q.a(((FrameState.d) cVar.next()).f13185c));
                }
            }
            set = CollectionsKt.l0(arrayList);
        }
        this(frameState, set);
    }

    public final boolean a() {
        if (!this.f13236c.a()) {
            return false;
        }
        FrameState frameState = this.f13234a;
        frameState.f13177e.b();
        p013ad.b bVar = frameState.f13178f;
        int f31201c = bVar.getF31201c();
        for (int i10 = 0; i10 < f31201c; i10++) {
            FrameState.d dVar = (FrameState.d) bVar.get(i10);
            if (this.f13235b.contains(Q.a(dVar.f13185c))) {
                dVar.b();
            }
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        a();
    }

    public final void finalize() {
        if (a()) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to close " + this + "! This indicates a memory leak and could cause the camera to stall, or images to be lost.");
            }
        }
    }

    @NotNull
    public final String toString() {
        return this.f13234a.toString();
    }
}
