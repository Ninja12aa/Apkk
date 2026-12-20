package y3;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import androidx.appcompat.app.c;

/* loaded from: classes.dex */
public class l1 implements u3.t {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36291a;

    public l1(Context context) {
        this.f36291a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Context context, CharSequence charSequence) {
        Toast.makeText(context, charSequence, 1).show();
    }

    @Override // u3.t
    public void a(Context context, int i10) {
        c(context, this.f36291a.getResources().getString(i10));
    }

    @Override // u3.t
    public void b(Context context, String str) {
        new c.a(context).setTitle(i2.w.f29177i0).setMessage(str).setPositiveButton(i2.w.f29173g0, (DialogInterface.OnClickListener) null).show();
    }

    @Override // u3.t
    public void c(final Context context, final CharSequence charSequence) {
        if (u3.g0.f34473r.i(charSequence)) {
            u3.g0.f34458c.h(new Runnable() { // from class: y3.k1
                @Override // java.lang.Runnable
                public final void run() {
                    l1.f(context, charSequence);
                }
            });
        }
    }

    @Override // u3.t
    public void d(CharSequence charSequence) {
        c(this.f36291a, charSequence);
    }
}
