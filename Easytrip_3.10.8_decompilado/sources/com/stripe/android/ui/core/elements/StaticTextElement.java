package com.stripe.android.ui.core.elements;

import androidx.compose.animation.core.ComplexDouble$$ExternalSyntheticBackport0;
import com.stripe.android.ui.core.forms.FormFieldEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: StaticTextElement.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003JZ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J \u0010*\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020.0-0,0+H\u0016J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015¨\u00061"}, d2 = {"Lcom/stripe/android/ui/core/elements/StaticTextElement;", "Lcom/stripe/android/ui/core/elements/FormElement;", "identifier", "Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "stringResId", "", "color", "merchantName", "", "fontSizeSp", "letterSpacingSp", "", "controller", "Lcom/stripe/android/ui/core/elements/InputController;", "(Lcom/stripe/android/ui/core/elements/IdentifierSpec;ILjava/lang/Integer;Ljava/lang/String;IDLcom/stripe/android/ui/core/elements/InputController;)V", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getController", "()Lcom/stripe/android/ui/core/elements/InputController;", "getFontSizeSp", "()I", "getIdentifier", "()Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "getLetterSpacingSp", "()D", "getMerchantName", "()Ljava/lang/String;", "getStringResId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/stripe/android/ui/core/elements/IdentifierSpec;ILjava/lang/Integer;Ljava/lang/String;IDLcom/stripe/android/ui/core/elements/InputController;)Lcom/stripe/android/ui/core/elements/StaticTextElement;", "equals", "", "other", "", "getFormFieldValueFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lkotlin/Pair;", "Lcom/stripe/android/ui/core/forms/FormFieldEntry;", "hashCode", "toString", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StaticTextElement extends FormElement {
    public static final int $stable = 8;
    private final Integer color;
    private final InputController controller;
    private final int fontSizeSp;
    private final IdentifierSpec identifier;
    private final double letterSpacingSp;
    private final String merchantName;
    private final int stringResId;

    public final IdentifierSpec component1() {
        return getIdentifier();
    }

    /* renamed from: component2, reason: from getter */
    public final int getStringResId() {
        return this.stringResId;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* renamed from: component5, reason: from getter */
    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    /* renamed from: component6, reason: from getter */
    public final double getLetterSpacingSp() {
        return this.letterSpacingSp;
    }

    public final InputController component7() {
        return getController();
    }

    public final StaticTextElement copy(IdentifierSpec identifier, int stringResId, Integer color, String merchantName, int fontSizeSp, double letterSpacingSp, InputController controller) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new StaticTextElement(identifier, stringResId, color, merchantName, fontSizeSp, letterSpacingSp, controller);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticTextElement)) {
            return false;
        }
        StaticTextElement staticTextElement = (StaticTextElement) other;
        return Intrinsics.areEqual(getIdentifier(), staticTextElement.getIdentifier()) && this.stringResId == staticTextElement.stringResId && Intrinsics.areEqual(this.color, staticTextElement.color) && Intrinsics.areEqual(this.merchantName, staticTextElement.merchantName) && this.fontSizeSp == staticTextElement.fontSizeSp && Intrinsics.areEqual((Object) Double.valueOf(this.letterSpacingSp), (Object) Double.valueOf(staticTextElement.letterSpacingSp)) && Intrinsics.areEqual(getController(), staticTextElement.getController());
    }

    public int hashCode() {
        int hashCode = ((getIdentifier().hashCode() * 31) + this.stringResId) * 31;
        Integer num = this.color;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.merchantName;
        return ((((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.fontSizeSp) * 31) + ComplexDouble$$ExternalSyntheticBackport0.m(this.letterSpacingSp)) * 31) + (getController() != null ? getController().hashCode() : 0);
    }

    public String toString() {
        return "StaticTextElement(identifier=" + getIdentifier() + ", stringResId=" + this.stringResId + ", color=" + this.color + ", merchantName=" + ((Object) this.merchantName) + ", fontSizeSp=" + this.fontSizeSp + ", letterSpacingSp=" + this.letterSpacingSp + ", controller=" + getController() + ')';
    }

    public /* synthetic */ StaticTextElement(IdentifierSpec identifierSpec, int i, Integer num, String str, int i2, double d, InputController inputController, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(identifierSpec, i, num, str, (i3 & 16) != 0 ? 10 : i2, (i3 & 32) != 0 ? 0.7d : d, (i3 & 64) != 0 ? null : inputController);
    }

    @Override // com.stripe.android.ui.core.elements.FormElement
    public IdentifierSpec getIdentifier() {
        return this.identifier;
    }

    public final int getStringResId() {
        return this.stringResId;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    public final double getLetterSpacingSp() {
        return this.letterSpacingSp;
    }

    @Override // com.stripe.android.ui.core.elements.FormElement
    public InputController getController() {
        return this.controller;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticTextElement(IdentifierSpec identifier, int i, Integer num, String str, int i2, double d, InputController inputController) {
        super(null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.stringResId = i;
        this.color = num;
        this.merchantName = str;
        this.fontSizeSp = i2;
        this.letterSpacingSp = d;
        this.controller = inputController;
    }

    @Override // com.stripe.android.ui.core.elements.FormElement
    public Flow<List<Pair<IdentifierSpec, FormFieldEntry>>> getFormFieldValueFlow() {
        return StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    }
}
