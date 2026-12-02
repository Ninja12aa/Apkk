package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e extends RecyclerView.n {

    /* renamed from: a, reason: collision with root package name */
    private ViewPager2.i f4887a;

    /* renamed from: b, reason: collision with root package name */
    private final ViewPager2 f4888b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView f4889c;

    /* renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f4890d;

    /* renamed from: e, reason: collision with root package name */
    private int f4891e;

    /* renamed from: f, reason: collision with root package name */
    private int f4892f;

    /* renamed from: g, reason: collision with root package name */
    private a f4893g;

    /* renamed from: h, reason: collision with root package name */
    private int f4894h;

    /* renamed from: i, reason: collision with root package name */
    private int f4895i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4896j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4897k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4898l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4899m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f4900a;

        /* renamed from: b, reason: collision with root package name */
        float f4901b;

        /* renamed from: c, reason: collision with root package name */
        int f4902c;

        a() {
        }

        void a() {
            this.f4900a = -1;
            this.f4901b = 0.0f;
            this.f4902c = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(ViewPager2 viewPager2) {
        this.f4888b = viewPager2;
        RecyclerView recyclerView = viewPager2.f4848m;
        this.f4889c = recyclerView;
        this.f4890d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f4893g = new a();
        n();
    }

    private void c(int i6, float f6, int i7) {
        ViewPager2.i iVar = this.f4887a;
        if (iVar != null) {
            iVar.onPageScrolled(i6, f6, i7);
        }
    }

    private void d(int i6) {
        ViewPager2.i iVar = this.f4887a;
        if (iVar != null) {
            iVar.onPageSelected(i6);
        }
    }

    private void e(int i6) {
        if ((this.f4891e != 3 || this.f4892f != 0) && this.f4892f != i6) {
            this.f4892f = i6;
            ViewPager2.i iVar = this.f4887a;
            if (iVar != null) {
                iVar.onPageScrollStateChanged(i6);
            }
        }
    }

    private int f() {
        return this.f4890d.Z1();
    }

    private boolean k() {
        int i6 = this.f4891e;
        if (i6 == 1 || i6 == 4) {
            return true;
        }
        return false;
    }

    private void n() {
        this.f4891e = 0;
        this.f4892f = 0;
        this.f4893g.a();
        this.f4894h = -1;
        this.f4895i = -1;
        this.f4896j = false;
        this.f4897k = false;
        this.f4899m = false;
        this.f4898l = false;
    }

    private void p(boolean z6) {
        int i6;
        this.f4899m = z6;
        if (z6) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        this.f4891e = i6;
        int i7 = this.f4895i;
        if (i7 != -1) {
            this.f4894h = i7;
            this.f4895i = -1;
        } else if (this.f4894h == -1) {
            this.f4894h = f();
        }
        e(1);
    }

    private void q() {
        int top;
        float f6;
        a aVar = this.f4893g;
        int Z1 = this.f4890d.Z1();
        aVar.f4900a = Z1;
        if (Z1 == -1) {
            aVar.a();
            return;
        }
        View C = this.f4890d.C(Z1);
        if (C == null) {
            aVar.a();
            return;
        }
        int a02 = this.f4890d.a0(C);
        int j02 = this.f4890d.j0(C);
        int m02 = this.f4890d.m0(C);
        int H = this.f4890d.H(C);
        ViewGroup.LayoutParams layoutParams = C.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            a02 += marginLayoutParams.leftMargin;
            j02 += marginLayoutParams.rightMargin;
            m02 += marginLayoutParams.topMargin;
            H += marginLayoutParams.bottomMargin;
        }
        int height = C.getHeight() + m02 + H;
        int width = C.getWidth() + a02 + j02;
        if (this.f4890d.p2() == 0) {
            top = (C.getLeft() - a02) - this.f4889c.getPaddingLeft();
            if (this.f4888b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (C.getTop() - m02) - this.f4889c.getPaddingTop();
        }
        int i6 = -top;
        aVar.f4902c = i6;
        if (i6 < 0) {
            if (new androidx.viewpager2.widget.a(this.f4890d).d()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f4902c)));
        }
        if (height == 0) {
            f6 = 0.0f;
        } else {
            f6 = i6 / height;
        }
        aVar.f4901b = f6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void a(RecyclerView recyclerView, int i6) {
        if ((this.f4891e != 1 || this.f4892f != 1) && i6 == 1) {
            p(false);
            return;
        }
        if (k() && i6 == 2) {
            if (this.f4897k) {
                e(2);
                this.f4896j = true;
                return;
            }
            return;
        }
        if (k() && i6 == 0) {
            q();
            if (!this.f4897k) {
                int i7 = this.f4893g.f4900a;
                if (i7 != -1) {
                    c(i7, 0.0f, 0);
                }
            } else {
                a aVar = this.f4893g;
                if (aVar.f4902c == 0) {
                    int i8 = this.f4894h;
                    int i9 = aVar.f4900a;
                    if (i8 != i9) {
                        d(i9);
                    }
                }
            }
            e(0);
            n();
        }
        if (this.f4891e == 2 && i6 == 0 && this.f4898l) {
            q();
            a aVar2 = this.f4893g;
            if (aVar2.f4902c == 0) {
                int i10 = this.f4895i;
                int i11 = aVar2.f4900a;
                if (i10 != i11) {
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    d(i11);
                }
                e(0);
                n();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r5 == r3.f4888b.d()) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(RecyclerView recyclerView, int i6, int i7) {
        int i8;
        boolean z6;
        this.f4897k = true;
        q();
        if (this.f4896j) {
            this.f4896j = false;
            if (i7 <= 0) {
                if (i7 == 0) {
                    if (i6 < 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                i8 = this.f4893g.f4900a;
                this.f4895i = i8;
                if (this.f4894h != i8) {
                    d(i8);
                }
            }
            a aVar = this.f4893g;
            if (aVar.f4902c != 0) {
                i8 = aVar.f4900a + 1;
                this.f4895i = i8;
                if (this.f4894h != i8) {
                }
            }
            i8 = this.f4893g.f4900a;
            this.f4895i = i8;
            if (this.f4894h != i8) {
            }
        } else if (this.f4891e == 0) {
            int i9 = this.f4893g.f4900a;
            if (i9 == -1) {
                i9 = 0;
            }
            d(i9);
        }
        a aVar2 = this.f4893g;
        int i10 = aVar2.f4900a;
        if (i10 == -1) {
            i10 = 0;
        }
        c(i10, aVar2.f4901b, aVar2.f4902c);
        a aVar3 = this.f4893g;
        int i11 = aVar3.f4900a;
        int i12 = this.f4895i;
        if ((i11 == i12 || i12 == -1) && aVar3.f4902c == 0 && this.f4892f != 1) {
            e(0);
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double g() {
        q();
        a aVar = this.f4893g;
        return aVar.f4900a + aVar.f4901b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f4892f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f4899m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        if (this.f4892f == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        this.f4898l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i6, boolean z6) {
        int i7;
        if (z6) {
            i7 = 2;
        } else {
            i7 = 3;
        }
        this.f4891e = i7;
        boolean z7 = false;
        this.f4899m = false;
        if (this.f4895i != i6) {
            z7 = true;
        }
        this.f4895i = i6;
        e(2);
        if (z7) {
            d(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ViewPager2.i iVar) {
        this.f4887a = iVar;
    }
}
