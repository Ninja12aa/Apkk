package N1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: N1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160v extends AbstractC0161w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0160v(I i9, int i10) {
        super(i9);
        this.f4688d = i10;
    }

    @Override // N1.AbstractC0161w
    public final int b(View view) {
        switch (this.f4688d) {
            case 0:
                J j9 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                return view.getRight() + ((J) view.getLayoutParams()).f4447b.right + ((ViewGroup.MarginLayoutParams) j9).rightMargin;
            default:
                J j10 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                return view.getBottom() + ((J) view.getLayoutParams()).f4447b.bottom + ((ViewGroup.MarginLayoutParams) j10).bottomMargin;
        }
    }

    @Override // N1.AbstractC0161w
    public final int c(View view) {
        switch (this.f4688d) {
            case 0:
                J j9 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                Rect rect = ((J) view.getLayoutParams()).f4447b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) j9).leftMargin + ((ViewGroup.MarginLayoutParams) j9).rightMargin;
            default:
                J j10 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                Rect rect2 = ((J) view.getLayoutParams()).f4447b;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) j10).topMargin + ((ViewGroup.MarginLayoutParams) j10).bottomMargin;
        }
    }

    @Override // N1.AbstractC0161w
    public final int d(View view) {
        switch (this.f4688d) {
            case 0:
                J j9 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                Rect rect = ((J) view.getLayoutParams()).f4447b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) j9).topMargin + ((ViewGroup.MarginLayoutParams) j9).bottomMargin;
            default:
                J j10 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                Rect rect2 = ((J) view.getLayoutParams()).f4447b;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) j10).leftMargin + ((ViewGroup.MarginLayoutParams) j10).rightMargin;
        }
    }

    @Override // N1.AbstractC0161w
    public final int e(View view) {
        switch (this.f4688d) {
            case 0:
                J j9 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                return (view.getLeft() - ((J) view.getLayoutParams()).f4447b.left) - ((ViewGroup.MarginLayoutParams) j9).leftMargin;
            default:
                J j10 = (J) view.getLayoutParams();
                ((I) this.f4690b).getClass();
                return (view.getTop() - ((J) view.getLayoutParams()).f4447b.top) - ((ViewGroup.MarginLayoutParams) j10).topMargin;
        }
    }

    @Override // N1.AbstractC0161w
    public final int f() {
        switch (this.f4688d) {
            case 0:
                return ((I) this.f4690b).f4444n;
            default:
                return ((I) this.f4690b).f4445o;
        }
    }

    @Override // N1.AbstractC0161w
    public final int g() {
        switch (this.f4688d) {
            case 0:
                I i9 = (I) this.f4690b;
                return i9.f4444n - i9.D();
            default:
                I i10 = (I) this.f4690b;
                return i10.f4445o - i10.B();
        }
    }

    @Override // N1.AbstractC0161w
    public final int h() {
        switch (this.f4688d) {
            case 0:
                return ((I) this.f4690b).D();
            default:
                return ((I) this.f4690b).B();
        }
    }

    @Override // N1.AbstractC0161w
    public final int i() {
        switch (this.f4688d) {
            case 0:
                return ((I) this.f4690b).l;
            default:
                return ((I) this.f4690b).m;
        }
    }

    @Override // N1.AbstractC0161w
    public final int j() {
        switch (this.f4688d) {
            case 0:
                return ((I) this.f4690b).m;
            default:
                return ((I) this.f4690b).l;
        }
    }

    @Override // N1.AbstractC0161w
    public final int k() {
        switch (this.f4688d) {
            case 0:
                return ((I) this.f4690b).C();
            default:
                return ((I) this.f4690b).E();
        }
    }

    @Override // N1.AbstractC0161w
    public final int l() {
        switch (this.f4688d) {
            case 0:
                I i9 = (I) this.f4690b;
                return (i9.f4444n - i9.C()) - i9.D();
            default:
                I i10 = (I) this.f4690b;
                return (i10.f4445o - i10.E()) - i10.B();
        }
    }

    @Override // N1.AbstractC0161w
    public final int m(View view) {
        switch (this.f4688d) {
            case 0:
                I i9 = (I) this.f4690b;
                Rect rect = (Rect) this.f4691c;
                i9.I(view, rect);
                return rect.right;
            default:
                I i10 = (I) this.f4690b;
                Rect rect2 = (Rect) this.f4691c;
                i10.I(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // N1.AbstractC0161w
    public final int n(View view) {
        switch (this.f4688d) {
            case 0:
                I i9 = (I) this.f4690b;
                Rect rect = (Rect) this.f4691c;
                i9.I(view, rect);
                return rect.left;
            default:
                I i10 = (I) this.f4690b;
                Rect rect2 = (Rect) this.f4691c;
                i10.I(view, rect2);
                return rect2.top;
        }
    }

    @Override // N1.AbstractC0161w
    public final void o(int i9) {
        switch (this.f4688d) {
            case 0:
                ((I) this.f4690b).M(i9);
                break;
            default:
                ((I) this.f4690b).N(i9);
                break;
        }
    }
}
