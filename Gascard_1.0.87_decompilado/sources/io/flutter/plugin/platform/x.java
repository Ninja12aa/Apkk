package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final InputMethodManager f7989a;

    public x(Context context, InputMethodManager inputMethodManager) {
        super(context);
        this.f7989a = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        return new x(super.createDisplayContext(display), this.f7989a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("input_method".equals(str)) {
            return this.f7989a;
        }
        return super.getSystemService(str);
    }
}
