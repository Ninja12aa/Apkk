package p041c9;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p235od.b;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lc9/p;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f16556a = new p();

    private p() {
    }

    public static int a(int i10) {
        return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
    }

    @NotNull
    public static int[] b(@NotNull Activity activity) {
        DisplayCutout displayCutout;
        int iD;
        DisplayCutout cutout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsets = decorView.getRootWindowInsets();
        int iD2 = 0;
        p pVar = f16556a;
        if (windowInsets == null) {
            n.f16554a.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            View viewFindViewById = activity.getWindow().findViewById(R.id.content);
            int top = rect.top - viewFindViewById.getTop();
            pVar.getClass();
            int iD3 = d(top);
            int iD4 = d(viewFindViewById.getBottom() - rect.bottom);
            if (i10 != 29 || (cutout = activity.getWindowManager().getDefaultDisplay().getCutout()) == null) {
                iD = 0;
            } else {
                iD2 = d(cutout.getSafeInsetRight());
                iD = d(cutout.getSafeInsetLeft());
            }
            return new int[]{iD3, iD4, iD2, iD};
        }
        n nVar = n.f16554a;
        int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
        int i11 = activity.getWindow().getAttributes().flags;
        nVar.getClass();
        if ((i11 & 1024) != 0) {
            windowSystemUiVisibility |= 4;
        }
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        if (i10 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            int i12 = insets.top;
            pVar.getClass();
            return new int[]{d(i12), d(insets.bottom), d(insets.right), d(insets.left)};
        }
        int[] pxInsets = {windowInsets.getStableInsetTop(), windowInsets.getStableInsetBottom(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetLeft()};
        boolean z10 = (windowSystemUiVisibility & 4) != 0;
        boolean z11 = (windowSystemUiVisibility & 2) != 0;
        Intrinsics.checkNotNullParameter(pxInsets, "pxInsets");
        int[] iArrCopyOf = Arrays.copyOf(pxInsets, 4);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        if (z10) {
            iArrCopyOf[0] = 0;
        }
        if (z11) {
            int i13 = iArrCopyOf[3];
            int i14 = iArrCopyOf[2];
            boolean z12 = i13 > i14;
            boolean z13 = i14 > i13;
            iArrCopyOf[1] = 0;
            if (z12) {
                iArrCopyOf[3] = 0;
            }
            if (z13) {
                iArrCopyOf[2] = 0;
            }
        }
        if (i10 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            iArrCopyOf[0] = Math.max(iArrCopyOf[0], displayCutout.getSafeInsetTop());
            iArrCopyOf[1] = Math.max(iArrCopyOf[1], displayCutout.getSafeInsetBottom());
            iArrCopyOf[2] = Math.max(iArrCopyOf[2], displayCutout.getSafeInsetRight());
            iArrCopyOf[3] = Math.max(iArrCopyOf[3], displayCutout.getSafeInsetLeft());
        }
        int length = iArrCopyOf.length;
        int[] iArr = new int[length];
        while (iD2 < length) {
            int i15 = iArrCopyOf[iD2];
            pVar.getClass();
            iArr[iD2] = d(i15);
            iD2++;
        }
        return iArr;
    }

    public static int c(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
        return rootWindowInsets == null ? decorView.getHeight() : (decorView.getHeight() - rootWindowInsets.getStableInsetBottom()) - rootWindowInsets.getStableInsetTop();
    }

    public static int d(int i10) {
        return b.a(i10 / Resources.getSystem().getDisplayMetrics().density);
    }
}
