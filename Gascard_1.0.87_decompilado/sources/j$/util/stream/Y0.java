package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class Y0 implements W0 {

    /* renamed from: a, reason: collision with root package name */
    public final W0 f11075a;

    /* renamed from: b, reason: collision with root package name */
    public final W0 f11076b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11077c;

    @Override // j$.util.stream.W0
    public final int o() {
        return 2;
    }

    public Y0(W0 w02, W0 w03) {
        this.f11075a = w02;
        this.f11076b = w03;
        this.f11077c = w03.count() + w02.count();
    }

    @Override // j$.util.stream.W0
    public final W0 c(int i6) {
        if (i6 == 0) {
            return this.f11075a;
        }
        if (i6 == 1) {
            return this.f11076b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f11077c;
    }

    @Override // j$.util.stream.W0
    public /* bridge */ /* synthetic */ V0 c(int i6) {
        return (V0) c(i6);
    }
}
