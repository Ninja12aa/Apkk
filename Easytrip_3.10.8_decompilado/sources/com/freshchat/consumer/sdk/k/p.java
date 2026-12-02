package com.freshchat.consumer.sdk.k;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.CalendarDay;
import com.freshchat.consumer.sdk.beans.CalendarMessageMeta;

/* loaded from: classes3.dex */
public class p extends a {
    private CalendarMessageMeta calendarMessageMeta;
    private int calendarType;
    private String oY;
    protected CalendarDay.TimeSlot qq;

    public p(Context context) {
        super(context);
    }

    public void b(CalendarDay.TimeSlot timeSlot) {
        this.qq = timeSlot;
    }

    public void br(String str) {
        this.oY = str;
    }

    public int getCalendarType() {
        return this.calendarType;
    }

    public String hL() {
        return this.oY;
    }

    public CalendarDay.TimeSlot ih() {
        return this.qq;
    }

    public String ii() {
        if (this.qq == null) {
            return "";
        }
        return com.freshchat.consumer.sdk.j.n.p(getContext(), this.qq.getFromMillis()) + " - " + com.freshchat.consumer.sdk.j.n.p(getContext(), this.qq.getToMillis());
    }

    public String ij() {
        return this.qq == null ? "" : com.freshchat.consumer.sdk.j.n.q(getContext(), this.qq.getFromMillis());
    }

    public boolean ik() {
        return com.freshchat.consumer.sdk.b.e.i(getContext()).isTeamMemberInfoVisible();
    }

    public void setCalendarMessageMeta(CalendarMessageMeta calendarMessageMeta) {
        this.calendarMessageMeta = calendarMessageMeta;
    }

    public void setCalendarType(int i) {
        this.calendarType = i;
    }
}
