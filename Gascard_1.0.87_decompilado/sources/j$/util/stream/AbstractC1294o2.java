package j$.util.stream;

/* renamed from: j$.util.stream.o2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1294o2 extends AbstractC1269j2 implements InterfaceC1264i2 {

    /* renamed from: b, reason: collision with root package name */
    public long f11236b;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        this.f11236b += ((AbstractC1294o2) interfaceC1264i2).f11236b;
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11236b = 0L;
    }

    @Override // j$.util.stream.AbstractC1269j2, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f11236b);
    }
}
