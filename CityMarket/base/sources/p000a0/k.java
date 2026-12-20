package p000a0;

import O.InterfaceC0969u;
import O.P;
import Q.r;
import java.util.UUID;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10496c;

    public k(InterfaceC0969u interfaceC0969u) {
        super(interfaceC0969u);
        this.f10495b = "virtual-" + interfaceC0969u.g() + "-" + UUID.randomUUID().toString();
    }

    @Override // O.P, androidx.camera.core.InterfaceC1433u
    public final int d() {
        return v(0);
    }

    @Override // O.P, O.InterfaceC0969u
    public final String g() {
        return this.f10495b;
    }

    @Override // O.P, androidx.camera.core.InterfaceC1433u
    public final int v(int i10) {
        return r.j(super.v(i10) - this.f10496c);
    }
}
