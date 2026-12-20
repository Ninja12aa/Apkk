package p000a0;

import Q.q;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import java.util.Iterator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements SessionConfig.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f10447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f10450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f10451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f10452f;

    public /* synthetic */ c(d dVar, String str, String str2, v vVar, u uVar, u uVar2) {
        this.f10447a = dVar;
        this.f10448b = str;
        this.f10449c = str2;
        this.f10450d = vVar;
        this.f10451e = uVar;
        this.f10452f = uVar2;
    }

    @Override // androidx.camera.core.impl.SessionConfig.d
    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        d dVar = this.f10447a;
        if (dVar.d() == null) {
            return;
        }
        dVar.K();
        dVar.I(dVar.M(this.f10448b, this.f10449c, this.f10450d, this.f10451e, this.f10452f));
        dVar.t();
        h hVar = dVar.f10462s;
        hVar.getClass();
        q.a();
        Iterator<UseCase> it = hVar.f10477a.iterator();
        while (it.hasNext()) {
            hVar.d(it.next());
        }
    }
}
