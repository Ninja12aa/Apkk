package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e extends com.google.android.material.internal.l {

    /* renamed from: b, reason: collision with root package name */
    private final TextInputLayout f9467b;

    /* renamed from: e, reason: collision with root package name */
    private final DateFormat f9468e;

    /* renamed from: f, reason: collision with root package name */
    private final CalendarConstraints f9469f;

    /* renamed from: g, reason: collision with root package name */
    private final String f9470g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f9471h;

    /* renamed from: i, reason: collision with root package name */
    private Runnable f9472i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f9468e = dateFormat;
        this.f9467b = textInputLayout;
        this.f9469f = calendarConstraints;
        this.f9470g = textInputLayout.getContext().getString(t2.i.f14859y);
        this.f9471h = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(e.this, str);
            }
        };
    }

    public static /* synthetic */ void a(e eVar, long j6) {
        eVar.getClass();
        eVar.f9467b.setError(String.format(eVar.f9470g, eVar.g(h.c(j6))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.f9467b;
        DateFormat dateFormat = eVar.f9468e;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(t2.i.f14853s) + "\n" + String.format(context.getString(t2.i.f14855u), eVar.g(str)) + "\n" + String.format(context.getString(t2.i.f14854t), eVar.g(dateFormat.format(new Date(q.o().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(final long j6) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(e.this, j6);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    abstract void d();

    abstract void e(Long l6);

    public void f(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }

    @Override // com.google.android.material.internal.l, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        this.f9467b.removeCallbacks(this.f9471h);
        this.f9467b.removeCallbacks(this.f9472i);
        this.f9467b.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date parse = this.f9468e.parse(charSequence.toString());
            this.f9467b.setError(null);
            long time = parse.getTime();
            if (this.f9469f.i().T(time) && this.f9469f.q(time)) {
                e(Long.valueOf(parse.getTime()));
                return;
            }
            Runnable c7 = c(time);
            this.f9472i = c7;
            f(this.f9467b, c7);
        } catch (ParseException unused) {
            f(this.f9467b, this.f9471h);
        }
    }
}
