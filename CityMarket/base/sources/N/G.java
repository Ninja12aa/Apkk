package N;

import android.content.res.Configuration;
import androidx.fragment.app.ActivityC1473j;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements D0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4715b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f4714a = i10;
        this.f4715b = obj;
    }

    @Override // D0.a
    public final void accept(Object obj) throws Exception {
        switch (this.f4714a) {
            case 0:
                H.b bVar = (H.b) obj;
                H h10 = (H) this.f4715b;
                if (!((J) bVar.b().f4740i).f4751g) {
                    h10.f4716a.execute(new A3.d(5, h10, bVar));
                } else {
                    bVar.a().close();
                }
                break;
            default:
                ((ActivityC1473j) this.f4715b).lambda$init$1((Configuration) obj);
                break;
        }
    }
}
