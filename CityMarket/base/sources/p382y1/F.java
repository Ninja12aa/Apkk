package p382y1;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes.dex */
public class F extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f37669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f37670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f37671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f37672d;

    public F(G g10, ViewGroup viewGroup, View view, View view2) {
        this.f37672d = g10;
        this.f37669a = viewGroup;
        this.f37670b = view;
        this.f37671c = view2;
    }

    @Override // p382y1.q, y1.n.d
    public final void a() {
        new w(this.f37669a).f37789a.remove(this.f37670b);
    }

    @Override // p382y1.q, y1.n.d
    public final void c(@NonNull n nVar) {
        this.f37671c.setTag(R.id.save_overlay_view, null);
        new w(this.f37669a).f37789a.remove(this.f37670b);
        nVar.w(this);
    }

    @Override // p382y1.q, y1.n.d
    public final void d() {
        View view = this.f37670b;
        if (view.getParent() == null) {
            new w(this.f37669a).f37789a.add(view);
        } else {
            this.f37672d.cancel();
        }
    }
}
