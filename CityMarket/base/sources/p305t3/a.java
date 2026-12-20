package p305t3;

import A3.b;
import kotlin.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p304t2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f36038b;

    public /* synthetic */ a(f fVar, int i10) {
        this.f36037a = i10;
        this.f36038b = fVar;
    }

    @Override // p304t2.a
    public final void a(Throwable th) {
        switch (this.f36037a) {
            case 0:
                ((b) this.f36038b).invoke(null, th);
                break;
            case 1:
                ((b) this.f36038b).invoke(null, th);
                break;
            default:
                ((D7.b) this.f36038b).invoke(th);
                break;
        }
    }
}
