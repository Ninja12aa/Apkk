package a0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: i, reason: collision with root package name */
    private int f347i;

    /* renamed from: j, reason: collision with root package name */
    private int f348j;

    /* renamed from: k, reason: collision with root package name */
    private LayoutInflater f349k;

    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f348j = i10;
        this.f347i = i10;
        this.f349k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // a0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f349k.inflate(this.f348j, viewGroup, false);
    }

    @Override // a0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f349k.inflate(this.f347i, viewGroup, false);
    }
}
