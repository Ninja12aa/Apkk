package q;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import k.C0892b;
import k.DialogInterfaceC0895e;

/* loaded from: classes.dex */
public final class I implements N, DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public DialogInterfaceC0895e f15155a;

    /* renamed from: b, reason: collision with root package name */
    public J f15156b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f15157c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O f15158d;

    public I(O o8) {
        this.f15158d = o8;
    }

    @Override // q.N
    public final int a() {
        return 0;
    }

    @Override // q.N
    public final boolean b() {
        DialogInterfaceC0895e dialogInterfaceC0895e = this.f15155a;
        if (dialogInterfaceC0895e != null) {
            return dialogInterfaceC0895e.isShowing();
        }
        return false;
    }

    @Override // q.N
    public final void dismiss() {
        DialogInterfaceC0895e dialogInterfaceC0895e = this.f15155a;
        if (dialogInterfaceC0895e != null) {
            dialogInterfaceC0895e.dismiss();
            this.f15155a = null;
        }
    }

    @Override // q.N
    public final Drawable e() {
        return null;
    }

    @Override // q.N
    public final void g(CharSequence charSequence) {
        this.f15157c = charSequence;
    }

    @Override // q.N
    public final void h(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // q.N
    public final void i(int i9) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // q.N
    public final void j(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // q.N
    public final void k(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // q.N
    public final void l(int i9, int i10) {
        if (this.f15156b == null) {
            return;
        }
        O o8 = this.f15158d;
        L0.w wVar = new L0.w(o8.getPopupContext());
        CharSequence charSequence = this.f15157c;
        C0892b c0892b = (C0892b) wVar.f4274b;
        if (charSequence != null) {
            c0892b.f13522d = charSequence;
        }
        J j9 = this.f15156b;
        int selectedItemPosition = o8.getSelectedItemPosition();
        c0892b.m = j9;
        c0892b.f13530n = this;
        c0892b.f13533q = selectedItemPosition;
        c0892b.f13532p = true;
        DialogInterfaceC0895e e9 = wVar.e();
        this.f15155a = e9;
        AlertController$RecycleListView alertController$RecycleListView = e9.f13564f.f13545f;
        alertController$RecycleListView.setTextDirection(i9);
        alertController$RecycleListView.setTextAlignment(i10);
        this.f15155a.show();
    }

    @Override // q.N
    public final int m() {
        return 0;
    }

    @Override // q.N
    public final CharSequence n() {
        return this.f15157c;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        O o8 = this.f15158d;
        o8.setSelection(i9);
        if (o8.getOnItemClickListener() != null) {
            o8.performItemClick(null, i9, this.f15156b.getItemId(i9));
        }
        dismiss();
    }

    @Override // q.N
    public final void p(ListAdapter listAdapter) {
        this.f15156b = (J) listAdapter;
    }
}
