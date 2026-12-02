package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    private CharSequence f9443b;

    /* renamed from: e, reason: collision with root package name */
    private Long f9444e;

    /* renamed from: f, reason: collision with root package name */
    private SimpleDateFormat f9445f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends e {

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ m f9446j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9447k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, m mVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9446j = mVar;
            this.f9447k = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            SingleDateSelector.this.f9443b = this.f9447k.getError();
            this.f9446j.a();
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l6) {
            if (l6 == null) {
                SingleDateSelector.this.f();
            } else {
                SingleDateSelector.this.m0(l6.longValue());
            }
            SingleDateSelector.this.f9443b = null;
            this.f9446j.b(SingleDateSelector.this.f0());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f9444e = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i6) {
            return new SingleDateSelector[i6];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f9444e = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String B(Context context) {
        String m6;
        Resources resources = context.getResources();
        Long l6 = this.f9444e;
        if (l6 == null) {
            m6 = resources.getString(t2.i.f14848n);
        } else {
            m6 = h.m(l6.longValue());
        }
        return resources.getString(t2.i.f14847m, m6);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int S(Context context) {
        return e3.a.d(context, t2.b.f14732x, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean W() {
        if (this.f9444e != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String b(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f9444e;
        if (l6 == null) {
            return resources.getString(t2.i.f14850p);
        }
        return resources.getString(t2.i.f14849o, h.m(l6.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection b0() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f9444e;
        if (l6 != null) {
            arrayList.add(l6);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection c() {
        return new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long f0() {
        return this.f9444e;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String getError() {
        if (TextUtils.isEmpty(this.f9443b)) {
            return null;
        }
        return this.f9443b.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View m(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, m mVar) {
        boolean z6;
        String h6;
        View inflate = layoutInflater.inflate(t2.h.f14833x, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(t2.f.G);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.f.a()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormat = this.f9445f;
        if (simpleDateFormat != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            simpleDateFormat = q.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        if (z6) {
            h6 = simpleDateFormat2.toPattern();
        } else {
            h6 = q.h(inflate.getResources(), simpleDateFormat2);
        }
        String str = h6;
        textInputLayout.setPlaceholderText(str);
        Long l6 = this.f9444e;
        if (l6 != null) {
            editText.setText(simpleDateFormat2.format(l6));
        }
        editText.addTextChangedListener(new a(str, simpleDateFormat2, textInputLayout, calendarConstraints, mVar, textInputLayout));
        g.b(editText);
        return inflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void m0(long j6) {
        this.f9444e = Long.valueOf(j6);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(this.f9444e);
    }
}
