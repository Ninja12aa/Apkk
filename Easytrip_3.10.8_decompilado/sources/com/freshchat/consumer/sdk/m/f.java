package com.freshchat.consumer.sdk.m;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentTransaction;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.CalendarDay;
import com.freshchat.consumer.sdk.beans.CalendarMessageMeta;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.m.a;

/* loaded from: classes3.dex */
public class f extends y {
    private CalendarMessageMeta calendarMessageMeta;
    private String oY;
    private TextView oZ;
    private a pa;

    /* loaded from: classes3.dex */
    public interface a {
        void b(CalendarMessageMeta calendarMessageMeta);

        void b(CalendarMessageMeta calendarMessageMeta, CalendarDay.TimeSlot timeSlot, int i);
    }

    public static f a(int i, CalendarMessageMeta calendarMessageMeta, String str) {
        f fVar = new f();
        Bundle bundle = new Bundle();
        bundle.putInt(ExifInterface.TAG_ORIENTATION, i);
        bundle.putParcelable("MessageMeta", calendarMessageMeta);
        bundle.putString("AgentProfilePicUrl", str);
        fVar.setArguments(bundle);
        return fVar;
    }

    private void g(View view) {
        this.oZ = (TextView) view.findViewById(R.id.freshchat_calendar_dialog_duration_textview);
        ((ImageView) view.findViewById(R.id.freshchat_calendar_cancel_invite_imageview)).setOnClickListener(new g(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hN() {
        if (getActivity() == null) {
            return;
        }
        AlertDialog.Builder m = com.freshchat.consumer.sdk.b.i.m(getActivity());
        m.setMessage(getString(R.string.freshchat_calendar_cancel_booking_prompt_message));
        m.setPositiveButton(R.string.freshchat_calendar_cancel_booking_prompt_cancel, new h(this));
        m.setNegativeButton(R.string.freshchat_calendar_cancel_booking_prompt_continue, new i(this));
        AlertDialog create = m.create();
        create.setCanceledOnTouchOutside(false);
        create.show();
    }

    private boolean hO() {
        return getChildFragmentManager().findFragmentByTag("Calendar") instanceof com.freshchat.consumer.sdk.m.a;
    }

    public void a(CalendarDay.TimeSlot timeSlot, int i) {
        a aVar = this.pa;
        if (aVar != null) {
            aVar.b(this.calendarMessageMeta, timeSlot, i);
        }
        dismiss();
    }

    public void a(a.EnumC0060a enumC0060a, Bundle bundle) {
        try {
            com.freshchat.consumer.sdk.m.a aVar = (com.freshchat.consumer.sdk.m.a) enumC0060a.hE().newInstance();
            if (bundle != null) {
                aVar.setArguments(bundle);
            }
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            if (hO()) {
                beginTransaction.setCustomAnimations(R.anim.freshchat_slide_in_right, R.anim.freshchat_slide_out_left);
                beginTransaction.replace(R.id.freshchat_calendar_child_fragment_container, aVar, "Calendar");
                beginTransaction.addToBackStack(null);
            } else {
                beginTransaction.add(R.id.freshchat_calendar_child_fragment_container, aVar, "Calendar");
            }
            beginTransaction.commit();
        } catch (IllegalAccessException | InstantiationException | Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    public void bo(String str) {
        if (as.a(str)) {
            this.oZ.setText(str);
            this.oZ.setVisibility(0);
        }
    }

    public CalendarMessageMeta getCalendarMessageMeta() {
        return this.calendarMessageMeta;
    }

    void hK() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                if (arguments.containsKey(ExifInterface.TAG_ORIENTATION)) {
                    setOrientation(arguments.getInt(ExifInterface.TAG_ORIENTATION));
                }
                this.calendarMessageMeta = (CalendarMessageMeta) arguments.getParcelable("MessageMeta");
                this.oY = arguments.getString("AgentProfilePicUrl");
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
                dismiss();
            }
        }
    }

    public String hL() {
        return this.oY;
    }

    public void hM() {
        a aVar = this.pa;
        if (aVar != null) {
            aVar.b(this.calendarMessageMeta);
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof a) {
            this.pa = (a) activity;
        }
    }

    @Override // com.freshchat.consumer.sdk.m.y, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hK();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.freshchat_fragment_calendar_bottomsheet_dialog, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.pa = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (getActivity() != null) {
            com.freshchat.consumer.sdk.b.i.a(getContext(), getActivity().getCurrentFocus());
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        g(view);
        if (hO()) {
            return;
        }
        a(a.EnumC0060a.CALENDAR_EMAIL_ENTRY_FRAGMENT, (Bundle) null);
    }
}
