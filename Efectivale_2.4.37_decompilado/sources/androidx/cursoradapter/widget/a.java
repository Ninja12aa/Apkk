package androidx.cursoradapter.widget;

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
import androidx.cursoradapter.widget.CursorFilter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {

    /* renamed from: b, reason: collision with root package name */
    protected boolean f3123b;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f3124e;

    /* renamed from: f, reason: collision with root package name */
    protected Cursor f3125f;

    /* renamed from: g, reason: collision with root package name */
    protected Context f3126g;

    /* renamed from: h, reason: collision with root package name */
    protected int f3127h;

    /* renamed from: i, reason: collision with root package name */
    protected C0033a f3128i;

    /* renamed from: j, reason: collision with root package name */
    protected DataSetObserver f3129j;

    /* renamed from: k, reason: collision with root package name */
    protected CursorFilter f3130k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.cursoradapter.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0033a extends ContentObserver {
        C0033a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z6) {
            a.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f3123b = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f3123b = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z6) {
        int i6;
        if (z6) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        e(context, cursor, i6);
    }

    public void a(Cursor cursor) {
        Cursor i6 = i(cursor);
        if (i6 != null) {
            i6.close();
        }
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public Cursor b() {
        return this.f3125f;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i6) {
        int i7;
        boolean z6 = false;
        if ((i6 & 1) == 1) {
            i6 |= 2;
            this.f3124e = true;
        } else {
            this.f3124e = false;
        }
        if (cursor != null) {
            z6 = true;
        }
        this.f3125f = cursor;
        this.f3123b = z6;
        this.f3126g = context;
        if (z6) {
            i7 = cursor.getColumnIndexOrThrow("_id");
        } else {
            i7 = -1;
        }
        this.f3127h = i7;
        if ((i6 & 2) == 2) {
            this.f3128i = new C0033a();
            this.f3129j = new b();
        } else {
            this.f3128i = null;
            this.f3129j = null;
        }
        if (z6) {
            C0033a c0033a = this.f3128i;
            if (c0033a != null) {
                cursor.registerContentObserver(c0033a);
            }
            DataSetObserver dataSetObserver = this.f3129j;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (this.f3123b && (cursor = this.f3125f) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (this.f3123b) {
            this.f3125f.moveToPosition(i6);
            if (view == null) {
                view = f(this.f3126g, this.f3125f, viewGroup);
            }
            d(view, this.f3126g, this.f3125f);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f3130k == null) {
            this.f3130k = new CursorFilter(this);
        }
        return this.f3130k;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        Cursor cursor;
        if (this.f3123b && (cursor = this.f3125f) != null) {
            cursor.moveToPosition(i6);
            return this.f3125f;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        Cursor cursor;
        if (!this.f3123b || (cursor = this.f3125f) == null || !cursor.moveToPosition(i6)) {
            return 0L;
        }
        return this.f3125f.getLong(this.f3127h);
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (this.f3123b) {
            if (this.f3125f.moveToPosition(i6)) {
                if (view == null) {
                    view = g(this.f3126g, this.f3125f, viewGroup);
                }
                d(view, this.f3126g, this.f3125f);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i6);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    protected void h() {
        Cursor cursor;
        if (this.f3124e && (cursor = this.f3125f) != null && !cursor.isClosed()) {
            this.f3123b = this.f3125f.requery();
        }
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f3125f;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0033a c0033a = this.f3128i;
            if (c0033a != null) {
                cursor2.unregisterContentObserver(c0033a);
            }
            DataSetObserver dataSetObserver = this.f3129j;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3125f = cursor;
        if (cursor != null) {
            C0033a c0033a2 = this.f3128i;
            if (c0033a2 != null) {
                cursor.registerContentObserver(c0033a2);
            }
            DataSetObserver dataSetObserver2 = this.f3129j;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f3127h = cursor.getColumnIndexOrThrow("_id");
            this.f3123b = true;
            notifyDataSetChanged();
            return cursor2;
        }
        this.f3127h = -1;
        this.f3123b = false;
        notifyDataSetInvalidated();
        return cursor2;
    }
}
