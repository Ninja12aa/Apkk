package androidx.lifecycle;

import android.os.Looper;

/* JADX INFO: compiled from: MutableLiveData.java */
/* JADX INFO: loaded from: classes.dex */
public class z<T> extends AbstractC1499w<T> {
    public z() {
    }

    public z(T t10) {
        super(t10);
    }

    public final void l(T t10) {
        boolean z10;
        synchronized (this.f15329a) {
            z10 = this.f15334f == AbstractC1499w.f15328k;
            this.f15334f = t10;
        }
        if (z10) {
            p269r.b bVarA = p269r.b.a();
            AbstractC1499w.a aVar = this.f15338j;
            p269r.c cVar = bVarA.f35420a;
            if (cVar.f35423c == null) {
                synchronized (cVar.f35421a) {
                    try {
                        if (cVar.f35423c == null) {
                            cVar.f35423c = p269r.c.a(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            cVar.f35423c.post(aVar);
        }
    }
}
