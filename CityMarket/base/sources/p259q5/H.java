package p259q5;

import T5.f;
import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import p227o5.C3125b;
import p243p5.a;
import p275r5.AbstractC3234c;
import p275r5.J;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f34938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(N n10, Map map) {
        super(n10, null);
        Objects.requireNonNull(n10);
        this.f34938c = n10;
        this.f34937b = map;
    }

    @Override // p259q5.M
    public final void a() {
        f fVar;
        N n10 = this.f34938c;
        J j10 = new J(n10.f34957d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map map = this.f34937b;
        for (a.f fVar2 : map.keySet()) {
            if (!fVar2.k() || ((E) map.get(fVar2)).f34928c) {
                arrayList2.add(fVar2);
            } else {
                arrayList.add(fVar2);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        int i10 = 0;
        int iA = -1;
        Context context = n10.f34956c;
        if (!zIsEmpty) {
            int size = arrayList.size();
            while (i10 < size) {
                iA = j10.a(context, (a.f) arrayList.get(i10));
                i10++;
                if (iA != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                iA = j10.a(context, (a.f) arrayList2.get(i10));
                i10++;
                if (iA == 0) {
                    break;
                }
            }
        }
        X x10 = n10.f34954a;
        if (iA != 0) {
            F f10 = new F(this, n10, new C3125b(iA, null));
            W w10 = x10.f35029i;
            w10.sendMessage(w10.obtainMessage(1, f10));
            return;
        }
        if (n10.f34966m && (fVar = n10.f34964k) != null) {
            fVar.c();
        }
        for (a.f fVar3 : map.keySet()) {
            AbstractC3234c.InterfaceC0450c interfaceC0450c = (AbstractC3234c.InterfaceC0450c) map.get(fVar3);
            if (!fVar3.k() || j10.a(context, fVar3) == 0) {
                fVar3.j(interfaceC0450c);
            } else {
                G g10 = new G(this, n10, interfaceC0450c);
                W w11 = x10.f35029i;
                w11.sendMessage(w11.obtainMessage(1, g10));
            }
        }
    }
}
