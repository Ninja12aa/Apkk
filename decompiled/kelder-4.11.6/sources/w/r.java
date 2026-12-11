package w;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import u.W;

/* loaded from: classes.dex */
public final class r implements s {

    /* renamed from: a, reason: collision with root package name */
    public final List f12279a;

    /* renamed from: b, reason: collision with root package name */
    public final W f12280b;

    /* renamed from: c, reason: collision with root package name */
    public final G.k f12281c;

    /* renamed from: d, reason: collision with root package name */
    public h f12282d = null;

    public r(ArrayList arrayList, G.k kVar, W w3) {
        this.f12279a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f12280b = w3;
        this.f12281c = kVar;
    }

    @Override // w.s
    public final Executor a() {
        return this.f12281c;
    }

    @Override // w.s
    public final Object b() {
        return null;
    }

    @Override // w.s
    public final int c() {
        return 0;
    }

    @Override // w.s
    public final CameraCaptureSession.StateCallback d() {
        return this.f12280b;
    }

    @Override // w.s
    public final List e() {
        return this.f12279a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (Objects.equals(this.f12282d, rVar.f12282d)) {
                List list = this.f12279a;
                int size = list.size();
                List list2 = rVar.f12279a;
                if (size == list2.size()) {
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        if (((i) list.get(i5)).equals(list2.get(i5))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w.s
    public final h f() {
        return this.f12282d;
    }

    @Override // w.s
    public final void g(h hVar) {
        this.f12282d = hVar;
    }

    public final int hashCode() {
        int hashCode = this.f12279a.hashCode() ^ 31;
        int i5 = (hashCode << 5) - hashCode;
        h hVar = this.f12282d;
        int hashCode2 = (hVar == null ? 0 : hVar.f12265a.f12264a.hashCode()) ^ i5;
        return (hashCode2 << 5) - hashCode2;
    }

    @Override // w.s
    public final void h(CaptureRequest captureRequest) {
    }
}
