package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes.dex */
public final class t extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final B f12848a;

    /* renamed from: b, reason: collision with root package name */
    public B f12849b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f12850c;

    public t(Context context, B b9, Context context2) {
        super(context);
        this.f12848a = b9;
        this.f12850c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i9 = 0; i9 < stackTrace.length && i9 < 11; i9++) {
            if (stackTrace[i9].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i9].getMethodName().equals("<init>")) {
                return this.f12850c.getSystemService(str);
            }
        }
        if (this.f12849b == null) {
            this.f12849b = this.f12848a;
        }
        return this.f12849b;
    }
}
