package com.onesignal.inAppMessages.internal.display.impl;

import android.view.View;
import android.widget.PopupWindow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OSPopupWindow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/h;", "Landroid/widget/PopupWindow;", "Landroid/view/View;", "contentView", "", "width", "height", "", "focusable", "Lcom/onesignal/inAppMessages/internal/display/impl/h$a;", "listener", "<init>", "(Landroid/view/View;IIZLcom/onesignal/inAppMessages/internal/display/impl/h$a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f25902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Boolean f25903b;

    /* JADX INFO: compiled from: OSPopupWindow.kt */
    public interface a {
        void a(@Nullable Boolean bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@Nullable View view, int i10, int i11, boolean z10, @NotNull a listener) {
        super(view, i10, i11, z10);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f25902a = listener;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.f25902a.a(this.f25903b);
    }
}
