package V3;

import com.google.android.material.carousel.CarouselLayoutManager;

/* loaded from: classes.dex */
public final class c extends B0.a {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7036c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f7037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CarouselLayoutManager carouselLayoutManager, int i9) {
        super(1, 1);
        this.f7036c = i9;
        switch (i9) {
            case 1:
                this.f7037d = carouselLayoutManager;
                super(0, 1);
                break;
            default:
                this.f7037d = carouselLayoutManager;
                break;
        }
    }

    @Override // B0.a
    public final int v() {
        switch (this.f7036c) {
            case 0:
                return this.f7037d.f4445o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f7037d;
                return carouselLayoutManager.f4445o - carouselLayoutManager.B();
        }
    }

    @Override // B0.a
    public final int w() {
        switch (this.f7036c) {
            case 0:
                return this.f7037d.C();
            default:
                return 0;
        }
    }

    @Override // B0.a
    public final int x() {
        switch (this.f7036c) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f7037d;
                return carouselLayoutManager.f4444n - carouselLayoutManager.D();
            default:
                return this.f7037d.f4444n;
        }
    }

    @Override // B0.a
    public final int y() {
        switch (this.f7036c) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f7037d;
                if (carouselLayoutManager.z0()) {
                    return carouselLayoutManager.f4444n;
                }
                return 0;
        }
    }

    @Override // B0.a
    public final int z() {
        switch (this.f7036c) {
            case 0:
                return 0;
            default:
                return this.f7037d.E();
        }
    }
}
