package p000a0;

import S.o;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.v;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements v.b<d, f, e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f10470a;

    public e() {
        this(q.W());
    }

    public e(q qVar) {
        this.f10470a = qVar;
        d dVar = o.f6716c;
        Class cls = (Class) qVar.e(dVar, null);
        if (cls != null && !cls.equals(d.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        qVar.s(v.f13845J, UseCaseConfigFactory.CaptureType.STREAM_SHARING);
        qVar.s(dVar, d.class);
        d dVar2 = o.f6715b;
        if (qVar.e(dVar2, null) == null) {
            qVar.s(dVar2, d.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    @Override // androidx.camera.core.G
    public final p b() {
        return this.f10470a;
    }

    @Override // androidx.camera.core.impl.v.b
    public final v c() {
        return new f(r.V(this.f10470a));
    }
}
