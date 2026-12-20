package p321u3;

import kotlin.f;
import p304t2.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f36509b;

    public /* synthetic */ b(f fVar, int i10) {
        this.f36508a = i10;
        this.f36509b = fVar;
    }

    @Override // p304t2.a
    public final void a(Throwable th) {
        switch (this.f36508a) {
            case 0:
                ((A3.b) this.f36509b).invoke(null, th);
                break;
            case 1:
                ((A3.b) this.f36509b).invoke(null, th);
                break;
            default:
                ((D7.a) this.f36509b).invoke(th);
                break;
        }
    }
}
