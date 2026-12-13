package N1;

import android.view.View;
import java.util.List;

/* renamed from: N1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4660a;

    /* renamed from: b, reason: collision with root package name */
    public int f4661b;

    /* renamed from: c, reason: collision with root package name */
    public int f4662c;

    /* renamed from: d, reason: collision with root package name */
    public int f4663d;

    /* renamed from: e, reason: collision with root package name */
    public int f4664e;

    /* renamed from: f, reason: collision with root package name */
    public int f4665f;

    /* renamed from: g, reason: collision with root package name */
    public int f4666g;

    /* renamed from: h, reason: collision with root package name */
    public int f4667h;

    /* renamed from: i, reason: collision with root package name */
    public int f4668i;

    /* renamed from: j, reason: collision with root package name */
    public int f4669j;

    /* renamed from: k, reason: collision with root package name */
    public List f4670k;
    public boolean l;

    public final void a(View view) {
        int b9;
        int size = this.f4670k.size();
        View view2 = null;
        int i9 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        for (int i10 = 0; i10 < size; i10++) {
            View view3 = ((X) this.f4670k.get(i10)).f4492a;
            J j9 = (J) view3.getLayoutParams();
            if (view3 != view && !j9.f4446a.h() && (b9 = (j9.f4446a.b() - this.f4663d) * this.f4664e) >= 0 && b9 < i9) {
                view2 = view3;
                if (b9 == 0) {
                    break;
                } else {
                    i9 = b9;
                }
            }
        }
        if (view2 == null) {
            this.f4663d = -1;
        } else {
            this.f4663d = ((J) view2.getLayoutParams()).f4446a.b();
        }
    }

    public final View b(O o8) {
        List list = this.f4670k;
        if (list == null) {
            View view = o8.i(this.f4663d, Long.MAX_VALUE).f4492a;
            this.f4663d += this.f4664e;
            return view;
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = ((X) this.f4670k.get(i9)).f4492a;
            J j9 = (J) view2.getLayoutParams();
            if (!j9.f4446a.h() && this.f4663d == j9.f4446a.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
