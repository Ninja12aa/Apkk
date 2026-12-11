package com.swmansion.rnscreens.gamma.modals.formsheet;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: FormSheetHost.kt */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
/* synthetic */ class FormSheetHost$dialogManager$1 extends FunctionReferenceImpl implements Function0<Unit> {
    FormSheetHost$dialogManager$1(Object obj) {
        super(0, obj, FormSheetHost.class, FormSheetNativeDismissEvent.EVENT_REGISTRATION_NAME, "onNativeDismiss$react_native_screens_release()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((FormSheetHost) this.receiver).onNativeDismiss$react_native_screens_release();
    }
}
