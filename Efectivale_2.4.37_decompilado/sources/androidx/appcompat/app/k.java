package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k extends androidx.fragment.app.k {
    @Override // androidx.fragment.app.k
    public void B(Dialog dialog, int i6) {
        if (dialog instanceof j) {
            j jVar = (j) dialog;
            if (i6 != 1 && i6 != 2) {
                if (i6 != 3) {
                    return;
                } else {
                    dialog.getWindow().addFlags(24);
                }
            }
            jVar.h(1);
            return;
        }
        super.B(dialog, i6);
    }

    @Override // androidx.fragment.app.k
    public Dialog u(Bundle bundle) {
        return new j(getContext(), t());
    }
}
