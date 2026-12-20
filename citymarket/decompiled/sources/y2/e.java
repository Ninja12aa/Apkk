package y2;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import y2.e;

/* loaded from: classes.dex */
public class e extends RecyclerView.g {

    /* renamed from: a, reason: collision with root package name */
    private final LayoutInflater f36236a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f36237b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private b f36238c;

    static class a extends RecyclerView.d0 {

        /* renamed from: a, reason: collision with root package name */
        TextView f36239a;

        public a(View view, final b bVar) {
            super(view);
            this.f36239a = (TextView) view;
            if (bVar != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: y2.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        e.a.this.c(bVar, view2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(b bVar, View view) {
            bVar.a(getAdapterPosition());
        }
    }

    public interface b {
        void a(int i10);
    }

    public e(Context context) {
        this.f36236a = LayoutInflater.from(context);
    }

    public void b(String str) {
        this.f36237b.add(str);
        notifyDataSetChanged();
    }

    public void c() {
        this.f36237b.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        aVar.f36239a.setText((CharSequence) this.f36237b.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(this.f36236a.inflate(R.layout.simple_list_item_1, viewGroup, false), this.f36238c);
    }

    public void f(b bVar) {
        this.f36238c = bVar;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f36237b.size();
    }
}
