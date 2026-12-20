package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;

/* JADX INFO: compiled from: AlertController.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends CursorAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f11007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f11008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f11009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AlertController.b bVar, Context context, Cursor cursor, boolean z10, AlertController.RecycleListView recycleListView, AlertController alertController) {
        super(context, cursor, z10);
        this.f11009e = bVar;
        this.f11007c = recycleListView;
        this.f11008d = alertController;
        Cursor cursor2 = getCursor();
        this.f11005a = cursor2.getColumnIndexOrThrow(bVar.f10973K);
        this.f11006b = cursor2.getColumnIndexOrThrow(bVar.f10974L);
    }

    @Override // android.widget.CursorAdapter
    public final void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f11005a));
        this.f11007c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f11006b) == 1);
    }

    @Override // android.widget.CursorAdapter
    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f11009e.f10977b.inflate(this.f11008d.f10928L, viewGroup, false);
    }
}
