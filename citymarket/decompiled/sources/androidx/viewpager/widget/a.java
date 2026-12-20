package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final DataSetObservable f4903a = new DataSetObservable();

    /* renamed from: b, reason: collision with root package name */
    private DataSetObserver f4904b;

    public void b(View view, int i10, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void c(ViewGroup viewGroup, int i10, Object obj) {
        b(viewGroup, i10, obj);
    }

    public void d(View view) {
    }

    public void e(ViewGroup viewGroup) {
        d(viewGroup);
    }

    public abstract int f();

    public abstract int g(Object obj);

    public CharSequence h(int i10) {
        return null;
    }

    public float i(int i10) {
        return 1.0f;
    }

    public Object j(View view, int i10) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public Object k(ViewGroup viewGroup, int i10) {
        return j(viewGroup, i10);
    }

    public abstract boolean l(View view, Object obj);

    public void m() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f4904b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4903a.notifyChanged();
    }

    public void n(DataSetObserver dataSetObserver) {
        this.f4903a.registerObserver(dataSetObserver);
    }

    public void o(Parcelable parcelable, ClassLoader classLoader) {
    }

    public Parcelable p() {
        return null;
    }

    public void q(View view, int i10, Object obj) {
    }

    public void r(ViewGroup viewGroup, int i10, Object obj) {
        q(viewGroup, i10, obj);
    }

    void s(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f4904b = dataSetObserver;
        }
    }

    public void t(View view) {
    }

    public void u(ViewGroup viewGroup) {
        t(viewGroup);
    }

    public void v(DataSetObserver dataSetObserver) {
        this.f4903a.unregisterObserver(dataSetObserver);
    }
}
