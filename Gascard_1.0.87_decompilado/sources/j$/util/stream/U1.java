package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class U1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11053h;

    public /* synthetic */ U1(int i6) {
        this.f11053h = i6;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.stream.i2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.i2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.util.stream.i2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.i2, java.lang.Object] */
    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        switch (this.f11053h) {
            case 0:
                return new Object();
            case 1:
                return new Object();
            case 2:
                return new Object();
            default:
                return new Object();
        }
    }

    @Override // j$.util.stream.N1, j$.util.stream.b4
    public final Object a(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        switch (this.f11053h) {
            case 0:
                return EnumC1324u3.SIZED.I(abstractC1231c.f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.a(abstractC1231c, spliterator);
            case 1:
                return EnumC1324u3.SIZED.I(abstractC1231c.f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.a(abstractC1231c, spliterator);
            case 2:
                return EnumC1324u3.SIZED.I(abstractC1231c.f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.a(abstractC1231c, spliterator);
            default:
                return EnumC1324u3.SIZED.I(abstractC1231c.f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.a(abstractC1231c, spliterator);
        }
    }

    @Override // j$.util.stream.N1, j$.util.stream.b4
    public final Object d(N1 n12, Spliterator spliterator) {
        switch (this.f11053h) {
            case 0:
                return EnumC1324u3.SIZED.I(((AbstractC1231c) n12).f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.d(n12, spliterator);
            case 1:
                return EnumC1324u3.SIZED.I(((AbstractC1231c) n12).f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.d(n12, spliterator);
            case 2:
                return EnumC1324u3.SIZED.I(((AbstractC1231c) n12).f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.d(n12, spliterator);
            default:
                return EnumC1324u3.SIZED.I(((AbstractC1231c) n12).f11123m) ? Long.valueOf(spliterator.getExactSizeIfKnown()) : (Long) super.d(n12, spliterator);
        }
    }

    @Override // j$.util.stream.b4
    public final int e() {
        switch (this.f11053h) {
            case 0:
                return EnumC1324u3.f11293r;
            case 1:
                return EnumC1324u3.f11293r;
            case 2:
                return EnumC1324u3.f11293r;
            default:
                return EnumC1324u3.f11293r;
        }
    }
}
