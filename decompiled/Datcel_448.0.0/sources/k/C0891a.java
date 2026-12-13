package k;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891a implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0894d f13517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0892b f13518b;

    public C0891a(C0892b c0892b, C0894d c0894d) {
        this.f13518b = c0892b;
        this.f13517a = c0894d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        C0892b c0892b = this.f13518b;
        DialogInterface.OnClickListener onClickListener = c0892b.f13530n;
        C0894d c0894d = this.f13517a;
        onClickListener.onClick(c0894d.f13541b, i9);
        if (c0892b.f13532p) {
            return;
        }
        c0894d.f13541b.dismiss();
    }
}
