package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final H f7990a;

    /* renamed from: b, reason: collision with root package name */
    public H f7991b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7992c;

    public y(Context context, H h6, Context context2) {
        super(context);
        this.f7990a = h6;
        this.f7992c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("window".equals(str)) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i6 = 0; i6 < stackTrace.length && i6 < 11; i6++) {
                if (stackTrace[i6].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i6].getMethodName().equals("<init>")) {
                    return this.f7992c.getSystemService(str);
                }
            }
            if (this.f7991b == null) {
                this.f7991b = this.f7990a;
            }
            return this.f7991b;
        }
        return super.getSystemService(str);
    }
}
