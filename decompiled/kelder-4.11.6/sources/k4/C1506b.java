package k4;

import io.flutter.plugin.common.MethodChannel;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: k4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1506b implements InterfaceC1508d {

    /* renamed from: S, reason: collision with root package name */
    public final MethodChannel.Result f10523S;

    public C1506b(MethodChannel.Result result) {
        this.f10523S = result;
    }

    @Override // k4.InterfaceC1508d
    public final void e(Serializable serializable) {
        this.f10523S.success(serializable);
    }

    @Override // k4.InterfaceC1508d
    public final void i(String str, HashMap hashMap) {
        this.f10523S.error("sqlite_error", str, hashMap);
    }
}
