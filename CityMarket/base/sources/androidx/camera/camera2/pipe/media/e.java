package androidx.camera.camera2.pipe.media;

import E.H;
import E.P;
import E0.C0582c;
import E0.C0584e;
import E0.C0585f;
import android.hardware.camera2.MultiResolutionImageReader;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.text.CharsKt;

/* JADX INFO: compiled from: AndroidImageReaders.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0019Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/camera/camera2/pipe/media/e;", "Landroidx/camera/camera2/pipe/media/l;", "Landroid/media/ImageReader$OnImageAvailableListener;", "", "Landroid/hardware/camera2/MultiResolutionImageReader;", "multiResolutionImageReader", "LE/P;", "streamFormat", "", "capacity", "LE/Q;", "streamId", "", "Landroid/hardware/camera2/params/OutputConfiguration;", "outputConfigurations", "", "Landroid/hardware/camera2/params/MultiResolutionStreamInfo;", "LE/H;", "streamInfoToOutputIdMap", "Landroid/view/Surface;", "surfaceToOutputIdMap", "", "concurrentOutputsEnabled", "<init>", "(Landroid/hardware/camera2/MultiResolutionImageReader;IIILjava/util/List;Ljava/util/Map;Ljava/util/Map;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e implements l, ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f13326k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final MultiResolutionImageReader f13327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<OutputConfiguration> f13331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<MultiResolutionStreamInfo, H> f13332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Map<Surface, H> f13333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p300se.e f13335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p300se.e f13336j;

    /* JADX INFO: compiled from: AndroidImageReaders.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/media/e$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static e a(@NotNull androidx.camera.camera2.pipe.k cameraStream, int i10, @NotNull Executor executor, @Nullable Long l9) {
            MultiResolutionImageReader multiResolutionImageReaderD;
            Intrinsics.checkNotNullParameter(cameraStream, "cameraStream");
            Intrinsics.checkNotNullParameter(executor, "executor");
            List<androidx.camera.camera2.pipe.s> outputs = cameraStream.f13290b;
            if (outputs.isEmpty()) {
                throw new IllegalArgumentException((cameraStream + " outputs cannot be empty!").toString());
            }
            int iA = ((androidx.camera.camera2.pipe.s) CollectionsKt.I(outputs)).a();
            Intrinsics.checkNotNullParameter(outputs, "outputs");
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (i10 <= 0) {
                throw new IllegalArgumentException(p183l7.i.h("Capacity (", i10, ") must be > 0").toString());
            }
            if (i10 > 54) {
                throw new IllegalArgumentException("Capacity for creating new ImageSources is restricted to 54. Android has undocumented internal limits that are different depending on which device the MultiResolutionImageReader is created on.");
            }
            if (l9 != null && Build.VERSION.SDK_INT < 36) {
                G.i.f2339a.getClass();
                if (G.i.a()) {
                    Log.w("CXCP", "Usage flags are only supported for API >= 36. Creating multiresolution image reader without usage flag.");
                }
            }
            List<androidx.camera.camera2.pipe.s> list = outputs;
            LinkedHashMap linkedHashMap = new LinkedHashMap(p174kotlin.ranges.b.a(p174kotlin.collections.H.c(p174kotlin.collections.q.m(list, 10))));
            for (androidx.camera.camera2.pipe.s sVar : list) {
                C0585f.p();
                Pair pairA = u.a(C0582c.e(sVar.g().getWidth(), sVar.g().getHeight(), sVar.c()), H.a(sVar.p()));
                linkedHashMap.put(pairA.c(), pairA.d());
            }
            Set setKeySet = linkedHashMap.keySet();
            if (l9 == null || Build.VERSION.SDK_INT < 36) {
                C0584e.u();
                multiResolutionImageReaderD = C0582c.d(setKeySet, iA, i10);
            } else {
                multiResolutionImageReaderD = new MultiResolutionImageReader(setKeySet, iA, i10, l9.longValue());
            }
            Collection collectionCreateInstancesForMultiResolutionOutput = OutputConfiguration.createInstancesForMultiResolutionOutput(multiResolutionImageReaderD);
            Intrinsics.checkNotNullExpressionValue(collectionCreateInstancesForMultiResolutionOutput, "createInstancesForMultiResolutionOutput(...)");
            List listI0 = CollectionsKt.i0(collectionCreateInstancesForMultiResolutionOutput);
            if (listI0.size() != outputs.size()) {
                throw new IllegalStateException("Check failed.");
            }
            p013ad.d dVarB = p174kotlin.collections.H.b();
            for (Pair pair : CollectionsKt.n0(listI0, list)) {
                OutputConfiguration outputConfiguration = (OutputConfiguration) pair.a();
                androidx.camera.camera2.pipe.s sVar2 = (androidx.camera.camera2.pipe.s) pair.b();
                Surface surface = outputConfiguration.getSurface();
                if (surface == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                dVarB.put(surface, H.a(sVar2.p()));
            }
            p013ad.d dVarA = p174kotlin.collections.H.a(dVarB);
            P.a aVar = P.f1359b;
            e eVar = new e(multiResolutionImageReaderD, iA, i10, cameraStream.f13289a, listI0, linkedHashMap, dVarA, false, null);
            multiResolutionImageReaderD.setOnImageAvailableListener(eVar, executor);
            return eVar;
        }
    }

    private e(MultiResolutionImageReader multiResolutionImageReader, int i10, int i11, int i12, List<OutputConfiguration> outputConfigurations, Map<MultiResolutionStreamInfo, H> streamInfoToOutputIdMap, Map<Surface, H> surfaceToOutputIdMap, boolean z10) {
        Intrinsics.checkNotNullParameter(multiResolutionImageReader, "multiResolutionImageReader");
        Intrinsics.checkNotNullParameter(outputConfigurations, "outputConfigurations");
        Intrinsics.checkNotNullParameter(streamInfoToOutputIdMap, "streamInfoToOutputIdMap");
        Intrinsics.checkNotNullParameter(surfaceToOutputIdMap, "surfaceToOutputIdMap");
        this.f13327a = multiResolutionImageReader;
        this.f13328b = i10;
        this.f13329c = i11;
        this.f13330d = i12;
        this.f13331e = outputConfigurations;
        this.f13332f = streamInfoToOutputIdMap;
        this.f13333g = surfaceToOutputIdMap;
        this.f13334h = z10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p174kotlin.collections.H.c(surfaceToOutputIdMap.size()));
        Iterator<T> it = surfaceToOutputIdMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), M.b(entry.getValue()));
        }
        this.f13335i = p300se.b.d(null);
        this.f13336j = p300se.b.d(null);
    }

    public /* synthetic */ e(MultiResolutionImageReader multiResolutionImageReader, int i10, int i11, int i12, List list, Map map, Map map2, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(multiResolutionImageReader, i10, i11, i12, list, map, map2, z10);
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void N0(@Nullable j jVar) {
        this.f13336j.c(jVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13327a.close();
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void flush() {
        this.f13327a.flush();
    }

    @Override // androidx.camera.camera2.pipe.media.l
    @NotNull
    public final Surface getSurface() {
        Surface surface = this.f13327a.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        return surface;
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void h0(@Nullable ImageReaderImageSource.a aVar) {
        this.f13335i.c(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        K k10 = J.f31221a;
        if (Intrinsics.a(type, k10.b(e.class))) {
            return this;
        }
        if (Intrinsics.a(type, k10.b(C0585f.m()))) {
            return (T) this.f13327a;
        }
        return null;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(@Nullable ImageReader imageReader) {
        l.a aVar;
        Image imageAcquireNextImage = imageReader != null ? imageReader.acquireNextImage() : null;
        if (imageAcquireNextImage != null) {
            l.b bVar = (l.b) this.f13335i.value;
            if (bVar == null) {
                imageAcquireNextImage.close();
                return;
            }
            MultiResolutionStreamInfo streamInfoForImageReader = this.f13327a.getStreamInfoForImageReader(imageReader);
            Intrinsics.checkNotNullExpressionValue(streamInfoForImageReader, "getStreamInfoForImageReader(...)");
            H h10 = this.f13332f.get(streamInfoForImageReader);
            if (h10 != null) {
                int i10 = h10.f1338a;
                if (!this.f13334h && (aVar = (l.a) this.f13336j.value) != null) {
                    aVar.a(imageAcquireNextImage.getTimestamp(), M.b(H.a(i10)));
                }
                bVar.a(this.f13330d, i10, new androidx.camera.camera2.pipe.media.a(imageAcquireNextImage));
                return;
            }
            throw new IllegalStateException((this + ": Failed to find OutputId for " + imageReader + " based on streamInfo " + streamInfoForImageReader + '!').toString());
        }
    }

    @NotNull
    public final String toString() {
        String strN = CollectionsKt.N(this.f13332f.keySet(), null, "[", "]", 0, new d(), 25);
        StringBuilder sb2 = new StringBuilder("MultiResolutionImageReader@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        sb2.append('-');
        sb2.append(P.c(this.f13328b));
        sb2.append('-');
        sb2.append(strN);
        return sb2.toString();
    }
}
