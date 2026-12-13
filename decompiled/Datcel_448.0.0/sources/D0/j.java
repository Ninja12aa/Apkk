package D0;

import N1.X;
import android.view.View;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1281a;

    /* renamed from: b, reason: collision with root package name */
    public int f1282b;

    /* renamed from: c, reason: collision with root package name */
    public int f1283c;

    public /* synthetic */ j(int i9) {
        this.f1281a = i9;
    }

    public int a() {
        int i9 = this.f1283c;
        if (i9 == 2) {
            return 10;
        }
        if (i9 == 5) {
            return 11;
        }
        if (i9 == 29) {
            return 12;
        }
        if (i9 == 42) {
            return 16;
        }
        if (i9 != 22) {
            return i9 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public void b(X x8) {
        View view = x8.f4492a;
        this.f1282b = view.getLeft();
        this.f1283c = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public V5.o c() {
        return new V5.o(this.f1282b, this.f1283c);
    }

    public String toString() {
        switch (this.f1281a) {
            case 4:
                return "<" + this.f1282b + ' ' + this.f1283c + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j(int i9, int i10, int i11) {
        this.f1281a = i11;
        this.f1282b = i9;
        this.f1283c = i10;
    }
}
