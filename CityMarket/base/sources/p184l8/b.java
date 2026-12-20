package p184l8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.citymarket.nuevaapp.R;
import com.google.maps.android.ui.RotationLayout;

/* JADX INFO: compiled from: IconGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f33104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RotationLayout f33105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f33106d;

    public b(Context context) {
        this.f33103a = context;
        a aVar = new a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.amu_text_bubble, (ViewGroup) null);
        this.f33104b = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.f33105c = rotationLayout;
        this.f33106d = (TextView) rotationLayout.findViewById(R.id.amu_text);
        aVar.f33102c = -1;
        b(aVar);
        TextView textView = this.f33106d;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_Bubble_TextAppearance_Dark);
        }
    }

    public final Bitmap a(String str) {
        TextView textView = this.f33106d;
        if (textView != null) {
            textView.setText(str);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = this.f33104b;
        viewGroup.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = viewGroup.getMeasuredWidth();
        int measuredHeight = viewGroup.getMeasuredHeight();
        viewGroup.layout(0, 0, measuredWidth, measuredHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(0);
        viewGroup.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final void b(Drawable drawable) {
        ViewGroup viewGroup = this.f33104b;
        viewGroup.setBackgroundDrawable(drawable);
        if (drawable == null) {
            viewGroup.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }
}
