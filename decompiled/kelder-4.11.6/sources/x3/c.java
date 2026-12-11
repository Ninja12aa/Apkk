package x3;

import android.os.AsyncTask;
import java.util.Set;

/* loaded from: classes.dex */
public final class c extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f12597a;

    public c(j jVar) {
        this.f12597a = jVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Float[] fArr = (Float[]) objArr;
        y3.d dVar = this.f12597a.f12601V;
        dVar.A();
        try {
            return dVar.f12666T.D(fArr[0].floatValue());
        } finally {
            dVar.B();
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f12597a.f12602W.onClustersChanged((Set) obj);
    }
}
