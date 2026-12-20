package L0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LayoutInflater f4532k;

    @Deprecated
    public c(Context context, int i10, Cursor cursor) {
        super(context, cursor);
        this.f4531j = i10;
        this.f4530i = i10;
        this.f4532k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i10, Cursor cursor, int i11) {
        super(context, cursor, i11);
        this.f4531j = i10;
        this.f4530i = i10;
        this.f4532k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f4531j = i10;
        this.f4530i = i10;
        this.f4532k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // L0.a
    public final View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f4532k.inflate(this.f4531j, viewGroup, false);
    }

    @Override // L0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f4532k.inflate(this.f4530i, viewGroup, false);
    }
}
