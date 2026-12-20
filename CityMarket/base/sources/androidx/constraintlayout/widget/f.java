package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f14508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14509c;

    public f(Context context) {
        super(context);
        this.f14507a = -1;
        this.f14508b = null;
        this.f14509c = 4;
        a(null);
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14507a = -1;
        this.f14508b = null;
        this.f14509c = 4;
        a(attributeSet);
    }

    public f(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14507a = -1;
        this.f14508b = null;
        this.f14509c = 4;
        a(attributeSet);
    }

    public f(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f14507a = -1;
        this.f14508b = null;
        this.f14509c = 4;
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f14509c);
        this.f14507a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p176l0.d.f33016c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f14507a = typedArrayObtainStyledAttributes.getResourceId(index, this.f14507a);
                } else if (index == 1) {
                    this.f14509c = typedArrayObtainStyledAttributes.getInt(index, this.f14509c);
                }
            }
        }
    }

    public View getContent() {
        return this.f14508b;
    }

    public int getEmptyVisibility() {
        return this.f14509c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(C2606t1.f25309c, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f14507a == i10) {
            return;
        }
        View view = this.f14508b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f14508b.getLayoutParams()).f14344a0 = false;
            this.f14508b = null;
        }
        this.f14507a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f14509c = i10;
    }
}
