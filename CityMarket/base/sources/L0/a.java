package L0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p253q.X;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, L0.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f4521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f4522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0056a f4524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f4525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L0.b f4526h;

    /* JADX INFO: renamed from: L0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    public class C0056a extends ContentObserver {
        public C0056a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.f4520b || (cursor = aVar.f4521c) == null || cursor.isClosed()) {
                return;
            }
            aVar.f4519a = aVar.f4521c.requery();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            a aVar = a.this;
            aVar.f4519a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            a aVar = a.this;
            aVar.f4519a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public a(Context context, Cursor cursor) {
        f(context, cursor, 1);
    }

    public a(Context context, Cursor cursor, int i10) {
        f(context, cursor, i10);
    }

    public a(Context context, Cursor cursor, boolean z10) {
        f(context, cursor, z10 ? 1 : 2);
    }

    @Override // L0.b.a
    public void a(Cursor cursor) {
        Cursor cursor2 = this.f4521c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0056a c0056a = this.f4524f;
                if (c0056a != null) {
                    cursor2.unregisterContentObserver(c0056a);
                }
                b bVar = this.f4525g;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f4521c = cursor;
            if (cursor != null) {
                C0056a c0056a2 = this.f4524f;
                if (c0056a2 != null) {
                    cursor.registerContentObserver(c0056a2);
                }
                b bVar2 = this.f4525g;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f4523e = cursor.getColumnIndexOrThrow("_id");
                this.f4519a = true;
                notifyDataSetChanged();
            } else {
                this.f4523e = -1;
                this.f4519a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    @Override // L0.b.a
    public String c(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // L0.b.a
    public Cursor d(CharSequence charSequence) {
        return this.f4521c;
    }

    public abstract void e(View view, Cursor cursor);

    public final void f(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f4520b = true;
        } else {
            this.f4520b = false;
        }
        boolean z10 = cursor != null;
        this.f4521c = cursor;
        this.f4519a = z10;
        this.f4522d = context;
        this.f4523e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f4524f = new C0056a();
            this.f4525g = new b();
        } else {
            this.f4524f = null;
            this.f4525g = null;
        }
        if (z10) {
            C0056a c0056a = this.f4524f;
            if (c0056a != null) {
                cursor.registerContentObserver(c0056a);
            }
            b bVar = this.f4525g;
            if (bVar != null) {
                cursor.registerDataSetObserver(bVar);
            }
        }
    }

    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return h(context, cursor, viewGroup);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f4519a || (cursor = this.f4521c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f4519a) {
            return null;
        }
        this.f4521c.moveToPosition(i10);
        if (view == null) {
            view = g(this.f4522d, this.f4521c, viewGroup);
        }
        e(view, this.f4521c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f4526h == null) {
            this.f4526h = new L0.b(this);
        }
        return this.f4526h;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        Cursor cursor;
        if (!this.f4519a || (cursor = this.f4521c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f4521c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        Cursor cursor;
        if (this.f4519a && (cursor = this.f4521c) != null && cursor.moveToPosition(i10)) {
            return this.f4521c.getLong(this.f4523e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f4519a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f4521c.moveToPosition(i10)) {
            throw new IllegalStateException(Dc.a.k(i10, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = h(this.f4522d, this.f4521c, viewGroup);
        }
        e(view, this.f4521c);
        return view;
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return !(this instanceof X);
    }
}
