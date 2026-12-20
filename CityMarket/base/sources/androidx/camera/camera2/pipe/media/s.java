package androidx.camera.camera2.pipe.media;

import android.media.Image;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;

/* JADX INFO: compiled from: SharedOutputImage.kt */
/* JADX INFO: loaded from: classes.dex */
public interface s extends r {

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    @NotNull
    public static final a f13343V2 = a.f13344a;

    /* JADX INFO: compiled from: SharedOutputImage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/media/s$a;", "", "<init>", "()V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f13344a = new a();

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.media.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedOutputImage.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/media/s$a$a;", "Landroidx/camera/camera2/pipe/media/r;", "Landroidx/camera/camera2/pipe/media/s;", "outputImage", "Landroidx/camera/camera2/pipe/media/t;", "sharedReference", "<init>", "(Landroidx/camera/camera2/pipe/media/r;Landroidx/camera/camera2/pipe/media/t;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0175a implements r, s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final r f13345a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final t<r> f13346b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            public final p300se.a f13347c;

            public C0175a(@NotNull r outputImage, @NotNull t<r> sharedReference) {
                Intrinsics.checkNotNullParameter(outputImage, "outputImage");
                Intrinsics.checkNotNullParameter(sharedReference, "sharedReference");
                this.f13345a = outputImage;
                this.f13346b = sharedReference;
                this.f13347c = p300se.b.a(false);
            }

            @Override // androidx.camera.camera2.pipe.media.r
            /* JADX INFO: renamed from: F */
            public final int getF13304b() {
                return this.f13345a.getF13304b();
            }

            @Override // androidx.camera.camera2.pipe.media.r
            /* JADX INFO: renamed from: K */
            public final int getF13305c() {
                return this.f13345a.getF13305c();
            }

            @Override // java.lang.AutoCloseable
            public final void close() {
                if (this.f13347c.a()) {
                    t<r> tVar = this.f13346b;
                    if (tVar.f13349b.a() == 0) {
                        h<r> hVarB = tVar.f13350c.b(null);
                        Intrinsics.c(hVarB);
                        hVarB.a(tVar.f13348a);
                    }
                }
            }

            @Override // androidx.camera.camera2.pipe.media.o
            /* JADX INFO: renamed from: getTimestamp */
            public final long getF13312e() {
                return this.f13345a.getF13312e();
            }

            @Override // androidx.camera.camera2.pipe.media.s
            @NotNull
            public final C0175a j0() {
                int i10;
                boolean zCompareAndSet;
                C0175a c0175a = null;
                if (!this.f13347c.b()) {
                    t<r> tVar = this.f13346b;
                    p300se.c cVar = tVar.f13349b;
                    do {
                        int i11 = cVar.value;
                        i10 = i11 == 0 ? 0 : i11 + 1;
                        zCompareAndSet = p300se.c.f35965c.compareAndSet(cVar, i11, i10);
                        if (zCompareAndSet) {
                            se.f.a aVar = se.f.a.f35974a;
                            p300se.f fVar = cVar.f35966a;
                            if (fVar != aVar) {
                                fVar.getClass();
                                p300se.f.a("CAS(" + i11 + ", " + i10 + ')');
                            }
                        }
                    } while (!zCompareAndSet);
                    if ((i10 != 0 ? tVar.f13348a : null) != null) {
                        c0175a = new C0175a(this.f13345a, this.f13346b);
                    }
                }
                if (c0175a != null) {
                    return c0175a;
                }
                throw new IllegalStateException("Required value was null.");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // E.U
            @Nullable
            public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (this.f13347c.b()) {
                    return null;
                }
                K k10 = J.f31221a;
                if (Intrinsics.a(type, k10.b(s.class)) || Intrinsics.a(type, k10.b(r.class)) || Intrinsics.a(type, k10.b(o.class))) {
                    return this;
                }
                if (!Intrinsics.a(type, k10.b(Image.class))) {
                    return (T) this.f13345a.l(type);
                }
                throw new UnsupportedOperationException("Cannot unwrap " + this + " as android.media.Image. Use setFinalizerinstead and close all outstanding references.");
            }

            @NotNull
            public final String toString() {
                return this.f13345a.toString();
            }
        }

        private a() {
        }
    }

    @NotNull
    a.C0175a j0();
}
