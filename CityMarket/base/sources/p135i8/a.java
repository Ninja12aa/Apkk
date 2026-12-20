package p135i8;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: Gradient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/google/maps/android/heatmaps/Gradient;", "", "colors", "", "startPoints", "", "colorMapSize", "", "<init>", "([I[FI)V", "getColors", "()[I", "getStartPoints", "()[F", "getColorMapSize", "()I", "generateColorIntervals", "Ljava/util/HashMap;", "Lcom/google/maps/android/heatmaps/Gradient$ColorInterval;", "generateColorMap", "opacity", "", "ColorInterval", "Companion", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f28779d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final int[] f28780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final float[] f28781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28782c;

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Gradient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/google/maps/android/heatmaps/Gradient$ColorInterval;", "", "color1", "", "color2", "duration", "", "<init>", "(IIF)V", "getColor1", "()I", "getColor2", "getDuration", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class C0344a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f28785c;

        public C0344a(int i10, int i11, float f10) {
            this.f28783a = i10;
            this.f28784b = i11;
            this.f28785c = f10;
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0344a)) {
                return false;
            }
            C0344a c0344a = (C0344a) other;
            return this.f28783a == c0344a.f28783a && this.f28784b == c0344a.f28784b && Float.compare(this.f28785c, c0344a.f28785c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f28785c) + h.e(this.f28784b, Integer.hashCode(this.f28783a) * 31, 31);
        }

        @NotNull
        public final String toString() {
            return "ColorInterval(color1=" + this.f28783a + ", color2=" + this.f28784b + ", duration=" + this.f28785c + ")";
        }
    }

    /* JADX INFO: compiled from: Gradient.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/google/maps/android/heatmaps/Gradient$Companion;", "", "<init>", "()V", "DEFAULT_COLOR_MAP_SIZE", "", "interpolateColor", "color1", "color2", "ratio", "", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull int[] colors, @NotNull float[] startPoints) {
        this(colors, startPoints, 0, 4, null);
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(startPoints, "startPoints");
    }

    public a(@NotNull int[] colors, @NotNull float[] startPoints, int i10) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(startPoints, "startPoints");
        this.f28780a = colors;
        this.f28781b = startPoints;
        this.f28782c = i10;
        if (colors.length != startPoints.length) {
            throw new IllegalArgumentException("colors and startPoints should be same length");
        }
        if (colors.length == 0) {
            throw new IllegalArgumentException("No colors have been defined");
        }
        int length = startPoints.length;
        for (int i11 = 1; i11 < length; i11++) {
            float[] fArr = this.f28781b;
            if (fArr[i11] <= fArr[i11 - 1]) {
                throw new IllegalArgumentException("startPoints should be in increasing order");
            }
        }
    }

    public /* synthetic */ a(int[] iArr, float[] fArr, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, fArr, (i11 & 4) != 0 ? 1000 : i10);
    }
}
