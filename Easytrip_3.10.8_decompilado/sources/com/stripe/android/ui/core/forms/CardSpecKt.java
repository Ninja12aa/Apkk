package com.stripe.android.ui.core.forms;

import com.stripe.android.ui.core.elements.LayoutSpec;
import com.stripe.android.ui.core.elements.SaveForFutureUseSpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: CardSpec.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"card", "Lcom/stripe/android/ui/core/elements/LayoutSpec;", "getCard", "()Lcom/stripe/android/ui/core/elements/LayoutSpec;", "payments-ui-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CardSpecKt {
    private static final LayoutSpec card = LayoutSpec.INSTANCE.create(new SaveForFutureUseSpec(CollectionsKt.emptyList()));

    public static final LayoutSpec getCard() {
        return card;
    }
}
