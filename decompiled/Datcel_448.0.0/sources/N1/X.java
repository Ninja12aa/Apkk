package N1;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: s, reason: collision with root package name */
    public static final List f4491s = Collections.EMPTY_LIST;

    /* renamed from: a, reason: collision with root package name */
    public final View f4492a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f4493b;

    /* renamed from: j, reason: collision with root package name */
    public int f4501j;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f4507r;

    /* renamed from: c, reason: collision with root package name */
    public int f4494c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f4495d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f4496e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f4497f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f4498g = -1;

    /* renamed from: h, reason: collision with root package name */
    public X f4499h = null;

    /* renamed from: i, reason: collision with root package name */
    public X f4500i = null;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f4502k = null;
    public final List l = null;
    public int m = 0;

    /* renamed from: n, reason: collision with root package name */
    public O f4503n = null;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4504o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f4505p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f4506q = -1;

    public X(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f4492a = view;
    }

    public final void a(int i9) {
        this.f4501j = i9 | this.f4501j;
    }

    public final int b() {
        int i9 = this.f4498g;
        return i9 == -1 ? this.f4494c : i9;
    }

    public final List c() {
        ArrayList arrayList;
        return ((this.f4501j & 1024) != 0 || (arrayList = this.f4502k) == null || arrayList.size() == 0) ? f4491s : this.l;
    }

    public final boolean d() {
        View view = this.f4492a;
        return (view.getParent() == null || view.getParent() == this.f4507r) ? false : true;
    }

    public final boolean e() {
        return (this.f4501j & 1) != 0;
    }

    public final boolean f() {
        return (this.f4501j & 4) != 0;
    }

    public final boolean g() {
        if ((this.f4501j & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = U.L.f6624a;
        return !this.f4492a.hasTransientState();
    }

    public final boolean h() {
        return (this.f4501j & 8) != 0;
    }

    public final boolean i() {
        return this.f4503n != null;
    }

    public final boolean j() {
        return (this.f4501j & 256) != 0;
    }

    public final boolean k() {
        return (this.f4501j & 2) != 0;
    }

    public final void l(int i9, boolean z8) {
        if (this.f4495d == -1) {
            this.f4495d = this.f4494c;
        }
        if (this.f4498g == -1) {
            this.f4498g = this.f4494c;
        }
        if (z8) {
            this.f4498g += i9;
        }
        this.f4494c += i9;
        View view = this.f4492a;
        if (view.getLayoutParams() != null) {
            ((J) view.getLayoutParams()).f4448c = true;
        }
    }

    public final void m() {
        this.f4501j = 0;
        this.f4494c = -1;
        this.f4495d = -1;
        this.f4496e = -1L;
        this.f4498g = -1;
        this.m = 0;
        this.f4499h = null;
        this.f4500i = null;
        ArrayList arrayList = this.f4502k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f4501j &= -1025;
        this.f4505p = 0;
        this.f4506q = -1;
        RecyclerView.j(this);
    }

    public final void n(boolean z8) {
        int i9 = this.m;
        int i10 = z8 ? i9 - 1 : i9 + 1;
        this.m = i10;
        if (i10 < 0) {
            this.m = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z8 && i10 == 1) {
            this.f4501j |= 16;
        } else if (z8 && i10 == 0) {
            this.f4501j &= -17;
        }
    }

    public final boolean o() {
        return (this.f4501j & 128) != 0;
    }

    public final boolean p() {
        return (this.f4501j & 32) != 0;
    }

    public final String toString() {
        StringBuilder c3 = B.j.c(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
        c3.append(Integer.toHexString(hashCode()));
        c3.append(" position=");
        c3.append(this.f4494c);
        c3.append(" id=");
        c3.append(this.f4496e);
        c3.append(", oldPos=");
        c3.append(this.f4495d);
        c3.append(", pLpos:");
        c3.append(this.f4498g);
        StringBuilder sb = new StringBuilder(c3.toString());
        if (i()) {
            sb.append(" scrap ");
            sb.append(this.f4504o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (f()) {
            sb.append(" invalid");
        }
        if (!e()) {
            sb.append(" unbound");
        }
        if ((this.f4501j & 2) != 0) {
            sb.append(" update");
        }
        if (h()) {
            sb.append(" removed");
        }
        if (o()) {
            sb.append(" ignored");
        }
        if (j()) {
            sb.append(" tmpDetached");
        }
        if (!g()) {
            sb.append(" not recyclable(" + this.m + ")");
        }
        if ((this.f4501j & 512) != 0 || f()) {
            sb.append(" undefined adapter position");
        }
        if (this.f4492a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
