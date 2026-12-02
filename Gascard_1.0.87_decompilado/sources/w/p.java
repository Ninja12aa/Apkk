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
import u.J;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p implements r {

    /* renamed from: a, reason: collision with root package name */
    public final SessionConfiguration f13869a;

    /* renamed from: b, reason: collision with root package name */
    public final List f13870b;

    public p(int i6, ArrayList arrayList, J.i iVar, J j) {
        j jVar;
        h hVar;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(i6, s.a(arrayList), iVar, j);
        this.f13869a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                hVar = null;
            } else {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 33) {
                    jVar = new j(outputConfiguration);
                } else if (i7 >= 28) {
                    jVar = new j(new m(outputConfiguration));
                } else if (i7 >= 26) {
                    jVar = new j(new k(outputConfiguration));
                } else {
                    jVar = new j(new i(outputConfiguration));
                }
                hVar = new h(jVar);
            }
            arrayList2.add(hVar);
        }
        this.f13870b = Collections.unmodifiableList(arrayList2);
    }

    @Override // w.r
    public final Object a() {
        return this.f13869a;
    }

    @Override // w.r
    public final int b() {
        return this.f13869a.getSessionType();
    }

    @Override // w.r
    public final CameraCaptureSession.StateCallback c() {
        return this.f13869a.getStateCallback();
    }

    @Override // w.r
    public final List d() {
        return this.f13870b;
    }

    @Override // w.r
    public final g e() {
        return g.a(this.f13869a.getInputConfiguration());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        return Objects.equals(this.f13869a, ((p) obj).f13869a);
    }

    @Override // w.r
    public final Executor f() {
        return this.f13869a.getExecutor();
    }

    @Override // w.r
    public final void g(g gVar) {
        this.f13869a.setInputConfiguration(gVar.f13857a.f13856a);
    }

    @Override // w.r
    public final void h(CaptureRequest captureRequest) {
        this.f13869a.setSessionParameters(captureRequest);
    }

    public final int hashCode() {
        return this.f13869a.hashCode();
    }
}
