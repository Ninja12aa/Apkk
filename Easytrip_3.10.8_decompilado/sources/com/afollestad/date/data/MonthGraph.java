package com.afollestad.date.data;

import com.afollestad.date.CalendarsKt;
import com.afollestad.date.data.MonthItem;
import com.afollestad.date.data.snapshot.DateSnapshot;
import com.afollestad.date.data.snapshot.MonthSnapshot;
import com.afollestad.date.data.snapshot.MonthSnapshotKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: MonthGraph.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001a2\u0006\u0010!\u001a\u00020\"H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R1\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/afollestad/date/data/MonthGraph;", "", "calendar", "Ljava/util/Calendar;", "(Ljava/util/Calendar;)V", "getCalendar", "()Ljava/util/Calendar;", "<set-?>", "", "daysInMonth", "daysInMonth$annotations", "()V", "getDaysInMonth", "()I", "setDaysInMonth", "(I)V", "daysInMonth$delegate", "Lkotlin/properties/ReadWriteProperty;", "firstWeekDayInMonth", "Lcom/afollestad/date/data/DayOfWeek;", "firstWeekDayInMonth$annotations", "getFirstWeekDayInMonth", "()Lcom/afollestad/date/data/DayOfWeek;", "setFirstWeekDayInMonth", "(Lcom/afollestad/date/data/DayOfWeek;)V", "orderedWeekDays", "", "getOrderedWeekDays", "()Ljava/util/List;", "setOrderedWeekDays", "(Ljava/util/List;)V", "getMonthItems", "Lcom/afollestad/date/data/MonthItem;", "selectedDate", "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes3.dex */
public final class MonthGraph {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonthGraph.class), "daysInMonth", "getDaysInMonth()I"))};
    public static final int EXPECTED_SIZE = 49;
    private final Calendar calendar;

    /* renamed from: daysInMonth$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty daysInMonth;
    private DayOfWeek firstWeekDayInMonth;
    private List<? extends DayOfWeek> orderedWeekDays;

    public static /* synthetic */ void daysInMonth$annotations() {
    }

    public static /* synthetic */ void firstWeekDayInMonth$annotations() {
    }

    public final int getDaysInMonth() {
        return ((Number) this.daysInMonth.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final void setDaysInMonth(int i) {
        this.daysInMonth.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public MonthGraph(Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        this.calendar = calendar;
        this.daysInMonth = Delegates.INSTANCE.notNull();
        CalendarsKt.setDayOfMonth(calendar, 1);
        setDaysInMonth(CalendarsKt.getTotalDaysInMonth(calendar));
        this.firstWeekDayInMonth = CalendarsKt.getDayOfWeek(calendar);
        this.orderedWeekDays = DayOfWeekKt.andTheRest(DayOfWeekKt.asDayOfWeek(calendar.getFirstDayOfWeek()));
    }

    public final Calendar getCalendar() {
        return this.calendar;
    }

    public final DayOfWeek getFirstWeekDayInMonth() {
        return this.firstWeekDayInMonth;
    }

    public final void setFirstWeekDayInMonth(DayOfWeek dayOfWeek) {
        Intrinsics.checkParameterIsNotNull(dayOfWeek, "<set-?>");
        this.firstWeekDayInMonth = dayOfWeek;
    }

    public final List<DayOfWeek> getOrderedWeekDays() {
        return this.orderedWeekDays;
    }

    public final void setOrderedWeekDays(List<? extends DayOfWeek> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.orderedWeekDays = list;
    }

    public final List<MonthItem> getMonthItems(DateSnapshot selectedDate) {
        Intrinsics.checkParameterIsNotNull(selectedDate, "selectedDate");
        ArrayList arrayList = new ArrayList();
        MonthSnapshot snapshotMonth = MonthSnapshotKt.snapshotMonth(this.calendar);
        List<? extends DayOfWeek> list = this.orderedWeekDays;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new MonthItem.WeekHeader((DayOfWeek) it.next()));
        }
        arrayList.addAll(arrayList2);
        List<? extends DayOfWeek> list2 = this.orderedWeekDays;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (((DayOfWeek) obj) == this.firstWeekDayInMonth) {
                break;
            }
            arrayList3.add(obj);
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(new MonthItem.DayOfMonth((DayOfWeek) it2.next(), snapshotMonth, 0, false, 12, null));
        }
        arrayList.addAll(arrayList5);
        int daysInMonth = getDaysInMonth();
        if (1 <= daysInMonth) {
            int i = 1;
            while (true) {
                CalendarsKt.setDayOfMonth(this.calendar, i);
                arrayList.add(new MonthItem.DayOfMonth(CalendarsKt.getDayOfWeek(this.calendar), snapshotMonth, i, Intrinsics.areEqual(selectedDate, new DateSnapshot(CalendarsKt.getMonth(this.calendar), i, CalendarsKt.getYear(this.calendar)))));
                if (i == daysInMonth) {
                    break;
                }
                i++;
            }
        }
        if (arrayList.size() < 49) {
            DayOfWeek nextDayOfWeek = DayOfWeekKt.nextDayOfWeek((DayOfWeek) CollectionsKt.last((List) this.orderedWeekDays));
            Object last = CollectionsKt.last((List<? extends Object>) arrayList);
            if (last == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.afollestad.date.data.MonthItem.DayOfMonth");
            }
            List<DayOfWeek> andTheRest = DayOfWeekKt.andTheRest(DayOfWeekKt.nextDayOfWeek(((MonthItem.DayOfMonth) last).getDayOfWeek()));
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : andTheRest) {
                if (((DayOfWeek) obj2) == nextDayOfWeek) {
                    break;
                }
                arrayList6.add(obj2);
            }
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                arrayList8.add(new MonthItem.DayOfMonth((DayOfWeek) it3.next(), snapshotMonth, 0, false, 12, null));
            }
            arrayList.addAll(arrayList8);
        }
        while (arrayList.size() < 49) {
            List<? extends DayOfWeek> list3 = this.orderedWeekDays;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList9.add(new MonthItem.DayOfMonth((DayOfWeek) it4.next(), snapshotMonth, -1, false, 8, null));
            }
            arrayList.addAll(arrayList9);
        }
        if (arrayList.size() == 49) {
            return arrayList;
        }
        throw new IllegalStateException((arrayList.size() + " must equal 49").toString());
    }
}
