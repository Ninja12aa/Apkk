package R;

import B2.x;
import I.RunnableC0054c;
import N1.I;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.internal.A;
import g0.AbstractC0734g;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import t.o;
import t.s;
import t.v;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5624a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5625b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5626c;

    public /* synthetic */ a(Object obj, int i9, int i10) {
        this.f5624a = i10;
        this.f5626c = obj;
        this.f5625b = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera;
        switch (this.f5624a) {
            case 0:
                K.b bVar = (K.b) ((L5.c) this.f5626c).f4340a;
                if (bVar != null) {
                    bVar.h(this.f5625b);
                    break;
                }
                break;
            case 1:
                int i9 = this.f5625b;
                try {
                    camera = i9 == -1 ? Camera.open() : Camera.open(i9);
                } catch (Exception unused) {
                    camera = null;
                }
                new Handler(Looper.getMainLooper()).post(new RunnableC0054c(15, this, camera, false));
                break;
            case 2:
                ((A) this.f5626c).b(this.f5625b);
                break;
            case 3:
                RecyclerView recyclerView = ((com.google.android.material.datepicker.k) this.f5626c).f10395r0;
                if (!recyclerView.f9215H) {
                    I i10 = recyclerView.f9264y;
                    if (i10 != null) {
                        i10.v0(recyclerView, this.f5625b);
                        break;
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        break;
                    }
                }
                break;
            case 4:
                ArrayList arrayList = (ArrayList) this.f5626c;
                int size = arrayList.size();
                int i11 = 0;
                if (this.f5625b == 1) {
                    while (i11 < size) {
                        ((AbstractC0734g) arrayList.get(i11)).b();
                        i11++;
                    }
                    break;
                } else {
                    while (i11 < size) {
                        ((AbstractC0734g) arrayList.get(i11)).a();
                        i11++;
                    }
                    break;
                }
            default:
                v vVar = ((o) this.f5626c).f16095l0;
                if (vVar.f16102c == null) {
                    vVar.f16102c = new s();
                }
                vVar.f16102c.R(this.f5625b);
                break;
        }
    }

    public a(A a2, int i9) {
        this.f5624a = 2;
        this.f5625b = i9;
        Objects.requireNonNull(a2);
        this.f5626c = a2;
    }

    public a(o oVar, int i9, CharSequence charSequence) {
        this.f5624a = 5;
        this.f5626c = oVar;
        this.f5625b = i9;
    }

    public a(List list, int i9, Throwable th) {
        this.f5624a = 4;
        x.e(list, "initCallbacks cannot be null");
        this.f5626c = new ArrayList(list);
        this.f5625b = i9;
    }
}
