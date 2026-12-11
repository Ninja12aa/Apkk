package w;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import u.W;

/* loaded from: classes.dex */
public final class q implements s {

    /* renamed from: a, reason: collision with root package name */
    public final SessionConfiguration f12277a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12278b;

    public q(ArrayList arrayList, G.k kVar, W w3) {
        i iVar;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, t.a(arrayList), kVar, w3);
        this.f12277a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                iVar = null;
            } else {
                int i5 = Build.VERSION.SDK_INT;
                iVar = new i(i5 >= 33 ? new p(outputConfiguration) : i5 >= 28 ? new o(new n(outputConfiguration)) : i5 >= 26 ? new m(new l(outputConfiguration)) : new k(new j(outputConfiguration)));
            }
            arrayList2.add(iVar);
        }
        this.f12278b = Collections.unmodifiableList(arrayList2);
    }

    @Override // w.s
    public final Executor a() {
        return this.f12277a.getExecutor();
    }

    @Override // w.s
    public final Object b() {
        return this.f12277a;
    }

    @Override // w.s
    public final int c() {
        return this.f12277a.getSessionType();
    }

    @Override // w.s
    public final CameraCaptureSession.StateCallback d() {
        return this.f12277a.getStateCallback();
    }

    @Override // w.s
    public final List e() {
        return this.f12278b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return Objects.equals(this.f12277a, ((q) obj).f12277a);
        }
        return false;
    }

    @Override // w.s
    public final h f() {
        return h.a(this.f12277a.getInputConfiguration());
    }

    @Override // w.s
    public final void g(h hVar) {
        this.f12277a.setInputConfiguration(hVar.f12265a.f12264a);
    }

    @Override // w.s
    public final void h(CaptureRequest captureRequest) {
        this.f12277a.setSessionParameters(captureRequest);
    }

    public final int hashCode() {
        return this.f12277a.hashCode();
    }
}
