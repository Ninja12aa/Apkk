package B2;

import a7.C0363a;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import y0.C1516k;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f322a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f323b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f324c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f325d;

    public /* synthetic */ f(Object obj, int i9, int i10, Object obj2) {
        this.f322a = i10;
        this.f324c = obj;
        this.f323b = i9;
        this.f325d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f322a) {
            case 0:
                kotlin.jvm.internal.r rVar = (kotlin.jvm.internal.r) this.f324c;
                int i9 = this.f323b;
                Context context = (Context) this.f325d;
                if (!O2.a.b(h.class)) {
                    try {
                        h.e.m(i9, "$billingClientVersion");
                        ((i) rVar.f13730a).a(w.SUBS, new g(i9, 1, context));
                        break;
                    } catch (Throwable th) {
                        O2.a.a(th, h.class);
                        return;
                    }
                }
                break;
            case 1:
                ((L1.c) ((L1.a) this.f324c).f4279d).d(this.f323b, (Serializable) this.f325d);
                break;
            case 2:
                Object obj = ((C0363a) this.f325d).f8461b;
                f.k kVar = (f.k) this.f324c;
                String str = (String) kVar.f11859a.get(Integer.valueOf(this.f323b));
                if (str != null) {
                    h.f fVar = (h.f) kVar.f11863e.get(str);
                    if ((fVar != null ? fVar.f12313a : null) != null) {
                        h.b bVar = fVar.f12313a;
                        if (kVar.f11862d.remove(str)) {
                            bVar.b(obj);
                            break;
                        }
                    } else {
                        kVar.f11865g.remove(str);
                        kVar.f11864f.put(str, obj);
                        break;
                    }
                }
                break;
            case 3:
                ((f.k) this.f324c).a(this.f323b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f325d));
                break;
            default:
                Iterator it = ((CopyOnWriteArraySet) this.f324c).iterator();
                while (it.hasNext()) {
                    C1516k c1516k = (C1516k) it.next();
                    if (!c1516k.f17694d) {
                        int i10 = this.f323b;
                        if (i10 != -1) {
                            c1516k.f17692b.a(i10);
                        }
                        c1516k.f17693c = true;
                        ((InterfaceC1514i) this.f325d).invoke(c1516k.f17691a);
                    }
                }
                break;
        }
    }
}
