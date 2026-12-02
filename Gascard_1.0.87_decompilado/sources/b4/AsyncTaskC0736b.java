package b4;

import android.os.AsyncTask;
import c4.e;
import d4.g;
import d4.h;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: b4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AsyncTaskC0736b extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0737c f6250a;

    public AsyncTaskC0736b(C0737c c0737c) {
        this.f6250a = c0737c;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Float[] fArr = (Float[]) objArr;
        e eVar = this.f6250a.f6254Q;
        ((ReentrantReadWriteLock) eVar.f602a).writeLock().lock();
        try {
            return eVar.f6443b.p(fArr[0].floatValue());
        } finally {
            eVar.m();
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = (Set) obj;
        h hVar = this.f6250a.f6255X.f7183o;
        synchronized (hVar) {
            hVar.f7166b = new g(hVar.f7167c, set);
        }
        hVar.sendEmptyMessage(0);
    }
}
