package androidx.databinding;

import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.v;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class ViewDataBinding extends a {

    static class OnStartListener implements n {

        /* renamed from: a, reason: collision with root package name */
        final WeakReference f3250a;

        @v(i.a.ON_START)
        public void onStart() {
            android.support.v4.media.session.b.a(this.f3250a.get());
        }
    }
}
