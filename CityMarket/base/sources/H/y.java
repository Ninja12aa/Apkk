package H;

import E.D;
import E.H;
import E.InterfaceC0570k;
import E.P;
import E.Q;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.C1399u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamGraphImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0004\u000f\u0010\u0011\u0012B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"LH/y;", "Landroidx/camera/camera2/pipe/v;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "Landroidx/camera/camera2/pipe/media/n;", "imageSources", "LYc/a;", "LE/k;", "cameraControllerProvider", "<init>", "(Landroidx/camera/camera2/pipe/g;Landroidx/camera/camera2/pipe/CameraGraph$a;Landroidx/camera/camera2/pipe/media/n;LYc/a;)V", "c", "d", "b", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y implements androidx.camera.camera2.pipe.v, AutoCloseable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f2677k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final p300se.c f2678l = p300se.b.b(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final p300se.c f2679m = p300se.b.b(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final p300se.c f2680n = p300se.b.b(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final p300se.c f2681o = p300se.b.b(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final p300se.c f2682p = p300se.b.b(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final List<androidx.camera.camera2.pipe.s.d> f2683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final e f2684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final List<P> f2685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final f f2686t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f2687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f2688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.media.n f2689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<c> f2691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p013ad.d f2693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Object f2694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList f2695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ArrayList f2696j;

    /* JADX INFO: compiled from: StreamGraphImpl.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"LH/y$a;", "", "<init>", "()V", "Lse/c;", "streamIds", "Lse/c;", "outputIds", "inputIds", "configIds", "groupIds", "", "Landroidx/camera/camera2/pipe/s$d;", "previewOutputTypes", "Ljava/util/List;", "Ljava/util/Comparator;", "Landroidx/camera/camera2/pipe/k;", "Lkotlin/Comparator;", "previewOutputTypesComparator", "Ljava/util/Comparator;", "LE/P;", "previewFormats", "previewFormatComparator", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: StreamGraphImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LH/y$b;", "Landroidx/camera/camera2/pipe/p;", "LE/F;", "id", "", "maxImages", "LE/P;", "format", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.camera.camera2.pipe.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2699c;

        private b(int i10, int i11, int i12) {
            this.f2697a = i10;
            this.f2698b = i11;
            this.f2699c = i12;
        }

        public /* synthetic */ b(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, i12);
        }

        @Override // androidx.camera.camera2.pipe.p
        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getF2699c() {
            return this.f2699c;
        }

        @Override // androidx.camera.camera2.pipe.p
        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getF2698b() {
            return this.f2698b;
        }

        @Override // androidx.camera.camera2.pipe.p
        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getF2697a() {
            return this.f2697a;
        }
    }

    /* JADX INFO: compiled from: StreamGraphImpl.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LH/y$c;", "", "id", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "", "groupNumber", "Landroid/hardware/camera2/params/OutputConfiguration;", "externalOutputConfig", "Landroidx/camera/camera2/pipe/s$d;", "deferredOutputType", "Landroidx/camera/camera2/pipe/s$c;", "mirrorMode", "Landroidx/camera/camera2/pipe/s$h;", "timestampBase", "Landroidx/camera/camera2/pipe/s$b;", "dynamicRangeProfile", "Landroidx/camera/camera2/pipe/s$f;", "streamUseCase", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "", "Landroidx/camera/camera2/pipe/s$e;", "sensorPixelModes", "<init>", "(ILandroid/util/Size;ILjava/lang/String;Ljava/lang/Integer;Landroid/hardware/camera2/params/OutputConfiguration;Landroidx/camera/camera2/pipe/s$d;Landroidx/camera/camera2/pipe/s$c;Landroidx/camera/camera2/pipe/s$h;Landroidx/camera/camera2/pipe/s$b;Landroidx/camera/camera2/pipe/s$f;Landroidx/camera/camera2/pipe/s$g;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Size f2701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f2703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Integer f2704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final OutputConfiguration f2705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.d f2706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.c f2707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.h f2708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.b f2709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.f f2710k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.g f2711l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public final List<androidx.camera.camera2.pipe.s.e> f2712m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @NotNull
        public final ArrayList f2713n;

        private c(int i10, Size size, int i11, String camera, Integer num, OutputConfiguration outputConfiguration, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, androidx.camera.camera2.pipe.s.g gVar, List<androidx.camera.camera2.pipe.s.e> sensorPixelModes) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
            this.f2700a = i10;
            this.f2701b = size;
            this.f2702c = i11;
            this.f2703d = camera;
            this.f2704e = num;
            this.f2705f = outputConfiguration;
            this.f2706g = dVar;
            this.f2707h = cVar;
            this.f2708i = hVar;
            this.f2709j = bVar;
            this.f2710k = fVar;
            this.f2711l = gVar;
            this.f2712m = sensorPixelModes;
            this.f2713n = new ArrayList();
        }

        public /* synthetic */ c(int i10, Size size, int i11, String str, Integer num, OutputConfiguration outputConfiguration, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, androidx.camera.camera2.pipe.s.g gVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, size, i11, str, num, outputConfiguration, dVar, cVar, hVar, bVar, fVar, gVar, list);
        }

        @NotNull
        public final String toString() {
            return "OutputConfig-" + this.f2700a;
        }
    }

    /* JADX INFO: compiled from: StreamGraphImpl.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LH/y$d;", "Landroidx/camera/camera2/pipe/s;", "LE/H;", "id", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "Landroidx/camera/camera2/pipe/s$c;", "mirrorMode", "Landroidx/camera/camera2/pipe/s$h;", "timestampBase", "Landroidx/camera/camera2/pipe/s$b;", "dynamicRangeProfile", "Landroidx/camera/camera2/pipe/s$f;", "streamUseCase", "Landroidx/camera/camera2/pipe/s$d;", "outputType", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "<init>", "(ILandroid/util/Size;ILjava/lang/String;Landroidx/camera/camera2/pipe/s$c;Landroidx/camera/camera2/pipe/s$h;Landroidx/camera/camera2/pipe/s$b;Landroidx/camera/camera2/pipe/s$f;Landroidx/camera/camera2/pipe/s$d;Landroidx/camera/camera2/pipe/s$g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements androidx.camera.camera2.pipe.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Size f2715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f2717d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.c f2718e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.h f2719f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.b f2720g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.f f2721h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.d f2722i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.s.g f2723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public androidx.camera.camera2.pipe.k f2724k;

        private d(int i10, Size size, int i11, String camera, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.g gVar) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(camera, "camera");
            this.f2714a = i10;
            this.f2715b = size;
            this.f2716c = i11;
            this.f2717d = camera;
            this.f2718e = cVar;
            this.f2719f = hVar;
            this.f2720g = bVar;
            this.f2721h = fVar;
            this.f2722i = dVar;
            this.f2723j = gVar;
        }

        public /* synthetic */ d(int i10, Size size, int i11, String str, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.g gVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, size, i11, str, (i12 & 16) != 0 ? null : cVar, (i12 & 32) != 0 ? null : hVar, (i12 & 64) != 0 ? null : bVar, (i12 & 128) != 0 ? null : fVar, (i12 & 256) != 0 ? null : dVar, (i12 & 512) != 0 ? null : gVar, null);
        }

        public /* synthetic */ d(int i10, Size size, int i11, String str, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, size, i11, str, cVar, hVar, bVar, fVar, dVar, gVar);
        }

        @Override // androidx.camera.camera2.pipe.s
        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getF2716c() {
            return this.f2716c;
        }

        @Override // androidx.camera.camera2.pipe.s
        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getF2717d() {
            return this.f2717d;
        }

        @Override // androidx.camera.camera2.pipe.s
        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final Size getF2715b() {
            return this.f2715b;
        }

        @Override // androidx.camera.camera2.pipe.s
        @NotNull
        public final androidx.camera.camera2.pipe.k h() {
            androidx.camera.camera2.pipe.k kVar = this.f2724k;
            if (kVar != null) {
                return kVar;
            }
            Intrinsics.l("stream");
            throw null;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final androidx.camera.camera2.pipe.s.f getF2721h() {
            return this.f2721h;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final androidx.camera.camera2.pipe.s.c getF2718e() {
            return this.f2718e;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final androidx.camera.camera2.pipe.s.g getF2723j() {
            return this.f2723j;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public final androidx.camera.camera2.pipe.s.b getF2720g() {
            return this.f2720g;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: m, reason: from getter */
        public final androidx.camera.camera2.pipe.s.h getF2719f() {
            return this.f2719f;
        }

        @Override // androidx.camera.camera2.pipe.s
        @Nullable
        /* JADX INFO: renamed from: n, reason: from getter */
        public final androidx.camera.camera2.pipe.s.d getF2722i() {
            return this.f2722i;
        }

        @Override // androidx.camera.camera2.pipe.s
        /* JADX INFO: renamed from: p, reason: from getter */
        public final int getF2714a() {
            return this.f2714a;
        }

        @NotNull
        public final String toString() {
            return H.b(this.f2714a);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            Iterator<T> it = ((androidx.camera.camera2.pipe.k) t10).f13290b.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            androidx.camera.camera2.pipe.s sVar = (androidx.camera.camera2.pipe.s) it.next();
            List<androidx.camera.camera2.pipe.s.d> list = y.f2683q;
            androidx.camera.camera2.pipe.s.d f2722i = sVar.getF2722i();
            Intrinsics.checkNotNullParameter(list, "<this>");
            Integer numValueOf = Integer.valueOf(list.indexOf(f2722i));
            while (it.hasNext()) {
                androidx.camera.camera2.pipe.s sVar2 = (androidx.camera.camera2.pipe.s) it.next();
                List<androidx.camera.camera2.pipe.s.d> list2 = y.f2683q;
                androidx.camera.camera2.pipe.s.d f2722i2 = sVar2.getF2722i();
                Intrinsics.checkNotNullParameter(list2, "<this>");
                Integer numValueOf2 = Integer.valueOf(list2.indexOf(f2722i2));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            Iterator<T> it2 = ((androidx.camera.camera2.pipe.k) t11).f13290b.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            androidx.camera.camera2.pipe.s sVar3 = (androidx.camera.camera2.pipe.s) it2.next();
            List<androidx.camera.camera2.pipe.s.d> list3 = y.f2683q;
            androidx.camera.camera2.pipe.s.d f2722i3 = sVar3.getF2722i();
            Intrinsics.checkNotNullParameter(list3, "<this>");
            Integer numValueOf3 = Integer.valueOf(list3.indexOf(f2722i3));
            while (it2.hasNext()) {
                androidx.camera.camera2.pipe.s sVar4 = (androidx.camera.camera2.pipe.s) it2.next();
                List<androidx.camera.camera2.pipe.s.d> list4 = y.f2683q;
                androidx.camera.camera2.pipe.s.d f2722i4 = sVar4.getF2722i();
                Intrinsics.checkNotNullParameter(list4, "<this>");
                Integer numValueOf4 = Integer.valueOf(list4.indexOf(f2722i4));
                if (numValueOf3.compareTo(numValueOf4) < 0) {
                    numValueOf3 = numValueOf4;
                }
            }
            return p029bd.a.a(numValueOf, numValueOf3);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            Iterator<T> it = ((androidx.camera.camera2.pipe.k) t10).f13290b.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Integer numValueOf = Integer.valueOf(y.f2685s.indexOf(P.a(((androidx.camera.camera2.pipe.s) it.next()).getF2716c())));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(y.f2685s.indexOf(P.a(((androidx.camera.camera2.pipe.s) it.next()).getF2716c())));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            Iterator<T> it2 = ((androidx.camera.camera2.pipe.k) t11).f13290b.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Integer numValueOf3 = Integer.valueOf(y.f2685s.indexOf(P.a(((androidx.camera.camera2.pipe.s) it2.next()).getF2716c())));
            while (it2.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(y.f2685s.indexOf(P.a(((androidx.camera.camera2.pipe.s) it2.next()).getF2716c())));
                if (numValueOf3.compareTo(numValueOf4) < 0) {
                    numValueOf3 = numValueOf4;
                }
            }
            return p029bd.a.a(numValueOf, numValueOf3);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g<T> implements Comparator {
        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            ArrayList arrayList;
            Iterator it = ((c) t10).f2713n.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            androidx.camera.camera2.pipe.k kVar = (androidx.camera.camera2.pipe.k) it.next();
            y yVar = y.this;
            Integer numValueOf = Integer.valueOf(yVar.f2695i.indexOf(kVar));
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = yVar.f2695i;
                if (!zHasNext) {
                    break;
                }
                Integer numValueOf2 = Integer.valueOf(arrayList.indexOf((androidx.camera.camera2.pipe.k) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            Iterator it2 = ((c) t11).f2713n.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Integer numValueOf3 = Integer.valueOf(arrayList.indexOf((androidx.camera.camera2.pipe.k) it2.next()));
            while (it2.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(arrayList.indexOf((androidx.camera.camera2.pipe.k) it2.next()));
                if (numValueOf3.compareTo(numValueOf4) > 0) {
                    numValueOf3 = numValueOf4;
                }
            }
            return p029bd.a.a(numValueOf, numValueOf3);
        }
    }

    static {
        androidx.camera.camera2.pipe.s.d.f13383a.getClass();
        f2683q = p174kotlin.collections.p.g(androidx.camera.camera2.pipe.s.d.f13385c, androidx.camera.camera2.pipe.s.d.f13386d);
        f2684r = new e();
        P.f1359b.getClass();
        f2685s = p174kotlin.collections.p.g(P.a(0), P.a(P.f1360c));
        f2686t = new f();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.collections.z] */
    public y(@NotNull androidx.camera.camera2.pipe.g cameraMetadata, @NotNull CameraGraph.a graphConfig, @NotNull androidx.camera.camera2.pipe.media.n imageSources, @NotNull Yc.a<InterfaceC0570k> cameraControllerProvider) {
        boolean z10;
        Object arrayList;
        ArrayList arrayListV;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        androidx.camera.camera2.pipe.s.d dVar;
        OutputConfiguration outputConfiguration;
        y yVar = this;
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(imageSources, "imageSources");
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        yVar.f2687a = cameraMetadata;
        yVar.f2688b = graphConfig;
        yVar.f2689c = imageSources;
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i10 = Build.VERSION.SDK_INT;
        int i11 = graphConfig.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (CameraGraph.d.a(i11, 0)) {
            androidx.camera.camera2.pipe.g.f13131T2.getClass();
            if (!androidx.camera.camera2.pipe.g.a.c(cameraMetadata)) {
                Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
                CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
                Integer num = (Integer) cameraMetadata.l0(INFO_SUPPORTED_HARDWARE_LEVEL);
                if (num == null || num.intValue() != 0) {
                    if (i10 >= 28) {
                        Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
                        Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
                        Integer num2 = (Integer) cameraMetadata.l0(INFO_SUPPORTED_HARDWARE_LEVEL);
                        z10 = num2 == null || num2.intValue() != 4;
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator<List<androidx.camera.camera2.pipe.k.a>> it = graphConfig.f12444c.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a aVar = f2677k;
            if (!zHasNext) {
                Iterator<androidx.camera.camera2.pipe.k.a> it2 = yVar.f2688b.f12443b.iterator();
                while (it2.hasNext()) {
                    androidx.camera.camera2.pipe.k.a next = it2.next();
                    Iterator<androidx.camera.camera2.pipe.s.a> it3 = next.f13292a.iterator();
                    while (it3.hasNext()) {
                        androidx.camera.camera2.pipe.s.a next2 = it3.next();
                        if (!linkedHashMap.containsKey(next2)) {
                            aVar.getClass();
                            int iB = f2681o.b();
                            Size size = next2.f13367a;
                            String str = next2.f13369c;
                            String str2 = str == null ? yVar.f2688b.f12442a : str;
                            Integer num3 = (Integer) linkedHashMap3.get(next);
                            if (z10) {
                                androidx.camera.camera2.pipe.s.a.c cVar = next2 instanceof androidx.camera.camera2.pipe.s.a.c ? (androidx.camera.camera2.pipe.s.a.c) next2 : null;
                                if (cVar != null) {
                                    dVar = cVar.f13377k;
                                } else {
                                    dVar = null;
                                }
                            } else {
                                dVar = null;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                androidx.camera.camera2.pipe.s.a.b bVar = next2 instanceof androidx.camera.camera2.pipe.s.a.b ? (androidx.camera.camera2.pipe.s.a.b) next2 : null;
                                outputConfiguration = bVar != null ? bVar.f13376k : null;
                            } else {
                                outputConfiguration = null;
                            }
                            c cVar2 = new c(iB, size, next2.f13368b, str2, num3, outputConfiguration, dVar, next2.f13370d, next2.f13371e, next2.f13372f, next2.f13373g, next2.f13374h, next2.f13375i, null);
                            linkedHashMap.put(next2, cVar2);
                            arrayList2.add(cVar2);
                            it2 = it2;
                            z10 = z10;
                            linkedHashMap3 = linkedHashMap3;
                            next = next;
                            it3 = it3;
                        }
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                int size2 = yVar.f2688b.f12443b.size();
                int i12 = 0;
                while (i12 < size2) {
                    androidx.camera.camera2.pipe.k.a aVar2 = yVar.f2688b.f12443b.get(i12);
                    List<androidx.camera.camera2.pipe.s.a> list = aVar2.f13292a;
                    ArrayList<d> arrayList4 = new ArrayList(p174kotlin.collections.q.m(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        Object obj = linkedHashMap.get((androidx.camera.camera2.pipe.s.a) it4.next());
                        Intrinsics.c(obj);
                        c cVar3 = (c) obj;
                        aVar.getClass();
                        d dVar2 = new d(f2679m.b(), cVar3.f2701b, cVar3.f2702c, cVar3.f2703d, cVar3.f2707h, cVar3.f2708i, cVar3.f2709j, cVar3.f2710k, cVar3.f2706g, cVar3.f2711l, null);
                        linkedHashMap4.put(dVar2, cVar3);
                        arrayList4.add(dVar2);
                        size2 = size2;
                        it4 = it4;
                        arrayList2 = arrayList2;
                        i12 = i12;
                        linkedHashMap = linkedHashMap;
                        arrayList3 = arrayList3;
                        linkedHashMap2 = linkedHashMap2;
                        aVar2 = aVar2;
                    }
                    int i13 = size2;
                    ArrayList arrayList5 = arrayList2;
                    int i14 = i12;
                    LinkedHashMap linkedHashMap5 = linkedHashMap;
                    ArrayList arrayList6 = arrayList3;
                    LinkedHashMap linkedHashMap6 = linkedHashMap2;
                    androidx.camera.camera2.pipe.k.a aVar3 = aVar2;
                    aVar.getClass();
                    androidx.camera.camera2.pipe.k kVar = new androidx.camera.camera2.pipe.k(f2678l.b(), arrayList4, null);
                    linkedHashMap6.put(aVar3, kVar);
                    arrayList6.add(kVar);
                    for (d dVar3 : arrayList4) {
                        dVar3.getClass();
                        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
                        dVar3.f2724k = kVar;
                    }
                    Iterator<androidx.camera.camera2.pipe.s.a> it5 = aVar3.f13292a.iterator();
                    while (it5.hasNext()) {
                        LinkedHashMap linkedHashMap7 = linkedHashMap5;
                        Object obj2 = linkedHashMap7.get(it5.next());
                        Intrinsics.c(obj2);
                        ((c) obj2).f2713n.add(kVar);
                        linkedHashMap5 = linkedHashMap7;
                    }
                    i12 = i14 + 1;
                    yVar = this;
                    linkedHashMap2 = linkedHashMap6;
                    linkedHashMap = linkedHashMap5;
                    size2 = i13;
                    arrayList3 = arrayList6;
                    arrayList2 = arrayList5;
                }
                ArrayList arrayList7 = arrayList2;
                ArrayList arrayList8 = arrayList3;
                LinkedHashMap linkedHashMap8 = linkedHashMap2;
                List<androidx.camera.camera2.pipe.p.a> list2 = yVar.f2688b.f12445d;
                if (list2 != null) {
                    List<androidx.camera.camera2.pipe.p.a> list3 = list2;
                    arrayList = new ArrayList(p174kotlin.collections.q.m(list3, 10));
                    for (androidx.camera.camera2.pipe.p.a aVar4 : list3) {
                        aVar.getClass();
                        arrayList.add(new b(f2680n.b(), aVar4.f13357b, aVar4.f13358c, null));
                    }
                } else {
                    arrayList = EmptyList.f31207a;
                }
                yVar.f2694h = arrayList;
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj3 : arrayList8) {
                    List<androidx.camera.camera2.pipe.s> list4 = ((androidx.camera.camera2.pipe.k) obj3).f13290b;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator<T> it6 = list4.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                z15 = false;
                                break;
                            }
                            androidx.camera.camera2.pipe.s.f f2721h = ((androidx.camera.camera2.pipe.s) it6.next()).getF2721h();
                            androidx.camera.camera2.pipe.s.f.f13391b.getClass();
                            if (f2721h == null ? false : androidx.camera.camera2.pipe.s.f.b(f2721h.f13394a, androidx.camera.camera2.pipe.s.f.f13392c)) {
                                z15 = true;
                                break;
                            }
                        }
                    } else {
                        z15 = false;
                        break;
                    }
                    if (z15) {
                        arrayList9.add(obj3);
                    } else {
                        arrayList10.add(obj3);
                    }
                }
                Pair pair = new Pair(arrayList9, arrayList10);
                List list5 = (List) pair.f31174a;
                List list6 = (List) pair.f31175b;
                List list7 = list5;
                if (list7.isEmpty()) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj4 : arrayList8) {
                        List<androidx.camera.camera2.pipe.s> list8 = ((androidx.camera.camera2.pipe.k) obj4).f13290b;
                        if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                            Iterator<T> it7 = list8.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    if (CollectionsKt.B(f2683q, ((androidx.camera.camera2.pipe.s) it7.next()).getF2722i())) {
                                        z12 = true;
                                        break;
                                    }
                                } else {
                                    z12 = false;
                                    break;
                                }
                            }
                        } else {
                            z12 = false;
                            break;
                        }
                        if (z12) {
                            arrayList11.add(obj4);
                        } else {
                            arrayList12.add(obj4);
                        }
                    }
                    Pair pair2 = new Pair(arrayList11, arrayList12);
                    List list9 = (List) pair2.f31174a;
                    List list10 = (List) pair2.f31175b;
                    if (list9.isEmpty()) {
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = new ArrayList();
                        for (Object obj5 : arrayList8) {
                            List<androidx.camera.camera2.pipe.s> list11 = ((androidx.camera.camera2.pipe.k) obj5).f13290b;
                            if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                                Iterator<T> it8 = list11.iterator();
                                while (true) {
                                    if (it8.hasNext()) {
                                        if (f2685s.contains(P.a(((androidx.camera.camera2.pipe.s) it8.next()).getF2716c()))) {
                                            z11 = true;
                                            break;
                                        }
                                    } else {
                                        z11 = false;
                                        break;
                                    }
                                }
                            } else {
                                z11 = false;
                                break;
                            }
                            if (z11) {
                                arrayList13.add(obj5);
                            } else {
                                arrayList14.add(obj5);
                            }
                        }
                        Pair pair3 = new Pair(arrayList13, arrayList14);
                        List list12 = (List) pair3.f31174a;
                        arrayListV = !list12.isEmpty() ? CollectionsKt.V((List) pair3.f31175b, CollectionsKt.e0(list12, f2686t)) : arrayList8;
                    } else {
                        arrayListV = CollectionsKt.V(list10, CollectionsKt.e0(list9, f2684r));
                    }
                } else {
                    arrayListV = CollectionsKt.V(list6, list7);
                }
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                for (Object obj6 : arrayListV) {
                    List<androidx.camera.camera2.pipe.s> list13 = ((androidx.camera.camera2.pipe.k) obj6).f13290b;
                    if (!(list13 instanceof Collection) || !list13.isEmpty()) {
                        Iterator<T> it9 = list13.iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                z14 = false;
                                break;
                            }
                            androidx.camera.camera2.pipe.s.f f2721h2 = ((androidx.camera.camera2.pipe.s) it9.next()).getF2721h();
                            androidx.camera.camera2.pipe.s.f.f13391b.getClass();
                            if (f2721h2 == null ? false : androidx.camera.camera2.pipe.s.f.b(f2721h2.f13394a, androidx.camera.camera2.pipe.s.f.f13393d)) {
                                z14 = true;
                                break;
                            }
                        }
                    } else {
                        z14 = false;
                        break;
                    }
                    if (z14) {
                        arrayList15.add(obj6);
                    } else {
                        arrayList16.add(obj6);
                    }
                }
                Pair pair4 = new Pair(arrayList15, arrayList16);
                List list14 = (List) pair4.f31174a;
                List list15 = (List) pair4.f31175b;
                if (list14.isEmpty()) {
                    ArrayList arrayList17 = new ArrayList();
                    ArrayList arrayList18 = new ArrayList();
                    for (Object obj7 : arrayListV) {
                        List<androidx.camera.camera2.pipe.s> list16 = ((androidx.camera.camera2.pipe.k) obj7).f13290b;
                        if (!(list16 instanceof Collection) || !list16.isEmpty()) {
                            Iterator<T> it10 = list16.iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    z13 = false;
                                    break;
                                }
                                androidx.camera.camera2.pipe.s.g f2723j = ((androidx.camera.camera2.pipe.s) it10.next()).getF2723j();
                                androidx.camera.camera2.pipe.s.g.f13395b.getClass();
                                if (f2723j == null ? false : androidx.camera.camera2.pipe.s.g.b(f2723j.f13397a, androidx.camera.camera2.pipe.s.g.f13396c)) {
                                    z13 = true;
                                    break;
                                }
                            }
                        } else {
                            z13 = false;
                            break;
                        }
                        if (z13) {
                            arrayList17.add(obj7);
                        } else {
                            arrayList18.add(obj7);
                        }
                    }
                    Pair pair5 = new Pair(arrayList17, arrayList18);
                    List list17 = (List) pair5.f31174a;
                    List list18 = (List) pair5.f31175b;
                    if (!list17.isEmpty()) {
                        arrayListV = CollectionsKt.V(list17, list18);
                    }
                } else {
                    arrayListV = CollectionsKt.V(list14, list15);
                }
                yVar.f2695i = arrayListV;
                ArrayList arrayList19 = new ArrayList(p174kotlin.collections.q.m(arrayListV, 10));
                Iterator it11 = arrayListV.iterator();
                while (it11.hasNext()) {
                    arrayList19.add(Q.a(((androidx.camera.camera2.pipe.k) it11.next()).f13289a));
                }
                CollectionsKt.l0(arrayList19);
                yVar.f2690d = linkedHashMap8;
                yVar.f2691e = CollectionsKt.e0(arrayList7, yVar.new g());
                yVar.f2692f = linkedHashMap4;
                ArrayList arrayList20 = yVar.f2695i;
                ArrayList arrayList21 = new ArrayList();
                Iterator it12 = arrayList20.iterator();
                while (it12.hasNext()) {
                    p174kotlin.collections.u.q(((androidx.camera.camera2.pipe.k) it12.next()).f13290b, arrayList21);
                }
                yVar.f2696j = arrayList21;
                p013ad.d builder = new p013ad.d();
                for (androidx.camera.camera2.pipe.k.a aVar5 : yVar.f2688b.f12443b) {
                    D d10 = aVar5.f13293b;
                    if (d10 != null) {
                        Object obj8 = yVar.f2690d.get(aVar5);
                        if (obj8 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        androidx.camera.camera2.pipe.k kVar2 = (androidx.camera.camera2.pipe.k) obj8;
                        builder.put(Q.a(kVar2.f13289a), yVar.f2689c.a(kVar2, d10));
                    }
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                yVar.f2693g = builder.c();
                return;
            }
            List<androidx.camera.camera2.pipe.k.a> next3 = it.next();
            if (next3.isEmpty()) {
                throw new IllegalStateException("Check failed.");
            }
            List<androidx.camera.camera2.pipe.k.a> list19 = yVar.f2688b.f12443b;
            ArrayList arrayList22 = new ArrayList();
            Iterator<T> it13 = list19.iterator();
            while (it13.hasNext()) {
                p174kotlin.collections.u.q(((androidx.camera.camera2.pipe.k.a) it13.next()).f13292a, arrayList22);
            }
            ArrayList arrayList23 = new ArrayList();
            for (Object obj9 : arrayList22) {
                if (obj9 instanceof androidx.camera.camera2.pipe.s.a.b) {
                    arrayList23.add(obj9);
                }
            }
            ArrayList arrayList24 = new ArrayList();
            Iterator it14 = arrayList23.iterator();
            while (it14.hasNext()) {
                OutputConfiguration outputConfiguration2 = ((androidx.camera.camera2.pipe.s.a.b) it14.next()).f13376k;
                int i15 = C1399u.f13064a;
                Intrinsics.checkNotNullParameter(outputConfiguration2, "outputConfiguration");
                int surfaceGroupId = outputConfiguration2.getSurfaceGroupId();
                if (!arrayList24.contains(Integer.valueOf(surfaceGroupId))) {
                    arrayList24.add(Integer.valueOf(surfaceGroupId));
                }
            }
            aVar.getClass();
            p300se.c cVar4 = f2682p;
            int iB2 = cVar4.b();
            while (arrayList24.contains(Integer.valueOf(iB2))) {
                iB2 = cVar4.b();
            }
            for (androidx.camera.camera2.pipe.k.a aVar6 : next3) {
                if (linkedHashMap3.containsKey(aVar6)) {
                    throw new IllegalStateException("Check failed.");
                }
                linkedHashMap3.put(aVar6, Integer.valueOf(iB2));
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.v
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getF2696j() {
        return this.f2696j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List<androidx.camera.camera2.pipe.p>] */
    @Override // androidx.camera.camera2.pipe.v
    @NotNull
    public final List<androidx.camera.camera2.pipe.p> c() {
        return this.f2694h;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = ((p013ad.g) this.f2693g.values()).iterator();
        while (it.hasNext()) {
            ((androidx.camera.camera2.pipe.media.m) it.next()).close();
        }
    }

    @Override // androidx.camera.camera2.pipe.v
    @NotNull
    public final List<androidx.camera.camera2.pipe.k> f() {
        return this.f2695i;
    }

    @Nullable
    public final androidx.camera.camera2.pipe.k j(@NotNull androidx.camera.camera2.pipe.k.a config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (androidx.camera.camera2.pipe.k) this.f2690d.get(config);
    }

    @Nullable
    public final androidx.camera.camera2.pipe.k.a k(int i10) {
        Object next;
        Iterator it = this.f2690d.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.camera.camera2.pipe.k) ((Map.Entry) next).getValue()).f13289a != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (androidx.camera.camera2.pipe.k.a) entry.getKey();
        }
        return null;
    }

    @NotNull
    public final String toString() {
        return "StreamGraph(" + this.f2690d + ')';
    }
}
