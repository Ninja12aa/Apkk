package t;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16099a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16100b;

    public u(v vVar) {
        this.f16100b = new WeakReference(vVar);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f16099a) {
            case 0:
                WeakReference weakReference = (WeakReference) this.f16100b;
                if (weakReference.get() != null) {
                    ((v) weakReference.get()).g(true);
                    break;
                }
                break;
            default:
                ((C) this.f16100b).f16076C0.g(true);
                break;
        }
    }

    public u(C c3) {
        this.f16100b = c3;
    }
}
