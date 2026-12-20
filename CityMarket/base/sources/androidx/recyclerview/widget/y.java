package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f15903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15904b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15905a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15909e;

        public final boolean a() {
            int i10;
            int i11;
            int i12;
            int i13 = this.f15905a;
            int i14 = 2;
            if ((i13 & 7) != 0) {
                int i15 = this.f15908d;
                int i16 = this.f15906b;
                if (i15 > i16) {
                    i12 = 1;
                } else {
                    i12 = i15 == i16 ? 2 : 4;
                }
                if ((i12 & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 112) != 0) {
                int i17 = this.f15908d;
                int i18 = this.f15907c;
                if (i17 > i18) {
                    i11 = 1;
                } else {
                    i11 = i17 == i18 ? 2 : 4;
                }
                if (((i11 << 4) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 1792) != 0) {
                int i19 = this.f15909e;
                int i20 = this.f15906b;
                if (i19 > i20) {
                    i10 = 1;
                } else {
                    i10 = i19 == i20 ? 2 : 4;
                }
                if (((i10 << 8) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 28672) != 0) {
                int i21 = this.f15909e;
                int i22 = this.f15907c;
                if (i21 > i22) {
                    i14 = 1;
                } else if (i21 != i22) {
                    i14 = 4;
                }
                if ((i13 & (i14 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    public interface b {
        int a(View view);

        int b();

        int c();

        View d(int i10);

        int e(View view);
    }

    public y(b bVar) {
        this.f15903a = bVar;
    }

    public final View a(int i10, int i11, int i12, int i13) {
        b bVar = this.f15903a;
        int iB = bVar.b();
        int iC = bVar.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewD = bVar.d(i10);
            int iA = bVar.a(viewD);
            int iE = bVar.e(viewD);
            a aVar = this.f15904b;
            aVar.f15906b = iB;
            aVar.f15907c = iC;
            aVar.f15908d = iA;
            aVar.f15909e = iE;
            if (i12 != 0) {
                aVar.f15905a = i12;
                if (aVar.a()) {
                    return viewD;
                }
            }
            if (i13 != 0) {
                aVar.f15905a = i13;
                if (aVar.a()) {
                    view = viewD;
                }
            }
            i10 += i14;
        }
        return view;
    }

    public final boolean b(View view) {
        b bVar = this.f15903a;
        int iB = bVar.b();
        int iC = bVar.c();
        int iA = bVar.a(view);
        int iE = bVar.e(view);
        a aVar = this.f15904b;
        aVar.f15906b = iB;
        aVar.f15907c = iC;
        aVar.f15908d = iA;
        aVar.f15909e = iE;
        aVar.f15905a = 24579;
        return aVar.a();
    }
}
