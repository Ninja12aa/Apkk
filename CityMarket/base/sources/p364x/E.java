package p364x;

import C.k;
import androidx.camera.core.C0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZoomValue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\n¨\u0006\f"}, d2 = {"Lx/E;", "Landroidx/camera/core/C0;", "", "zoomRatio", "minZoomRatio", "maxZoomRatio", "<init>", "(FFF)V", "Lx/E$a;", "linearZoom", "(Lx/E$a;FF)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class E implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f37144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Float f37145d;

    /* JADX INFO: compiled from: ZoomValue.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lx/E$a;", "", "", "value", "<init>", "(F)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f37146a;

        public a(float f10) {
            this.f37146a = f10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f37146a, ((a) obj).f37146a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f37146a);
        }

        @NotNull
        public final String toString() {
            return "LinearZoom(value=" + this.f37146a + ')';
        }
    }

    public E(float f10, float f11, float f12) {
        this.f37142a = f10;
        this.f37143b = f11;
        this.f37144c = f12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E(@NotNull a linearZoom, float f10, float f11) {
        float fA;
        Intrinsics.checkNotNullParameter(linearZoom, "linearZoom");
        k kVar = k.f909a;
        float f12 = linearZoom.f37146a;
        kVar.getClass();
        if (k.a(f12 - 1.0f)) {
            fA = f11;
        } else if (k.a(f12 - 0.0f)) {
            fA = f10;
        } else {
            float f13 = 1.0f / f10;
            fA = p397z0.a.a(1.0f / (f13 - ((f13 - (1.0f / f11)) * f12)), f10, f11);
        }
        this(fA, f10, f11);
        this.f37145d = Float.valueOf(linearZoom.f37146a);
    }

    @Override // androidx.camera.core.C0
    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getF37144c() {
        return this.f37144c;
    }

    @Override // androidx.camera.core.C0
    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getF37143b() {
        return this.f37143b;
    }

    @Override // androidx.camera.core.C0
    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getF37142a() {
        return this.f37142a;
    }

    @Override // androidx.camera.core.C0
    public final float d() {
        Float f10 = this.f37145d;
        if (f10 != null) {
            return f10.floatValue();
        }
        k kVar = k.f909a;
        float f11 = this.f37143b;
        float f12 = this.f37144c;
        kVar.getClass();
        if (!k.a(f11 - f12)) {
            float f13 = this.f37142a;
            if (!k.a(f13)) {
                if (k.a(f13 - f12)) {
                    return 1.0f;
                }
                if (!k.a(f13 - f11)) {
                    float f14 = 1.0f / f11;
                    return p397z0.a.a((f14 - (1.0f / f13)) / (f14 - (1.0f / f12)), 0.0f, 1.0f);
                }
            }
        }
        return 0.0f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return Float.compare(this.f37142a, e10.f37142a) == 0 && Float.compare(this.f37143b, e10.f37143b) == 0 && Float.compare(this.f37144c, e10.f37144c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37144c) + ((Float.hashCode(this.f37143b) + (Float.hashCode(this.f37142a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ZoomValue(zoomRatio=" + this.f37142a + ", minZoomRatio=" + this.f37143b + ", maxZoomRatio=" + this.f37144c + ')';
    }
}
