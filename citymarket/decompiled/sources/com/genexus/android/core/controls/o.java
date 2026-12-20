package com.genexus.android.core.controls;

import android.widget.DatePicker;
import java.util.Date;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private Date f6886a;

    /* renamed from: b, reason: collision with root package name */
    private Date f6887b;

    /* renamed from: c, reason: collision with root package name */
    private int f6888c;

    /* renamed from: d, reason: collision with root package name */
    private int f6889d;

    /* renamed from: e, reason: collision with root package name */
    private int f6890e;

    private int a(Date date) {
        return date.getDate();
    }

    private int c(Date date) {
        return date.getMonth();
    }

    private int f(Date date) {
        return date.getYear() + 1900;
    }

    public int b() {
        return this.f6890e;
    }

    public int d() {
        return this.f6889d;
    }

    public int e() {
        return this.f6888c;
    }

    public void g(DatePicker datePicker, int i10, int i11, int i12) {
        boolean z10;
        this.f6888c = i10;
        this.f6889d = i11;
        this.f6890e = i12;
        boolean z11 = true;
        if (i10 > f(this.f6887b)) {
            this.f6888c = f(this.f6887b);
            z10 = true;
        } else {
            z10 = false;
        }
        if (i11 > c(this.f6887b) && i10 == f(this.f6887b)) {
            this.f6889d = c(this.f6887b);
            z10 = true;
        }
        if (i12 > a(this.f6887b) && i11 == c(this.f6887b) && i10 == f(this.f6887b)) {
            this.f6890e = a(this.f6887b);
            z10 = true;
        }
        if (i10 < f(this.f6886a)) {
            this.f6888c = f(this.f6886a);
            z10 = true;
        }
        if (i11 >= c(this.f6886a) || i10 != f(this.f6886a)) {
            z11 = z10;
        } else {
            this.f6889d = c(this.f6886a);
        }
        if (i12 < a(this.f6886a) && i11 == c(this.f6886a) && i10 == f(this.f6886a)) {
            this.f6890e = a(this.f6886a);
        } else if (!z11) {
            return;
        }
        datePicker.updateDate(this.f6888c, this.f6889d, this.f6890e);
    }

    public void h(long j10) {
        this.f6887b = new Date(j10);
    }

    public void i(long j10) {
        this.f6886a = new Date(j10);
    }
}
