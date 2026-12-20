package a0;

import a0.b;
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

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f336a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f337b;

    /* renamed from: c, reason: collision with root package name */
    protected Cursor f338c;

    /* renamed from: d, reason: collision with root package name */
    protected Context f339d;

    /* renamed from: e, reason: collision with root package name */
    protected int f340e;

    /* renamed from: f, reason: collision with root package name */
    protected C0002a f341f;

    /* renamed from: g, reason: collision with root package name */
    protected DataSetObserver f342g;

    /* renamed from: h, reason: collision with root package name */
    protected a0.b f343h;

    /* renamed from: a0.a$a, reason: collision with other inner class name */
    private class C0002a extends ContentObserver {
        C0002a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f336a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f336a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        f(context, cursor, z10 ? 1 : 2);
    }

    @Override // a0.b.a
    public void a(Cursor cursor) {
        Cursor j10 = j(cursor);
        if (j10 != null) {
            j10.close();
        }
    }

    @Override // a0.b.a
    public Cursor b() {
        return this.f338c;
    }

    @Override // a0.b.a
    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i10) {
        b bVar;
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f337b = true;
        } else {
            this.f337b = false;
        }
        boolean z10 = cursor != null;
        this.f338c = cursor;
        this.f336a = z10;
        this.f339d = context;
        this.f340e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f341f = new C0002a();
            bVar = new b();
        } else {
            bVar = null;
            this.f341f = null;
        }
        this.f342g = bVar;
        if (z10) {
            C0002a c0002a = this.f341f;
            if (c0002a != null) {
                cursor.registerContentObserver(c0002a);
            }
            DataSetObserver dataSetObserver = this.f342g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f336a || (cursor = this.f338c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f336a) {
            return null;
        }
        this.f338c.moveToPosition(i10);
        if (view == null) {
            view = g(this.f339d, this.f338c, viewGroup);
        }
        e(view, this.f339d, this.f338c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f343h == null) {
            this.f343h = new a0.b(this);
        }
        return this.f343h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f336a || (cursor = this.f338c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f338c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f336a && (cursor = this.f338c) != null && cursor.moveToPosition(i10)) {
            return this.f338c.getLong(this.f340e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f336a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f338c.moveToPosition(i10)) {
            if (view == null) {
                view = h(this.f339d, this.f338c, viewGroup);
            }
            e(view, this.f339d, this.f338c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f337b || (cursor = this.f338c) == null || cursor.isClosed()) {
            return;
        }
        this.f336a = this.f338c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f338c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0002a c0002a = this.f341f;
            if (c0002a != null) {
                cursor2.unregisterContentObserver(c0002a);
            }
            DataSetObserver dataSetObserver = this.f342g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f338c = cursor;
        if (cursor != null) {
            C0002a c0002a2 = this.f341f;
            if (c0002a2 != null) {
                cursor.registerContentObserver(c0002a2);
            }
            DataSetObserver dataSetObserver2 = this.f342g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f340e = cursor.getColumnIndexOrThrow("_id");
            this.f336a = true;
            notifyDataSetChanged();
        } else {
            this.f340e = -1;
            this.f336a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
