package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b extends a {

    /* renamed from: l, reason: collision with root package name */
    private int f3133l;

    /* renamed from: m, reason: collision with root package name */
    private int f3134m;

    /* renamed from: n, reason: collision with root package name */
    private LayoutInflater f3135n;

    public b(Context context, int i6, Cursor cursor, boolean z6) {
        super(context, cursor, z6);
        this.f3134m = i6;
        this.f3133l = i6;
        this.f3135n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3135n.inflate(this.f3134m, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3135n.inflate(this.f3133l, viewGroup, false);
    }
}
