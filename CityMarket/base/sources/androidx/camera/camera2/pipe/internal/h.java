package androidx.camera.camera2.pipe.internal;

import E.I;
import E.w;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: FrameCaptureQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/h;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f13214a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<a> f13215b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13216c;

    /* JADX INFO: compiled from: FrameCaptureQueue.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/h$a;", "", "Landroidx/camera/camera2/pipe/t;", "request", "<init>", "(Landroidx/camera/camera2/pipe/internal/h;Landroidx/camera/camera2/pipe/t;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final androidx.camera.camera2.pipe.t f13217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p300se.a f13218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final C3304t f13219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public ArrayList f13220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ h f13221e;

        public a(@NotNull h hVar, androidx.camera.camera2.pipe.t request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f13221e = hVar;
            this.f13217a = request;
            this.f13218b = p300se.b.a(false);
            this.f13219c = C3279g.b();
            this.f13220d = new ArrayList();
        }

        public final void a(int i10) {
            ArrayList arrayList;
            int i11 = u.f13286b;
            if (this.f13219c.W(u.a(I.a(i10)))) {
                synchronized (this) {
                    arrayList = this.f13220d;
                    this.f13220d = null;
                    Unit unit = Unit.f31176a;
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        ((w.a) arrayList.get(i12)).d();
                    }
                }
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.f13218b.a()) {
                I.f1339b.getClass();
                a(I.f1341d);
                int i10 = u.f13286b;
                C3304t c3304t = this.f13219c;
                Object obj = null;
                if (c3304t.B0() && !c3304t.isCancelled()) {
                    Object obj2 = ((u) c3304t.J()).f13287a;
                    if (u.b(obj2)) {
                        obj = obj2;
                    }
                }
                w wVar = (w) obj;
                if (wVar != null) {
                    wVar.close();
                }
                h hVar = this.f13221e;
                synchronized (hVar.f13214a) {
                    hVar.f13215b.remove(this);
                }
            }
        }
    }

    @Nullable
    public final a a(@NotNull androidx.camera.camera2.pipe.t request) {
        a next;
        Intrinsics.checkNotNullParameter(request, "request");
        synchronized (this.f13214a) {
            try {
                a aVar = null;
                if (this.f13216c) {
                    return null;
                }
                Iterator<a> it = this.f13215b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.a(next.f13217a, request));
                a aVar2 = next;
                if (aVar2 != null) {
                    this.f13215b.remove(aVar2);
                    aVar = aVar2;
                }
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f13214a) {
            if (this.f13216c) {
                return;
            }
            this.f13216c = true;
            Unit unit = Unit.f31176a;
            for (a aVar : this.f13215b) {
                I.f1339b.getClass();
                aVar.a(I.f1343f);
            }
            this.f13215b.clear();
        }
    }
}
