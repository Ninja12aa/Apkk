package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<androidx.core.util.c> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    /* renamed from: b, reason: collision with root package name */
    private CharSequence f9427b;

    /* renamed from: e, reason: collision with root package name */
    private String f9428e;

    /* renamed from: f, reason: collision with root package name */
    private final String f9429f = " ";

    /* renamed from: g, reason: collision with root package name */
    private Long f9430g = null;

    /* renamed from: h, reason: collision with root package name */
    private Long f9431h = null;

    /* renamed from: i, reason: collision with root package name */
    private Long f9432i = null;

    /* renamed from: j, reason: collision with root package name */
    private Long f9433j = null;

    /* renamed from: k, reason: collision with root package name */
    private SimpleDateFormat f9434k;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends e {

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9435j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9436k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ m f9437l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, m mVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9435j = textInputLayout2;
            this.f9436k = textInputLayout3;
            this.f9437l = mVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f9432i = null;
            RangeDateSelector.this.n(this.f9435j, this.f9436k, this.f9437l);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l6) {
            RangeDateSelector.this.f9432i = l6;
            RangeDateSelector.this.n(this.f9435j, this.f9436k, this.f9437l);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends e {

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9439j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9440k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ m f9441l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, m mVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9439j = textInputLayout2;
            this.f9440k = textInputLayout3;
            this.f9441l = mVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f9433j = null;
            RangeDateSelector.this.n(this.f9439j, this.f9440k, this.f9441l);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l6) {
            RangeDateSelector.this.f9433j = l6;
            RangeDateSelector.this.n(this.f9439j, this.f9440k, this.f9441l);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f9430g = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f9431h = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i6) {
            return new RangeDateSelector[i6];
        }
    }

    private void h(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f9428e.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
            textInputLayout2.setError(null);
        }
    }

    private boolean j(long j6, long j7) {
        if (j6 <= j7) {
            return true;
        }
        return false;
    }

    private void k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f9428e);
        textInputLayout2.setError(" ");
    }

    private void l(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f9427b = textInputLayout.getError();
        } else if (!TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f9427b = textInputLayout2.getError();
        } else {
            this.f9427b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, m mVar) {
        Long l6 = this.f9432i;
        if (l6 != null && this.f9433j != null) {
            if (j(l6.longValue(), this.f9433j.longValue())) {
                this.f9430g = this.f9432i;
                this.f9431h = this.f9433j;
                mVar.b(f0());
            } else {
                k(textInputLayout, textInputLayout2);
                mVar.a();
            }
        } else {
            h(textInputLayout, textInputLayout2);
            mVar.a();
        }
        l(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String B(Context context) {
        String str;
        String str2;
        Resources resources = context.getResources();
        androidx.core.util.c a7 = h.a(this.f9430g, this.f9431h);
        Object obj = a7.f2892a;
        if (obj == null) {
            str = resources.getString(t2.i.f14848n);
        } else {
            str = (String) obj;
        }
        Object obj2 = a7.f2893b;
        if (obj2 == null) {
            str2 = resources.getString(t2.i.f14848n);
        } else {
            str2 = (String) obj2;
        }
        return resources.getString(t2.i.f14846l, str, str2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int S(Context context) {
        int i6;
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(t2.d.G)) {
            i6 = t2.b.f14732x;
        } else {
            i6 = t2.b.f14730v;
        }
        return e3.a.d(context, i6, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean W() {
        Long l6 = this.f9430g;
        if (l6 != null && this.f9431h != null && j(l6.longValue(), this.f9431h.longValue())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String b(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f9430g;
        if (l6 == null && this.f9431h == null) {
            return resources.getString(t2.i.C);
        }
        Long l7 = this.f9431h;
        if (l7 == null) {
            return resources.getString(t2.i.A, h.c(l6.longValue()));
        }
        if (l6 == null) {
            return resources.getString(t2.i.f14860z, h.c(l7.longValue()));
        }
        androidx.core.util.c a7 = h.a(l6, l7);
        return resources.getString(t2.i.B, a7.f2892a, a7.f2893b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection b0() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f9430g;
        if (l6 != null) {
            arrayList.add(l6);
        }
        Long l7 = this.f9431h;
        if (l7 != null) {
            arrayList.add(l7);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new androidx.core.util.c(this.f9430g, this.f9431h));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String getError() {
        if (TextUtils.isEmpty(this.f9427b)) {
            return null;
        }
        return this.f9427b.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public androidx.core.util.c f0() {
        return new androidx.core.util.c(this.f9430g, this.f9431h);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View m(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, m mVar) {
        boolean z6;
        String h6;
        View inflate = layoutInflater.inflate(t2.h.f14834y, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(t2.f.I);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(t2.f.H);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.material.internal.f.a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f9428e = inflate.getResources().getString(t2.i.f14856v);
        SimpleDateFormat simpleDateFormat = this.f9434k;
        if (simpleDateFormat != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            simpleDateFormat = q.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        Long l6 = this.f9430g;
        if (l6 != null) {
            editText.setText(simpleDateFormat2.format(l6));
            this.f9432i = this.f9430g;
        }
        Long l7 = this.f9431h;
        if (l7 != null) {
            editText2.setText(simpleDateFormat2.format(l7));
            this.f9433j = this.f9431h;
        }
        if (z6) {
            h6 = simpleDateFormat2.toPattern();
        } else {
            h6 = q.h(inflate.getResources(), simpleDateFormat2);
        }
        String str = h6;
        textInputLayout.setPlaceholderText(str);
        textInputLayout2.setPlaceholderText(str);
        editText.addTextChangedListener(new a(str, simpleDateFormat2, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, mVar));
        editText2.addTextChangedListener(new b(str, simpleDateFormat2, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, mVar));
        g.b(editText, editText2);
        return inflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void m0(long j6) {
        Long l6 = this.f9430g;
        if (l6 == null) {
            this.f9430g = Long.valueOf(j6);
        } else if (this.f9431h == null && j(l6.longValue(), j6)) {
            this.f9431h = Long.valueOf(j6);
        } else {
            this.f9431h = null;
            this.f9430g = Long.valueOf(j6);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(this.f9430g);
        parcel.writeValue(this.f9431h);
    }
}
