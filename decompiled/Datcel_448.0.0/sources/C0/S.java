package C0;

import N1.AbstractC0161w;
import android.view.View;
import java.util.Arrays;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f709a = 2;

    /* renamed from: b, reason: collision with root package name */
    public int f710b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f711c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f712d;

    /* renamed from: e, reason: collision with root package name */
    public int f713e;

    /* renamed from: f, reason: collision with root package name */
    public Object f714f;

    public S(int i9) {
        this.f710b = i9;
        byte[] bArr = new byte[131];
        this.f714f = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i9, int i10) {
        if (this.f711c) {
            int i11 = i10 - i9;
            byte[] bArr2 = (byte[]) this.f714f;
            int length = bArr2.length;
            int i12 = this.f713e;
            if (length < i12 + i11) {
                this.f714f = Arrays.copyOf(bArr2, (i12 + i11) * 2);
            }
            System.arraycopy(bArr, i9, (byte[]) this.f714f, this.f713e, i11);
            this.f713e += i11;
        }
    }

    public void b() {
        this.f713e = this.f711c ? ((AbstractC0161w) this.f714f).g() : ((AbstractC0161w) this.f714f).k();
    }

    public void c(View view, int i9) {
        if (this.f711c) {
            int b9 = ((AbstractC0161w) this.f714f).b(view);
            AbstractC0161w abstractC0161w = (AbstractC0161w) this.f714f;
            this.f713e = (Integer.MIN_VALUE == abstractC0161w.f4689a ? 0 : abstractC0161w.l() - abstractC0161w.f4689a) + b9;
        } else {
            this.f713e = ((AbstractC0161w) this.f714f).e(view);
        }
        this.f710b = i9;
    }

    public void d(View view, int i9) {
        AbstractC0161w abstractC0161w = (AbstractC0161w) this.f714f;
        int l = Integer.MIN_VALUE == abstractC0161w.f4689a ? 0 : abstractC0161w.l() - abstractC0161w.f4689a;
        if (l >= 0) {
            c(view, i9);
            return;
        }
        this.f710b = i9;
        if (!this.f711c) {
            int e9 = ((AbstractC0161w) this.f714f).e(view);
            int k2 = e9 - ((AbstractC0161w) this.f714f).k();
            this.f713e = e9;
            if (k2 > 0) {
                int g2 = (((AbstractC0161w) this.f714f).g() - Math.min(0, (((AbstractC0161w) this.f714f).g() - l) - ((AbstractC0161w) this.f714f).b(view))) - (((AbstractC0161w) this.f714f).c(view) + e9);
                if (g2 < 0) {
                    this.f713e -= Math.min(k2, -g2);
                    return;
                }
                return;
            }
            return;
        }
        int g9 = (((AbstractC0161w) this.f714f).g() - l) - ((AbstractC0161w) this.f714f).b(view);
        this.f713e = ((AbstractC0161w) this.f714f).g() - g9;
        if (g9 > 0) {
            int c3 = this.f713e - ((AbstractC0161w) this.f714f).c(view);
            int k8 = ((AbstractC0161w) this.f714f).k();
            int min = c3 - (Math.min(((AbstractC0161w) this.f714f).e(view) - k8, 0) + k8);
            if (min < 0) {
                this.f713e = Math.min(g9, -min) + this.f713e;
            }
        }
    }

    public boolean e(int i9) {
        if (!this.f711c) {
            return false;
        }
        this.f713e -= i9;
        this.f711c = false;
        this.f712d = true;
        return true;
    }

    public void f(int i9) {
        this.f711c |= i9 > 0;
        this.f710b += i9;
    }

    public void g() {
        switch (this.f709a) {
            case 1:
                this.f711c = false;
                this.f712d = false;
                break;
            default:
                this.f710b = -1;
                this.f713e = Integer.MIN_VALUE;
                this.f711c = false;
                this.f712d = false;
                break;
        }
    }

    public void h(int i9) {
        AbstractC1506a.i(!this.f711c);
        boolean z8 = i9 == this.f710b;
        this.f711c = z8;
        if (z8) {
            this.f713e = 3;
            this.f712d = false;
        }
    }

    public String toString() {
        switch (this.f709a) {
            case 2:
                return "AnchorInfo{mPosition=" + this.f710b + ", mCoordinate=" + this.f713e + ", mLayoutFromEnd=" + this.f711c + ", mValid=" + this.f712d + '}';
            default:
                return super.toString();
        }
    }

    public S(n0 n0Var) {
        this.f714f = n0Var;
    }

    public S() {
        g();
    }
}
