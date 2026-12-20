package p253q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import p334v0.a;

/* JADX INFO: renamed from: q.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3163h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckedTextView f34773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f34774b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f34775c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34776d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34777e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34778f;

    public C3163h(@NonNull CheckedTextView checkedTextView) {
        this.f34773a = checkedTextView;
    }

    public final void a() {
        CheckedTextView checkedTextView = this.f34773a;
        Drawable checkMarkDrawable = checkedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f34776d || this.f34777e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f34776d) {
                    a.C0478a.h(drawableMutate, this.f34774b);
                }
                if (this.f34777e) {
                    a.C0478a.i(drawableMutate, this.f34775c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(checkedTextView.getDrawableState());
                }
                checkedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
