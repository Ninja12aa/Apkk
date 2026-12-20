package p317u;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.widget.TextView;
import androidx.lifecycle.A;
import com.citymarket.nuevaapp.R;
import p270r0.a;

/* JADX INFO: compiled from: FingerprintDialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements A<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f36472a;

    public y(w wVar) {
        this.f36472a = wVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(Integer num) {
        Integer num2 = num;
        w wVar = this.f36472a;
        Handler handler = wVar.f36463q;
        w.a aVar = wVar.f36464r;
        handler.removeCallbacks(aVar);
        int iIntValue = num2.intValue();
        if (wVar.f36468v != null) {
            int i10 = wVar.f36465s.f36454w;
            Context context = wVar.getContext();
            Drawable drawableB = null;
            if (context == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i11 = R.drawable.fingerprint_dialog_fp_icon;
                if (i10 == 0 && iIntValue == 1) {
                    drawableB = a.C0448a.b(context, i11);
                } else {
                    if (i10 == 1 && iIntValue == 2) {
                        i11 = 2131230885;
                    } else if ((i10 == 2 && iIntValue == 1) || (i10 == 1 && iIntValue == 3)) {
                    }
                    drawableB = a.C0448a.b(context, i11);
                }
            }
            if (drawableB != null) {
                wVar.f36468v.setImageDrawable(drawableB);
                if ((i10 != 0 || iIntValue != 1) && ((i10 == 1 && iIntValue == 2) || (i10 == 2 && iIntValue == 1))) {
                    w.b.a(drawableB);
                }
                wVar.f36465s.f36454w = iIntValue;
            }
        }
        int iIntValue2 = num2.intValue();
        TextView textView = wVar.f36469w;
        if (textView != null) {
            textView.setTextColor(iIntValue2 == 2 ? wVar.f36466t : wVar.f36467u);
        }
        wVar.f36463q.postDelayed(aVar, 2000L);
    }
}
