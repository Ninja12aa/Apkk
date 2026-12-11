package C0;

import B.C0036y;
import android.view.View;
import c5.InterfaceC0765t;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.m implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f555S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f556T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i5, Object obj) {
        super(1);
        this.f555S = i5;
        this.f556T = obj;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        switch (this.f555S) {
            case 0:
                Throwable th = (Throwable) obj;
                T t3 = (T) this.f556T;
                if (th != null) {
                    t3.f578h.H(new C0047e0(th));
                }
                if (t3.j.f1654T != F4.n.f1659a) {
                    ((C0041b0) t3.j.getValue()).close();
                }
                return F4.p.f1660a;
            case 1:
                File it = (File) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return new n0(((InterfaceC0765t) this.f556T).d(), it);
            case 2:
                return ((C0036y) this.f556T).j;
            default:
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.l.f(entry, "entry");
                View view = (View) entry.getValue();
                Field field = w0.I.f12291a;
                return Boolean.valueOf(G4.k.k((Collection) this.f556T, view.getTransitionName()));
        }
    }
}
