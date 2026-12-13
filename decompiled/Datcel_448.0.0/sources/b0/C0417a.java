package b0;

import D0.n;
import U.L;
import V.g;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;

/* renamed from: b0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0417a extends n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0418b f9303c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0417a(AbstractC0418b abstractC0418b) {
        super(19);
        this.f9303c = abstractC0418b;
    }

    @Override // D0.n
    public final g q(int i9) {
        return new g(AccessibilityNodeInfo.obtain(this.f9303c.n(i9).f6901a));
    }

    @Override // D0.n
    public final g s(int i9) {
        AbstractC0418b abstractC0418b = this.f9303c;
        int i10 = i9 == 2 ? abstractC0418b.f9314k : abstractC0418b.l;
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        return q(i10);
    }

    @Override // D0.n
    public final boolean u(int i9, int i10, Bundle bundle) {
        int i11;
        AbstractC0418b abstractC0418b = this.f9303c;
        Chip chip = abstractC0418b.f9312i;
        if (i9 == -1) {
            WeakHashMap weakHashMap = L.f6624a;
            return chip.performAccessibilityAction(i10, bundle);
        }
        if (i10 == 1) {
            return abstractC0418b.p(i9);
        }
        if (i10 == 2) {
            return abstractC0418b.j(i9);
        }
        boolean z8 = false;
        if (i10 == 64) {
            AccessibilityManager accessibilityManager = abstractC0418b.f9311h;
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i11 = abstractC0418b.f9314k) == i9) {
                return false;
            }
            if (i11 != Integer.MIN_VALUE) {
                abstractC0418b.f9314k = Integer.MIN_VALUE;
                abstractC0418b.f9312i.invalidate();
                abstractC0418b.q(i11, 65536);
            }
            abstractC0418b.f9314k = i9;
            chip.invalidate();
            abstractC0418b.q(i9, 32768);
            return true;
        }
        if (i10 == 128) {
            if (abstractC0418b.f9314k != i9) {
                return false;
            }
            abstractC0418b.f9314k = Integer.MIN_VALUE;
            chip.invalidate();
            abstractC0418b.q(i9, 65536);
            return true;
        }
        X3.d dVar = (X3.d) abstractC0418b;
        if (i10 == 16) {
            Chip chip2 = dVar.f7416q;
            if (i9 == 0) {
                return chip2.performClick();
            }
            if (i9 == 1) {
                chip2.playSoundEffect(0);
                View.OnClickListener onClickListener = chip2.f10355u;
                if (onClickListener != null) {
                    onClickListener.onClick(chip2);
                    z8 = true;
                }
                if (chip2.f10348F) {
                    chip2.f10347E.q(1, 1);
                }
            }
        }
        return z8;
    }
}
