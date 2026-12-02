package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private static final ViewGroup.MarginLayoutParams f4878b;

    /* renamed from: a, reason: collision with root package name */
    private LinearLayoutManager f4879a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.viewpager2.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0064a implements Comparator {
        C0064a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f4878b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(LinearLayoutManager linearLayoutManager) {
        this.f4879a = linearLayoutManager;
    }

    private boolean a() {
        boolean z6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int top;
        int i6;
        int bottom;
        int i7;
        int J = this.f4879a.J();
        if (J == 0) {
            return true;
        }
        if (this.f4879a.p2() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, J, 2);
        for (int i8 = 0; i8 < J; i8++) {
            View I = this.f4879a.I(i8);
            if (I != null) {
                ViewGroup.LayoutParams layoutParams = I.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = f4878b;
                }
                int[] iArr2 = iArr[i8];
                if (z6) {
                    top = I.getLeft();
                    i6 = marginLayoutParams.leftMargin;
                } else {
                    top = I.getTop();
                    i6 = marginLayoutParams.topMargin;
                }
                iArr2[0] = top - i6;
                int[] iArr3 = iArr[i8];
                if (z6) {
                    bottom = I.getRight();
                    i7 = marginLayoutParams.rightMargin;
                } else {
                    bottom = I.getBottom();
                    i7 = marginLayoutParams.bottomMargin;
                }
                iArr3[1] = bottom + i7;
            } else {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
        }
        Arrays.sort(iArr, new C0064a());
        for (int i9 = 1; i9 < J; i9++) {
            if (iArr[i9 - 1][1] != iArr[i9][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i10 = iArr4[1];
        int i11 = iArr4[0];
        int i12 = i10 - i11;
        if (i11 <= 0 && iArr[J - 1][1] >= i12) {
            return true;
        }
        return false;
    }

    private boolean b() {
        int J = this.f4879a.J();
        for (int i6 = 0; i6 < J; i6++) {
            if (c(this.f4879a.I(i6))) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (c(viewGroup.getChildAt(i6))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        if ((!a() || this.f4879a.J() <= 1) && b()) {
            return true;
        }
        return false;
    }
}
