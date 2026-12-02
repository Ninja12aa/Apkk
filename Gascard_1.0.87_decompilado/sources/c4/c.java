package c4;

import java.util.ArrayList;
import java.util.List;
import m0.AbstractC1394c;
import u2.t;
import w0.AbstractC1861g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6436H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6437L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f6438M;

    public /* synthetic */ c(Object obj, int i6, int i7) {
        this.f6436H = i7;
        this.f6438M = obj;
        this.f6437L = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6436H) {
            case 0:
                try {
                    Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
                } catch (InterruptedException unused) {
                }
                ((d) this.f6438M).q(this.f6437L);
                return;
            case 1:
                ((t) this.f6438M).h(this.f6437L);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f6438M;
                int size = arrayList.size();
                int i6 = 0;
                if (this.f6437L != 1) {
                    while (i6 < size) {
                        ((AbstractC1861g) arrayList.get(i6)).a();
                        i6++;
                    }
                    return;
                } else {
                    while (i6 < size) {
                        ((AbstractC1861g) arrayList.get(i6)).b();
                        i6++;
                    }
                    return;
                }
        }
    }

    public c(List list, int i6, Throwable th) {
        this.f6436H = 2;
        AbstractC1394c.e("initCallbacks cannot be null", list);
        this.f6438M = new ArrayList(list);
        this.f6437L = i6;
    }
}
