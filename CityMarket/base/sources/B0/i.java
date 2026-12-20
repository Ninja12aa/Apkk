package B0;

import java.util.ArrayList;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements D0.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f335a;

    public i(String str) {
        this.f335a = str;
    }

    @Override // D0.a
    public final void accept(j.a aVar) {
        j.a aVar2 = aVar;
        synchronized (j.f338c) {
            try {
                p080f0.h<String, ArrayList<D0.a<j.a>>> hVar = j.f339d;
                ArrayList<D0.a<j.a>> arrayList = hVar.get(this.f335a);
                if (arrayList == null) {
                    return;
                }
                hVar.remove(this.f335a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
