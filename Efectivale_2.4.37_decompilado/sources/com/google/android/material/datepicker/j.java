package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public final class j<S> extends n {

    /* renamed from: e, reason: collision with root package name */
    private int f9478e;

    /* renamed from: f, reason: collision with root package name */
    private DateSelector f9479f;

    /* renamed from: g, reason: collision with root package name */
    private CalendarConstraints f9480g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends m {
        a() {
        }

        @Override // com.google.android.material.datepicker.m
        public void a() {
            Iterator it = j.this.f9499b.iterator();
            while (it.hasNext()) {
                ((m) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.m
        public void b(Object obj) {
            Iterator it = j.this.f9499b.iterator();
            while (it.hasNext()) {
                ((m) it.next()).b(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j o(DateSelector dateSelector, int i6, CalendarConstraints calendarConstraints) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i6);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        jVar.setArguments(bundle);
        return jVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9478e = bundle.getInt("THEME_RES_ID_KEY");
        this.f9479f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9480g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f9479f.m(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f9478e)), viewGroup, bundle, this.f9480g, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f9478e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9479f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9480g);
    }
}
