package p317u;

import android.os.Handler;
import android.widget.TextView;
import androidx.lifecycle.A;

/* JADX INFO: compiled from: FingerprintDialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class z implements A<CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f36473a;

    public z(w wVar) {
        this.f36473a = wVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        w wVar = this.f36473a;
        Handler handler = wVar.f36463q;
        w.a aVar = wVar.f36464r;
        handler.removeCallbacks(aVar);
        TextView textView = wVar.f36469w;
        if (textView != null) {
            textView.setText(charSequence2);
        }
        wVar.f36463q.postDelayed(aVar, 2000L);
    }
}
