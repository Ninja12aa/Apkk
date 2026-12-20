package com.onesignal;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f25021a = new c();

    public interface a {
        void a();

        void b();
    }

    static final class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f25022a;

        b(a aVar) {
            this.f25022a = aVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            this.f25022a.a();
        }
    }

    /* renamed from: com.onesignal.c$c, reason: collision with other inner class name */
    static final class DialogInterfaceOnClickListenerC0176c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f25023a;

        DialogInterfaceOnClickListenerC0176c(a aVar) {
            this.f25023a = aVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            this.f25023a.b();
        }
    }

    private c() {
    }

    public final void a(Activity activity, String str, String str2, a aVar) {
        aa.k.f(activity, "activity");
        aa.k.f(str, "titlePrefix");
        aa.k.f(str2, "previouslyDeniedPostfix");
        aa.k.f(aVar, "callback");
        String string = activity.getString(v4.f25632i);
        aa.k.e(string, "activity.getString(R.str…sion_not_available_title)");
        String format = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        aa.k.e(format, "java.lang.String.format(this, *args)");
        String string2 = activity.getString(v4.f25630g);
        aa.k.e(string2, "activity.getString(R.str…on_not_available_message)");
        String format2 = String.format(string2, Arrays.copyOf(new Object[]{str2}, 1));
        aa.k.e(format2, "java.lang.String.format(this, *args)");
        new AlertDialog.Builder(activity).setTitle(format).setMessage(format2).setPositiveButton(v4.f25631h, new b(aVar)).setNegativeButton(R.string.no, new DialogInterfaceOnClickListenerC0176c(aVar)).show();
    }
}
