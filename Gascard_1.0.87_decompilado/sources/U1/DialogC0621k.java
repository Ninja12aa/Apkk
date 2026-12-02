package U1;

import android.app.Dialog;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0621k extends Dialog {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C0622l f4356H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC0621k(C0622l c0622l, B0.H h6) {
        super(h6, R.style.com_facebook_auth_dialog);
        this.f4356H = c0622l;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f4356H.getClass();
        super.onBackPressed();
    }
}
