package L0;

import B0.AbstractC0050m;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0126m extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1845b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0126m(s sVar, int i6) {
        super(sVar);
        this.f1845b = i6;
    }

    @Override // B0.AbstractC0050m
    public final int e(View view) {
        int right;
        int i6;
        switch (this.f1845b) {
            case 0:
                t tVar = (t) view.getLayoutParams();
                ((s) this.f602a).getClass();
                right = view.getRight() + ((t) view.getLayoutParams()).f1857a.right;
                i6 = ((ViewGroup.MarginLayoutParams) tVar).rightMargin;
                break;
            default:
                t tVar2 = (t) view.getLayoutParams();
                ((s) this.f602a).getClass();
                right = view.getBottom() + ((t) view.getLayoutParams()).f1857a.bottom;
                i6 = ((ViewGroup.MarginLayoutParams) tVar2).bottomMargin;
                break;
        }
        return right + i6;
    }

    @Override // B0.AbstractC0050m
    public final int f(View view) {
        int left;
        int i6;
        switch (this.f1845b) {
            case 0:
                t tVar = (t) view.getLayoutParams();
                ((s) this.f602a).getClass();
                left = view.getLeft() - ((t) view.getLayoutParams()).f1857a.left;
                i6 = ((ViewGroup.MarginLayoutParams) tVar).leftMargin;
                break;
            default:
                t tVar2 = (t) view.getLayoutParams();
                ((s) this.f602a).getClass();
                left = view.getTop() - ((t) view.getLayoutParams()).f1857a.top;
                i6 = ((ViewGroup.MarginLayoutParams) tVar2).topMargin;
                break;
        }
        return left - i6;
    }

    @Override // B0.AbstractC0050m
    public final int g() {
        int i6;
        int t6;
        switch (this.f1845b) {
            case 0:
                s sVar = (s) this.f602a;
                i6 = sVar.f1855f;
                t6 = sVar.t();
                break;
            default:
                s sVar2 = (s) this.f602a;
                i6 = sVar2.f1856g;
                t6 = sVar2.r();
                break;
        }
        return i6 - t6;
    }

    @Override // B0.AbstractC0050m
    public final int h() {
        switch (this.f1845b) {
            case 0:
                return ((s) this.f602a).s();
            default:
                return ((s) this.f602a).u();
        }
    }

    @Override // B0.AbstractC0050m
    public final int i() {
        int s6;
        int t6;
        switch (this.f1845b) {
            case 0:
                s sVar = (s) this.f602a;
                s6 = sVar.f1855f - sVar.s();
                t6 = sVar.t();
                break;
            default:
                s sVar2 = (s) this.f602a;
                s6 = sVar2.f1856g - sVar2.u();
                t6 = sVar2.r();
                break;
        }
        return s6 - t6;
    }
}
