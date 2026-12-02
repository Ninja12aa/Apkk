package com.freshchat.consumer.sdk.m;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.freshchat.consumer.sdk.beans.CalendarMessageMeta;

/* loaded from: classes3.dex */
public abstract class a extends Fragment {

    /* renamed from: com.freshchat.consumer.sdk.m.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public enum EnumC0060a {
        CALENDAR_EMAIL_ENTRY_FRAGMENT(j.class),
        CALENDAR_LIMITED_TIMESLOTS_VIEW_FRAGMENT(n.class),
        CALENDAR_ALL_TIMESLOTS_VIEW_FRAGMENT(d.class),
        CALENDAR_TIMESLOT_CONFIRMATION_FRAGMENT(t.class);

        private final Class oR;

        EnumC0060a(Class cls) {
            this.oR = cls;
        }

        public Class hE() {
            return this.oR;
        }
    }

    public void a(EnumC0060a enumC0060a) {
        a(enumC0060a, null);
    }

    public void a(EnumC0060a enumC0060a, Bundle bundle) {
        f hB = hB();
        if (hB != null) {
            hB.a(enumC0060a, bundle);
        } else {
            com.freshchat.consumer.sdk.j.q.a(new Exception("Fragment load failed. Parent CalendarBottomSheetDialogFragment is null "));
        }
    }

    protected abstract void cc(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    public CalendarMessageMeta getCalendarMessageMeta() {
        f hB = hB();
        if (hB != null) {
            return hB.getCalendarMessageMeta();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f hB() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof f) {
            return (f) parentFragment;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String hC() {
        f hB = hB();
        if (hB != null) {
            return hB.hL();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int hD() {
        f hB = hB();
        return hB != null ? hB.getOrientation() : getResources().getConfiguration().orientation;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        cc(context);
    }
}
