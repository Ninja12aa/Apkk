package V4;

import android.database.ContentObserver;
import android.os.Handler;
import com.google.android.gms.internal.auth.C0802j;
import com.google.android.gms.internal.auth.C0809p;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4743a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4744b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C0802j c0802j) {
        super(null);
        this.f4744b = c0802j;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f4743a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        switch (this.f4743a) {
            case 0:
                super.onChange(z3);
                u uVar = (u) this.f4744b;
                if (uVar.f4757e0 != null) {
                    uVar.d();
                    return;
                }
                return;
            default:
                C0802j c0802j = (C0802j) this.f4744b;
                synchronized (c0802j.f6632d) {
                    c0802j.f6633e = null;
                    C0809p.f6656i.incrementAndGet();
                }
                synchronized (c0802j) {
                    try {
                        Iterator it = c0802j.f6634f.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, Handler handler) {
        super(handler);
        this.f4744b = uVar;
    }
}
