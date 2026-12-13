package l4;

import U.L;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class t extends ArrayAdapter {

    /* renamed from: a, reason: collision with root package name */
    public ColorStateList f14135a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f14136b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f14137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Context context, int i9, String[] strArr) {
        super(context, i9, strArr);
        this.f14137c = uVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        u uVar = this.f14137c;
        ColorStateList colorStateList2 = uVar.f14145y;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f14136b = colorStateList;
        if (uVar.f14144x != 0 && uVar.f14145y != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{L.a.b(uVar.f14145y.getColorForState(iArr3, 0), uVar.f14144x), L.a.b(uVar.f14145y.getColorForState(iArr2, 0), uVar.f14144x), uVar.f14144x});
        }
        this.f14135a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i9, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            u uVar = this.f14137c;
            Drawable drawable = null;
            if (uVar.getText().toString().contentEquals(textView.getText()) && uVar.f14144x != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(uVar.f14144x);
                if (this.f14136b != null) {
                    colorDrawable.setTintList(this.f14135a);
                    drawable = new RippleDrawable(this.f14136b, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = L.f6624a;
            textView.setBackground(drawable);
        }
        return view2;
    }
}
