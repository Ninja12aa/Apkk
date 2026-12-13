package T3;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import t.o;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6508a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6509b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6510c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6511d;

    public a(TextView textView, Typeface typeface, int i9) {
        this.f6510c = textView;
        this.f6511d = typeface;
        this.f6509b = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6508a) {
            case 0:
                ((BottomSheetBehavior) this.f6511d).E((View) this.f6510c, this.f6509b, false);
                break;
            case 1:
                ((TextView) this.f6510c).setTypeface((Typeface) this.f6511d, this.f6509b);
                break;
            default:
                ((o) this.f6511d).f0(this.f6509b, (CharSequence) this.f6510c);
                break;
        }
    }

    public a(o oVar, int i9, CharSequence charSequence) {
        this.f6511d = oVar;
        this.f6509b = i9;
        this.f6510c = charSequence;
    }

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i9) {
        this.f6511d = bottomSheetBehavior;
        this.f6510c = view;
        this.f6509b = i9;
    }
}
