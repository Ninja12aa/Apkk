package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import n.G;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: S, reason: collision with root package name */
    public TypedValue f5414S;

    /* renamed from: T, reason: collision with root package name */
    public TypedValue f5415T;

    /* renamed from: U, reason: collision with root package name */
    public TypedValue f5416U;

    /* renamed from: V, reason: collision with root package name */
    public TypedValue f5417V;

    /* renamed from: W, reason: collision with root package name */
    public TypedValue f5418W;

    /* renamed from: a0, reason: collision with root package name */
    public TypedValue f5419a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Rect f5420b0;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5420b0 = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f5418W == null) {
            this.f5418W = new TypedValue();
        }
        return this.f5418W;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f5419a0 == null) {
            this.f5419a0 = new TypedValue();
        }
        return this.f5419a0;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f5416U == null) {
            this.f5416U = new TypedValue();
        }
        return this.f5416U;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f5417V == null) {
            this.f5417V = new TypedValue();
        }
        return this.f5417V;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f5414S == null) {
            this.f5414S = new TypedValue();
        }
        return this.f5414S;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f5415T == null) {
            this.f5415T = new TypedValue();
        }
        return this.f5415T;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(G g2) {
    }
}
