package w;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import u.J;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements r {

    /* renamed from: a, reason: collision with root package name */
    public final List f13871a;

    /* renamed from: b, reason: collision with root package name */
    public final J f13872b;

    /* renamed from: c, reason: collision with root package name */
    public final J.i f13873c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13874d;

    /* renamed from: e, reason: collision with root package name */
    public g f13875e = null;

    public q(int i6, ArrayList arrayList, J.i iVar, J j) {
        this.f13874d = i6;
        this.f13871a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f13872b = j;
        this.f13873c = iVar;
    }

    @Override // w.r
    public final Object a() {
        return null;
    }

    @Override // w.r
    public final int b() {
        return this.f13874d;
    }

    @Override // w.r
    public final CameraCaptureSession.StateCallback c() {
        return this.f13872b;
    }

    @Override // w.r
    public final List d() {
        return this.f13871a;
    }

    @Override // w.r
    public final g e() {
        return this.f13875e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            List list = qVar.f13871a;
            if (Objects.equals(this.f13875e, qVar.f13875e) && this.f13874d == qVar.f13874d) {
                List list2 = this.f13871a;
                if (list2.size() == list.size()) {
                    for (int i6 = 0; i6 < list2.size(); i6++) {
                        if (!((h) list2.get(i6)).equals(list.get(i6))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w.r
    public final Executor f() {
        return this.f13873c;
    }

    @Override // w.r
    public final void g(g gVar) {
        if (this.f13874d != 1) {
            this.f13875e = gVar;
            return;
        }
        throw new UnsupportedOperationException("Method not supported for high speed session types");
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f13871a.hashCode() ^ 31;
        int i6 = (hashCode2 << 5) - hashCode2;
        g gVar = this.f13875e;
        if (gVar == null) {
            hashCode = 0;
        } else {
            hashCode = gVar.f13857a.hashCode();
        }
        int i7 = hashCode ^ i6;
        return this.f13874d ^ ((i7 << 5) - i7);
    }

    @Override // w.r
    public final void h(CaptureRequest captureRequest) {
    }
}
