package F6;

import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: CustomEndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends q {
    public g(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
    }

    @Override // F6.q
    public final void r() {
        com.google.android.material.textfield.a aVar = this.f2047b;
        aVar.f20410o = null;
        CheckableImageButton checkableImageButton = aVar.f20402g;
        checkableImageButton.setOnLongClickListener(null);
        r.d(checkableImageButton, null);
    }
}
