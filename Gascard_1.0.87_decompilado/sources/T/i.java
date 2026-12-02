package T;

import H.EnumC0098s;
import H.EnumC0100t;
import H.EnumC0102u;
import H.InterfaceC0104v;
import H.R0;
import H.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements InterfaceC0104v {

    /* renamed from: H, reason: collision with root package name */
    public final InterfaceC0104v f4198H;

    /* renamed from: L, reason: collision with root package name */
    public final R0 f4199L;

    /* renamed from: M, reason: collision with root package name */
    public final long f4200M;

    public i(InterfaceC0104v interfaceC0104v, R0 r02, long j) {
        this.f4198H = interfaceC0104v;
        this.f4199L = r02;
        this.f4200M = j;
    }

    @Override // H.InterfaceC0104v
    public final R0 a() {
        return this.f4199L;
    }

    @Override // H.InterfaceC0104v
    public final EnumC0102u b() {
        InterfaceC0104v interfaceC0104v = this.f4198H;
        if (interfaceC0104v != null) {
            return interfaceC0104v.b();
        }
        return EnumC0102u.UNKNOWN;
    }

    @Override // H.InterfaceC0104v
    public final long d() {
        InterfaceC0104v interfaceC0104v = this.f4198H;
        if (interfaceC0104v != null) {
            return interfaceC0104v.d();
        }
        long j = this.f4200M;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // H.InterfaceC0104v
    public final r g() {
        InterfaceC0104v interfaceC0104v = this.f4198H;
        if (interfaceC0104v != null) {
            return interfaceC0104v.g();
        }
        return r.UNKNOWN;
    }

    @Override // H.InterfaceC0104v
    public final EnumC0100t j() {
        InterfaceC0104v interfaceC0104v = this.f4198H;
        if (interfaceC0104v != null) {
            return interfaceC0104v.j();
        }
        return EnumC0100t.UNKNOWN;
    }

    @Override // H.InterfaceC0104v
    public final EnumC0098s m() {
        InterfaceC0104v interfaceC0104v = this.f4198H;
        if (interfaceC0104v != null) {
            return interfaceC0104v.m();
        }
        return EnumC0098s.UNKNOWN;
    }
}
