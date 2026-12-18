package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Collection;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@RestrictTo
/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    String B(Context context);

    int S(Context context);

    boolean W();

    String b(Context context);

    Collection b0();

    Collection c();

    Object f0();

    String getError();

    View m(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, m mVar);

    void m0(long j6);
}
