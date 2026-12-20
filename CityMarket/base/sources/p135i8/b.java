package p135i8;

import Q5.E;
import Q5.H;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.google.mlkit.common.MlKitException;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.plugin.platform.PlatformPlugin;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeatmapTileProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007J\u0014\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0016\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0007H\u0007J\u0014\u0010\u001f\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0007J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u000eJ \u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nH\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/google/maps/android/heatmaps/HeatmapTileProvider;", "Lcom/google/android/gms/maps/model/TileProvider;", "builder", "Lcom/google/maps/android/heatmaps/HeatmapTileProvider$Builder;", "<init>", "(Lcom/google/maps/android/heatmaps/HeatmapTileProvider$Builder;)V", "data", "", "Lcom/google/maps/android/heatmaps/WeightedLatLng;", "radius", "", "gradient", "Lcom/google/maps/android/heatmaps/Gradient;", "opacity", "", "customMaxIntensity", "tree", "Lcom/google/maps/android/quadtree/PointQuadTree;", "bounds", "Lcom/google/maps/android/geometry/Bounds;", "colorMap", "", "kernel", "", "maxIntensity", "setWeightedData", "", "updateData", "setData", "latLngs", "Lcom/google/android/gms/maps/model/LatLng;", "updateLatLngs", "setGradient", "setRadius", "setOpacity", "setMaxIntensity", "intensity", "getTile", "Lcom/google/android/gms/maps/model/Tile;", "x", "y", "zoom", "getMaxIntensities", "Builder", "Companion", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements H {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final C0345b f28786l = new C0345b(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final p135i8.a f28787m = new p135i8.a(new int[]{Color.rgb(MlKitException.MODEL_HASH_MISMATCH, 225, 0), Color.rgb(C2606t1.f25309c, 0, 0)}, new float[]{0.2f, 1.0f}, 0, 4, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public List f28788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public p135i8.a f28790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f28791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f28792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p167k8.a<c> f28793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p119h8.a f28794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f28795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public double[] f28796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double[] f28797k;

    /* JADX INFO: compiled from: HeatmapTileProvider.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010 \u001a\u00020\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0005J\u0014\u0010\u0004\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010$\u001a\u00020%R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006&"}, d2 = {"Lcom/google/maps/android/heatmaps/HeatmapTileProvider$Builder;", "", "<init>", "()V", "weightedData", "", "Lcom/google/maps/android/heatmaps/WeightedLatLng;", "getWeightedData$library_release", "()Ljava/util/Collection;", "setWeightedData$library_release", "(Ljava/util/Collection;)V", "radius", "", "getRadius$library_release", "()I", "setRadius$library_release", "(I)V", "gradient", "Lcom/google/maps/android/heatmaps/Gradient;", "getGradient$library_release", "()Lcom/google/maps/android/heatmaps/Gradient;", "setGradient$library_release", "(Lcom/google/maps/android/heatmaps/Gradient;)V", "opacity", "", "getOpacity$library_release", "()D", "setOpacity$library_release", "(D)V", "intensity", "getIntensity$library_release", "setIntensity$library_release", "data", "latLngs", "Lcom/google/android/gms/maps/model/LatLng;", "maxIntensity", "build", "Lcom/google/maps/android/heatmaps/HeatmapTileProvider;", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public List f28798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f28799b = 20;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public p135i8.a f28800c = b.f28787m;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f28801d = 0.7d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f28802e;
    }

    /* JADX INFO: renamed from: i8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HeatmapTileProvider.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0007H\u0007J)\u0010&\u001a\b\u0012\u0004\u0012\u00020#0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020#0'2\u0006\u0010)\u001a\u00020#H\u0007¢\u0006\u0002\u0010*J-\u0010+\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020#0'2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0007H\u0000¢\u0006\u0004\b.\u0010/J3\u00100\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u00101\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0000¢\u0006\u0002\b3R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/google/maps/android/heatmaps/HeatmapTileProvider$Companion;", "", "<init>", "()V", "DEFAULT_RADIUS", "", "DEFAULT_OPACITY", "", "DEFAULT_GRADIENT_COLORS", "", "DEFAULT_GRADIENT_START_POINTS", "", "DEFAULT_GRADIENT", "Lcom/google/maps/android/heatmaps/Gradient;", "WORLD_WIDTH", "TILE_DIM", "SCREEN_SIZE", "DEFAULT_MIN_ZOOM", "DEFAULT_MAX_ZOOM", "MAX_ZOOM_LEVEL", "MIN_RADIUS", "MAX_RADIUS", "wrapData", "", "Lcom/google/maps/android/heatmaps/WeightedLatLng;", "data", "Lcom/google/android/gms/maps/model/LatLng;", "convertBitmap", "Lcom/google/android/gms/maps/model/Tile;", "bitmap", "Landroid/graphics/Bitmap;", "getBounds", "Lcom/google/maps/android/geometry/Bounds;", "points", "generateKernel", "", "radius", "sd", "convolve", "", "grid", "kernel", "([[D[D)[[D", "colorize", "colorMap", "max", "colorize$library_release", "([[D[ID)Landroid/graphics/Bitmap;", "getMaxValue", "bounds", "screenDim", "getMaxValue$library_release", "Vector", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0345b {

        /* JADX INFO: renamed from: i8.b$b$a */
        /* JADX INFO: compiled from: HeatmapTileProvider.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/maps/android/heatmaps/HeatmapTileProvider$Companion$Vector;", "", "x", "", "y", "<init>", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f28803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f28804b;

            public a(int i10, int i11) {
                this.f28803a = i10;
                this.f28804b = i11;
            }

            public final boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof a)) {
                    return false;
                }
                a aVar = (a) other;
                return this.f28803a == aVar.f28803a && this.f28804b == aVar.f28804b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f28804b) + (Integer.hashCode(this.f28803a) * 31);
            }

            @NotNull
            public final String toString() {
                return "Vector(x=" + this.f28803a + ", y=" + this.f28804b + ")";
            }
        }

        private C0345b() {
        }

        public /* synthetic */ C0345b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static double[] a(int i10, double d10) {
            double[] dArr = new double[(i10 * 2) + 1];
            int i11 = -i10;
            if (i11 <= i10) {
                while (true) {
                    dArr[i11 + i10] = Math.exp(((double) ((-i11) * i11)) / ((((double) 2) * d10) * d10));
                    if (i11 == i10) {
                        break;
                    }
                    i11++;
                }
            }
            return dArr;
        }
    }

    private b(a aVar) {
        List list = aVar.f28798a;
        Intrinsics.c(list);
        this.f28788b = list;
        int i10 = aVar.f28799b;
        this.f28789c = i10;
        this.f28790d = aVar.f28800c;
        this.f28791e = aVar.f28801d;
        this.f28792f = aVar.f28802e;
        f28786l.getClass();
        this.f28796j = C0345b.a(i10, ((double) i10) / 3.0d);
        b(this.f28790d);
        c(this.f28788b);
    }

    public /* synthetic */ b(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final double[] a(int i10) {
        Double dValueOf;
        int i11 = 22;
        double[] dArr = new double[22];
        if (this.f28792f != 0.0d) {
            for (int i12 = 0; i12 < 22; i12++) {
                dArr[i12] = this.f28792f;
            }
            return dArr;
        }
        int i13 = 5;
        while (true) {
            if (i13 >= 11) {
                double[] dArr2 = dArr;
                for (int i14 = 11; i14 < i11; i14++) {
                    dArr2[i14] = dArr2[10];
                }
                return dArr2;
            }
            List<c> points = this.f28788b;
            p119h8.a bounds = this.f28794h;
            if (bounds == null) {
                Intrinsics.l("bounds");
                throw null;
            }
            int iPow = (int) (Math.pow(2.0d, i13 - 3) * ((double) PlatformPlugin.DEFAULT_SYSTEM_UI));
            f28786l.getClass();
            Intrinsics.checkNotNullParameter(points, "points");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            double d10 = bounds.f28698b;
            double d11 = bounds.f28697a;
            double d12 = d10 - d11;
            double[] dArr3 = dArr;
            double d13 = bounds.f28700d;
            double d14 = bounds.f28699c;
            double d15 = d13 - d14;
            if (d12 < d15) {
                d12 = d15;
            }
            double d16 = ((double) ((int) (((double) (iPow / (i10 * 2))) + 0.5d))) / d12;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (c cVar : points) {
                p119h8.b bVar = cVar.f28807b;
                int i15 = i13;
                C0345b.a aVar = new C0345b.a((int) ((bVar.f28703a - d11) * d16), (int) ((bVar.f28704b - d14) * d16));
                Object objValueOf = linkedHashMap.get(aVar);
                if (objValueOf == null) {
                    objValueOf = Double.valueOf(0.0d);
                    linkedHashMap.put(aVar, objValueOf);
                }
                linkedHashMap.put(aVar, Double.valueOf(((Number) objValueOf).doubleValue() + cVar.f28808c));
                i13 = i15;
            }
            int i16 = i13;
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullParameter(collectionValues, "<this>");
            Iterator it = collectionValues.iterator();
            if (it.hasNext()) {
                double dDoubleValue = ((Number) it.next()).doubleValue();
                while (it.hasNext()) {
                    dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
                }
                dValueOf = Double.valueOf(dDoubleValue);
            } else {
                dValueOf = null;
            }
            dArr3[i16] = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
            if (i16 == 5) {
                for (int i17 = 0; i17 < i16; i17++) {
                    dArr3[i17] = dArr3[i16];
                }
            }
            i13 = i16 + 1;
            dArr = dArr3;
            i11 = 22;
        }
    }

    public final void b(@NotNull p135i8.a gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        this.f28790d = gradient;
        double d10 = this.f28791e;
        gradient.getClass();
        HashMap map = new HashMap();
        float[] fArr = gradient.f28781b;
        float f10 = fArr[0];
        int i10 = gradient.f28782c;
        int[] iArr = gradient.f28780a;
        if (f10 != 0.0f) {
            map.put(0, new p135i8.a.C0344a(Color.argb(0, Color.red(iArr[0]), Color.green(iArr[0]), Color.blue(iArr[0])), iArr[0], i10 * fArr[0]));
        }
        int length = iArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            float f11 = i10;
            int i12 = i11 - 1;
            float f12 = fArr[i12];
            map.put(Integer.valueOf((int) (f11 * f12)), new p135i8.a.C0344a(iArr[i12], iArr[i11], (fArr[i11] - f12) * f11));
        }
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        if (fArr[fArr.length - 1] != 1.0f) {
            int length2 = fArr.length - 1;
            float f13 = i10;
            Integer numValueOf = Integer.valueOf((int) (fArr[length2] * f13));
            int i13 = iArr[length2];
            map.put(numValueOf, new p135i8.a.C0344a(i13, i13, (1 - fArr[length2]) * f13));
        }
        int[] iArr2 = new int[i10];
        p135i8.a.C0344a c0344a = (p135i8.a.C0344a) map.get(0);
        int i14 = 0;
        for (int i15 = 0; i15 < i10; i15++) {
            if (map.containsKey(Integer.valueOf(i15))) {
                c0344a = (p135i8.a.C0344a) map.get(Integer.valueOf(i15));
                i14 = i15;
            }
            Intrinsics.c(c0344a);
            float f14 = (i15 - i14) / c0344a.f28785c;
            p135i8.a.f28779d.getClass();
            int i16 = c0344a.f28784b;
            int iAlpha = Color.alpha(i16);
            int i17 = c0344a.f28783a;
            int iAlpha2 = (int) (((iAlpha - Color.alpha(i17)) * f14) + Color.alpha(i17));
            float[] fArr2 = new float[3];
            Color.RGBToHSV(Color.red(i17), Color.green(i17), Color.blue(i17), fArr2);
            float[] fArr3 = new float[3];
            Color.RGBToHSV(Color.red(i16), Color.green(i16), Color.blue(i16), fArr3);
            float f15 = fArr2[0];
            float f16 = fArr3[0];
            if (f15 - f16 > 180.0f) {
                fArr3[0] = f16 + 360.0f;
            } else if (f16 - f15 > 180.0f) {
                fArr2[0] = f15 + 360.0f;
            }
            float[] fArr4 = new float[3];
            for (int i18 = 0; i18 < 3; i18++) {
                float f17 = fArr3[i18];
                float f18 = fArr2[i18];
                fArr4[i18] = ((f17 - f18) * f14) + f18;
            }
            iArr2[i15] = Color.HSVToColor(iAlpha2, fArr4);
        }
        if (d10 != 1.0d) {
            for (int i19 = 0; i19 < i10; i19++) {
                int i20 = iArr2[i19];
                iArr2[i19] = Color.argb((int) (((double) Color.alpha(i20)) * d10), Color.red(i20), Color.green(i20), Color.blue(i20));
            }
        }
        this.f28795i = iArr2;
    }

    public final void c(@NotNull List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f28788b = data;
        if (data.isEmpty()) {
            throw new IllegalArgumentException("No input points.");
        }
        List points = this.f28788b;
        f28786l.getClass();
        Intrinsics.checkNotNullParameter(points, "points");
        List list = points;
        p119h8.b bVar = ((c) CollectionsKt.H(list)).f28807b;
        double d10 = bVar.f28703a;
        Iterator it = CollectionsKt.D(list).iterator();
        double d11 = d10;
        double d12 = d11;
        double d13 = bVar.f28704b;
        double d14 = d13;
        while (it.hasNext()) {
            p119h8.b bVar2 = ((c) it.next()).f28807b;
            double d15 = bVar2.f28703a;
            if (d15 < d11) {
                d11 = d15;
            }
            if (d15 > d12) {
                d12 = d15;
            }
            double d16 = bVar2.f28704b;
            if (d16 < d13) {
                d13 = d16;
            }
            if (d16 > d14) {
                d14 = d16;
            }
        }
        this.f28794h = new p119h8.a(d11, d12, d13, d14);
        p119h8.a aVar = this.f28794h;
        if (aVar == null) {
            Intrinsics.l("bounds");
            throw null;
        }
        this.f28793g = new p167k8.a<>(aVar, 0, 2, (DefaultConstructorMarker) null);
        for (c item : this.f28788b) {
            p167k8.a<c> aVar2 = this.f28793g;
            if (aVar2 == null) {
                Intrinsics.l("tree");
                throw null;
            }
            Intrinsics.checkNotNullParameter(item, "item");
            p119h8.b f28807b = item.getF28807b();
            if (aVar2.f31071a.a(f28807b.f28703a, f28807b.f28704b)) {
                aVar2.a(f28807b.f28703a, f28807b.f28704b, item);
            }
        }
        this.f28797k = a(this.f28789c);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0235  */
    /* JADX WARN: Code duplicated, block: B:101:0x0237  */
    /* JADX WARN: Code duplicated, block: B:103:0x023a  */
    /* JADX WARN: Code duplicated, block: B:104:0x023d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:0x027f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0286  */
    /* JADX WARN: Code duplicated, block: B:115:0x028b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0290  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01f6 A[EDGE_INSN: B:129:0x01f6->B:88:0x01f6 BREAK  A[LOOP:8: B:69:0x01bd->B:87:0x01f3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db A[LOOP:0: B:31:0x00d9->B:32:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2 A[LOOP:1: B:34:0x00ec->B:36:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0126 A[LOOP:2: B:38:0x0120->B:40:0x0126, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0171 A[LOOP:3: B:42:0x016f->B:43:0x0171, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x017b  */
    /* JADX WARN: Code duplicated, block: B:48:0x017e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0187  */
    /* JADX WARN: Code duplicated, block: B:53:0x018b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0190  */
    /* JADX WARN: Code duplicated, block: B:57:0x0192  */
    /* JADX WARN: Code duplicated, block: B:59:0x0195 A[LOOP:6: B:59:0x0195->B:61:0x01a5, LOOP_START, PHI: r11
      0x0195: PHI (r11v17 int) = (r11v16 int), (r11v18 int) binds: [B:58:0x0193, B:61:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a5 A[LOOP:6: B:59:0x0195->B:61:0x01a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3 A[LOOP:7: B:65:0x01b1->B:66:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7 A[LOOP:10: B:82:0x01d7->B:84:0x01eb, LOOP_START, PHI: r15
      0x01d7: PHI (r15v2 int) = (r15v1 int), (r15v3 int) binds: [B:81:0x01d5, B:84:0x01eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x01eb A[LOOP:10: B:82:0x01d7->B:84:0x01eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f3 A[LOOP:8: B:69:0x01bd->B:87:0x01f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0200  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0224  */
    /* JADX WARN: Code duplicated, block: B:98:0x0227  */
    @Override // Q5.H
    @NotNull
    public final E getTile(int i10, int i11, int i12) {
        double d10;
        double d11;
        p119h8.a aVar;
        p119h8.a aVar2;
        Iterable<c> iterable;
        boolean zB;
        E NO_TILE;
        p167k8.a<c> aVar3;
        ArrayList<c> arrayListD;
        int i13;
        int i14;
        double[][] grid;
        int i15;
        double d12;
        double[] kernel;
        int iFloor;
        int i16;
        int i17;
        double[][] dArr;
        int i18;
        int i19;
        double[][] grid2;
        int i20;
        int[] colorMap;
        double[] dArr2;
        double d13;
        int i21;
        double length;
        int[] iArr;
        int i22;
        int i23;
        double d14;
        int i24;
        int i25;
        int i26;
        int i27;
        double d15;
        int i28;
        int i29;
        int i30;
        int i31;
        double d16;
        int i32;
        int i33;
        int i34;
        double dPow = 1.0d / Math.pow(2.0d, i12);
        int i35 = this.f28789c;
        double d17 = (((double) i35) * dPow) / ((double) 512);
        double d18 = ((((double) 2) * d17) + dPow) / ((double) ((i35 * 2) + 512));
        double d19 = (((double) i10) * dPow) - d17;
        double d20 = (((double) (i10 + 1)) * dPow) + d17;
        double d21 = (((double) i11) * dPow) - d17;
        double d22 = (((double) (i11 + 1)) * dPow) + d17;
        Iterable iterableD = EmptyList.f31207a;
        if (d19 >= 0.0d) {
            d10 = 1.0d;
            if (d20 > 1.0d) {
                p119h8.a aVar4 = new p119h8.a(0.0d, d20 - 1.0d, d21, d22);
                p167k8.a<c> aVar5 = this.f28793g;
                if (aVar5 == null) {
                    Intrinsics.l("tree");
                    throw null;
                }
                iterableD = aVar5.d(aVar4);
            } else {
                d11 = 0.0d;
            }
            aVar = new p119h8.a(d19, d20, d21, d22);
            aVar2 = this.f28794h;
            if (aVar2 != null) {
                Intrinsics.l("bounds");
                throw null;
            }
            iterable = iterableD;
            zB = aVar.b(new p119h8.a(aVar2.f28697a - d17, aVar2.f28698b + d17, aVar2.f28699c - d17, aVar2.f28700d + d17));
            NO_TILE = H.f6219a;
            if (!zB) {
                Intrinsics.checkNotNullExpressionValue(NO_TILE, "NO_TILE");
                return NO_TILE;
            }
            aVar3 = this.f28793g;
            if (aVar3 != null) {
                Intrinsics.l("tree");
                throw null;
            }
            arrayListD = aVar3.d(aVar);
            if (arrayListD.isEmpty()) {
                Intrinsics.checkNotNullExpressionValue(NO_TILE, "NO_TILE");
                return NO_TILE;
            }
            i13 = 512;
            i14 = (this.f28789c * 2) + 512;
            grid = new double[i14][];
            i15 = 0;
            while (i15 < i14) {
                grid[i15] = new double[(this.f28789c * 2) + i13];
                i15++;
                i13 = 512;
            }
            for (c cVar : arrayListD) {
                p119h8.b bVar = cVar.f28807b;
                int i36 = (int) ((bVar.f28703a - d19) / d18);
                int i37 = (int) ((bVar.f28704b - d21) / d18);
                double[] dArr3 = grid[i36];
                dArr3[i37] = dArr3[i37] + cVar.f28808c;
                d19 = d19;
            }
            d12 = d19;
            for (c cVar2 : iterable) {
                p119h8.b bVar2 = cVar2.f28807b;
                int i38 = (int) (((bVar2.f28703a + d11) - d12) / d18);
                int i39 = (int) ((bVar2.f28704b - d21) / d18);
                double[] dArr4 = grid[i38];
                dArr4[i39] = dArr4[i39] + cVar2.f28808c;
                d18 = d18;
            }
            kernel = this.f28796j;
            f28786l.getClass();
            Intrinsics.checkNotNullParameter(grid, "grid");
            Intrinsics.checkNotNullParameter(kernel, "kernel");
            iFloor = (int) Math.floor(((double) kernel.length) / 2.0d);
            i16 = i14 - (iFloor * 2);
            i17 = (iFloor + i16) - 1;
            dArr = new double[i14][];
            for (i18 = 0; i18 < i14; i18++) {
                dArr[i18] = new double[i14];
            }
            for (i19 = 0; i19 < i14; i19++) {
                for (i31 = 0; i31 < i14; i31++) {
                    d16 = grid[i19][i31];
                    if (d16 != 0.0d) {
                        i32 = i19 + iFloor;
                        if (i32 > i17) {
                            i32 = i17;
                        }
                        i33 = i19 - iFloor;
                        if (i33 < iFloor) {
                            i34 = iFloor;
                        } else {
                            i34 = i33;
                        }
                        if (i34 <= i32) {
                            while (true) {
                                double[] dArr5 = dArr[i34];
                                dArr5[i31] = (kernel[i34 - i33] * d16) + dArr5[i31];
                                if (i34 != i32) {
                                    i34++;
                                }
                            }
                        }
                    }
                }
            }
            grid2 = new double[i16][];
            for (i20 = 0; i20 < i16; i20++) {
                grid2[i20] = new double[i16];
            }
            if (iFloor <= i17) {
                i26 = iFloor;
                while (true) {
                    for (i27 = 0; i27 < i14; i27++) {
                        d15 = dArr[i26][i27];
                        if (d15 != 0.0d) {
                            i28 = i27 + iFloor;
                            if (i28 > i17) {
                                i28 = i17;
                            }
                            i29 = i27 - iFloor;
                            if (i29 < iFloor) {
                                i30 = iFloor;
                            } else {
                                i30 = i29;
                            }
                            if (i30 <= i28) {
                                while (true) {
                                    double[] dArr6 = grid2[i26 - iFloor];
                                    int i40 = i30 - iFloor;
                                    dArr6[i40] = (kernel[i30 - i29] * d15) + dArr6[i40];
                                    if (i30 != i28) {
                                        i30++;
                                    }
                                }
                            }
                        }
                    }
                    if (i26 != i17) {
                        break;
                    }
                    i26++;
                }
            }
            colorMap = this.f28795i;
            if (colorMap != null) {
                Intrinsics.l("colorMap");
                throw null;
            }
            dArr2 = this.f28797k;
            if (dArr2 != null) {
                Intrinsics.l("maxIntensity");
                throw null;
            }
            d13 = dArr2[i12];
            Intrinsics.checkNotNullParameter(grid2, "grid");
            Intrinsics.checkNotNullParameter(colorMap, "colorMap");
            Intrinsics.checkNotNullParameter(colorMap, "<this>");
            if (colorMap.length != 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            Intrinsics.checkNotNullParameter(colorMap, "<this>");
            i21 = colorMap[colorMap.length - 1];
            length = ((double) (colorMap.length - 1)) / d13;
            iArr = new int[i16 * i16];
            for (i22 = 0; i22 < i16; i22++) {
                for (i23 = 0; i23 < i16; i23++) {
                    d14 = grid2[i23][i22];
                    int i41 = (i22 * i16) + i23;
                    i24 = (int) (d14 * length);
                    if (d14 == 0.0d) {
                        i25 = 0;
                    } else if (i24 < colorMap.length) {
                        i25 = colorMap[i24];
                    } else {
                        i25 = i21;
                    }
                    iArr[i41] = i25;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i16, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i16, 0, 0, i16, i16);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return new E(512, 512, byteArrayOutputStream.toByteArray());
        }
        p119h8.a aVar6 = new p119h8.a(d19 + 1.0d, 1.0d, d21, d22);
        p167k8.a<c> aVar7 = this.f28793g;
        if (aVar7 == null) {
            Intrinsics.l("tree");
            throw null;
        }
        iterableD = aVar7.d(aVar6);
        d10 = -1.0d;
        d11 = d10;
        aVar = new p119h8.a(d19, d20, d21, d22);
        aVar2 = this.f28794h;
        if (aVar2 != null) {
            Intrinsics.l("bounds");
            throw null;
        }
        iterable = iterableD;
        zB = aVar.b(new p119h8.a(aVar2.f28697a - d17, aVar2.f28698b + d17, aVar2.f28699c - d17, aVar2.f28700d + d17));
        NO_TILE = H.f6219a;
        if (!zB) {
            Intrinsics.checkNotNullExpressionValue(NO_TILE, "NO_TILE");
            return NO_TILE;
        }
        aVar3 = this.f28793g;
        if (aVar3 != null) {
            Intrinsics.l("tree");
            throw null;
        }
        arrayListD = aVar3.d(aVar);
        if (arrayListD.isEmpty()) {
            Intrinsics.checkNotNullExpressionValue(NO_TILE, "NO_TILE");
            return NO_TILE;
        }
        i13 = 512;
        i14 = (this.f28789c * 2) + 512;
        grid = new double[i14][];
        i15 = 0;
        while (i15 < i14) {
            grid[i15] = new double[(this.f28789c * 2) + i13];
            i15++;
            i13 = 512;
        }
        while (r1.hasNext()) {
            p119h8.b bVar3 = cVar.f28807b;
            int i310 = (int) ((bVar3.f28703a - d19) / d18);
            int i311 = (int) ((bVar3.f28704b - d21) / d18);
            double[] dArr7 = grid[i310];
            dArr7[i311] = dArr7[i311] + cVar.f28808c;
            d19 = d19;
        }
        d12 = d19;
        while (r1.hasNext()) {
            p119h8.b bVar4 = cVar2.f28807b;
            int i312 = (int) (((bVar4.f28703a + d11) - d12) / d18);
            int i313 = (int) ((bVar4.f28704b - d21) / d18);
            double[] dArr8 = grid[i312];
            dArr8[i313] = dArr8[i313] + cVar2.f28808c;
            d18 = d18;
        }
        kernel = this.f28796j;
        f28786l.getClass();
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(kernel, "kernel");
        iFloor = (int) Math.floor(((double) kernel.length) / 2.0d);
        i16 = i14 - (iFloor * 2);
        i17 = (iFloor + i16) - 1;
        dArr = new double[i14][];
        while (i18 < i14) {
            dArr[i18] = new double[i14];
        }
        while (i19 < i14) {
            while (i31 < i14) {
                d16 = grid[i19][i31];
                if (d16 != 0.0d) {
                    i32 = i19 + iFloor;
                    if (i32 > i17) {
                        i32 = i17;
                    }
                    i33 = i19 - iFloor;
                    if (i33 < iFloor) {
                        i34 = iFloor;
                    } else {
                        i34 = i33;
                    }
                    if (i34 <= i32) {
                        while (true) {
                            double[] dArr9 = dArr[i34];
                            dArr9[i31] = (kernel[i34 - i33] * d16) + dArr9[i31];
                            if (i34 != i32) {
                                i34++;
                            }
                        }
                    }
                }
            }
        }
        grid2 = new double[i16][];
        while (i20 < i16) {
            grid2[i20] = new double[i16];
        }
        if (iFloor <= i17) {
            i26 = iFloor;
            while (true) {
                while (i27 < i14) {
                    d15 = dArr[i26][i27];
                    if (d15 != 0.0d) {
                        i28 = i27 + iFloor;
                        if (i28 > i17) {
                            i28 = i17;
                        }
                        i29 = i27 - iFloor;
                        if (i29 < iFloor) {
                            i30 = iFloor;
                        } else {
                            i30 = i29;
                        }
                        if (i30 <= i28) {
                            while (true) {
                                double[] dArr10 = grid2[i26 - iFloor];
                                int i42 = i30 - iFloor;
                                dArr10[i42] = (kernel[i30 - i29] * d15) + dArr10[i42];
                                if (i30 != i28) {
                                    i30++;
                                }
                            }
                        }
                    }
                }
                if (i26 != i17) {
                    break;
                    break;
                }
                i26++;
            }
        }
        colorMap = this.f28795i;
        if (colorMap != null) {
            Intrinsics.l("colorMap");
            throw null;
        }
        dArr2 = this.f28797k;
        if (dArr2 != null) {
            Intrinsics.l("maxIntensity");
            throw null;
        }
        d13 = dArr2[i12];
        Intrinsics.checkNotNullParameter(grid2, "grid");
        Intrinsics.checkNotNullParameter(colorMap, "colorMap");
        Intrinsics.checkNotNullParameter(colorMap, "<this>");
        if (colorMap.length != 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        Intrinsics.checkNotNullParameter(colorMap, "<this>");
        i21 = colorMap[colorMap.length - 1];
        length = ((double) (colorMap.length - 1)) / d13;
        iArr = new int[i16 * i16];
        while (i22 < i16) {
            while (i23 < i16) {
                d14 = grid2[i23][i22];
                int i43 = (i22 * i16) + i23;
                i24 = (int) (d14 * length);
                if (d14 == 0.0d) {
                    i25 = 0;
                } else if (i24 < colorMap.length) {
                    i25 = colorMap[i24];
                } else {
                    i25 = i21;
                }
                iArr[i43] = i25;
            }
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i16, i16, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.setPixels(iArr, 0, i16, 0, 0, i16, i16);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        bitmapCreateBitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
        return new E(512, 512, byteArrayOutputStream2.toByteArray());
    }
}
