package C0;

import android.os.Looper;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.Arrays;
import w0.C1402a;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1525t;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f695a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f696b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f697c;

    public /* synthetic */ M(V v9, int i9, boolean z8) {
        this.f695a = 0;
        this.f697c = v9;
        this.f696b = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f696b;
        Object obj = this.f697c;
        switch (this.f695a) {
            case 0:
                V v9 = (V) obj;
                ((t0) v9.f750a[i9].f1034e).g();
                D0.f fVar = v9.f734J;
                fVar.M(fVar.L(), 1033, new C0025s(18));
                break;
            case 1:
                E0.h hVar = (E0.h) obj;
                hVar.getClass();
                String str = AbstractC1527v.f17731a;
                D2.n nVar = hVar.f1924b.f636a.f643C;
                B b9 = new B(i9, 2);
                nVar.getClass();
                AbstractC1506a.i(Looper.myLooper() == ((C1525t) nVar.f1416c).f17726a.getLooper());
                nVar.f1414a++;
                nVar.i(new s2.d(8, nVar, b9));
                nVar.n(Integer.valueOf(i9));
                break;
            case 2:
                ((K.b) obj).h(i9);
                break;
            case 3:
                int i10 = i9 & 4;
                H1.E e9 = ((io.flutter.plugin.platform.e) obj).f12783b;
                if (i10 != 0) {
                    R2.C c3 = (R2.C) e9.f2521d;
                    c3.getClass();
                    ((Z6.r) c3.f5717b).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                    break;
                } else {
                    R2.C c9 = (R2.C) e9.f2521d;
                    c9.getClass();
                    ((Z6.r) c9.f5717b).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    break;
                }
            case 4:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.f10480p.get();
                if (view != null) {
                    sideSheetBehavior.t(view, i9, false);
                    break;
                }
                break;
            default:
                ((C1402a) obj).f17225b.onAudioFocusChange(i9);
                break;
        }
    }

    public /* synthetic */ M(Object obj, int i9, int i10) {
        this.f695a = i10;
        this.f697c = obj;
        this.f696b = i9;
    }
}
