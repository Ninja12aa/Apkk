package l4;

import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes.dex */
public final class e extends o {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(n nVar, int i9) {
        super(nVar);
        this.f14051e = i9;
    }

    @Override // l4.o
    public void r() {
        switch (this.f14051e) {
            case 0:
                n nVar = this.f14098b;
                nVar.f14076B = null;
                CheckableImageButton checkableImageButton = nVar.f14090t;
                checkableImageButton.setOnLongClickListener(null);
                P7.i.v(checkableImageButton, null);
                break;
        }
    }
}
