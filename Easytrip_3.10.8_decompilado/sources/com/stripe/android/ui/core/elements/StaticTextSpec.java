package com.stripe.android.ui.core.elements;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.ComplexDouble$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StaticTextSpec.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020$J\u0019\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006-"}, d2 = {"Lcom/stripe/android/ui/core/elements/StaticTextSpec;", "Lcom/stripe/android/ui/core/elements/FormItemSpec;", "Lcom/stripe/android/ui/core/elements/RequiredItemSpec;", "identifier", "Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "stringResId", "", "color", "fontSizeSp", "letterSpacingSp", "", "(Lcom/stripe/android/ui/core/elements/IdentifierSpec;ILjava/lang/Integer;ID)V", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontSizeSp", "()I", "getIdentifier", "()Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "getLetterSpacingSp", "()D", "getStringResId", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/stripe/android/ui/core/elements/IdentifierSpec;ILjava/lang/Integer;ID)Lcom/stripe/android/ui/core/elements/StaticTextSpec;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "transform", "Lcom/stripe/android/ui/core/elements/FormElement;", "merchantName", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StaticTextSpec extends FormItemSpec implements RequiredItemSpec {
    public static final Parcelable.Creator<StaticTextSpec> CREATOR = new Creator();
    private final Integer color;
    private final int fontSizeSp;
    private final IdentifierSpec identifier;
    private final double letterSpacingSp;
    private final int stringResId;

    /* compiled from: StaticTextSpec.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Creator implements Parcelable.Creator<StaticTextSpec> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StaticTextSpec createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StaticTextSpec((IdentifierSpec) parcel.readParcelable(StaticTextSpec.class.getClassLoader()), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StaticTextSpec[] newArray(int i) {
            return new StaticTextSpec[i];
        }
    }

    public static /* synthetic */ StaticTextSpec copy$default(StaticTextSpec staticTextSpec, IdentifierSpec identifierSpec, int i, Integer num, int i2, double d, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            identifierSpec = staticTextSpec.getIdentifier();
        }
        if ((i3 & 2) != 0) {
            i = staticTextSpec.stringResId;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            num = staticTextSpec.color;
        }
        Integer num2 = num;
        if ((i3 & 8) != 0) {
            i2 = staticTextSpec.fontSizeSp;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            d = staticTextSpec.letterSpacingSp;
        }
        return staticTextSpec.copy(identifierSpec, i4, num2, i5, d);
    }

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
    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    /* renamed from: component5, reason: from getter */
    public final double getLetterSpacingSp() {
        return this.letterSpacingSp;
    }

    public final StaticTextSpec copy(IdentifierSpec identifier, int stringResId, Integer color, int fontSizeSp, double letterSpacingSp) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new StaticTextSpec(identifier, stringResId, color, fontSizeSp, letterSpacingSp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticTextSpec)) {
            return false;
        }
        StaticTextSpec staticTextSpec = (StaticTextSpec) other;
        return Intrinsics.areEqual(getIdentifier(), staticTextSpec.getIdentifier()) && this.stringResId == staticTextSpec.stringResId && Intrinsics.areEqual(this.color, staticTextSpec.color) && this.fontSizeSp == staticTextSpec.fontSizeSp && Intrinsics.areEqual((Object) Double.valueOf(this.letterSpacingSp), (Object) Double.valueOf(staticTextSpec.letterSpacingSp));
    }

    public int hashCode() {
        int hashCode = ((getIdentifier().hashCode() * 31) + this.stringResId) * 31;
        Integer num = this.color;
        return ((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.fontSizeSp) * 31) + ComplexDouble$$ExternalSyntheticBackport0.m(this.letterSpacingSp);
    }

    public String toString() {
        return "StaticTextSpec(identifier=" + getIdentifier() + ", stringResId=" + this.stringResId + ", color=" + this.color + ", fontSizeSp=" + this.fontSizeSp + ", letterSpacingSp=" + this.letterSpacingSp + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        int intValue;
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeParcelable(this.identifier, flags);
        parcel.writeInt(this.stringResId);
        Integer num = this.color;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeInt(this.fontSizeSp);
        parcel.writeDouble(this.letterSpacingSp);
    }

    public /* synthetic */ StaticTextSpec(IdentifierSpec identifierSpec, int i, Integer num, int i2, double d, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(identifierSpec, i, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? 10 : i2, (i3 & 16) != 0 ? 0.7d : d);
    }

    @Override // com.stripe.android.ui.core.elements.RequiredItemSpec
    public IdentifierSpec getIdentifier() {
        return this.identifier;
    }

    public final int getStringResId() {
        return this.stringResId;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    public final double getLetterSpacingSp() {
        return this.letterSpacingSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticTextSpec(IdentifierSpec identifier, int i, Integer num, int i2, double d) {
        super(null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.stringResId = i;
        this.color = num;
        this.fontSizeSp = i2;
        this.letterSpacingSp = d;
    }

    public final FormElement transform(String merchantName) {
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        return new StaticTextElement(getIdentifier(), this.stringResId, this.color, merchantName, this.fontSizeSp, this.letterSpacingSp, null, 64, null);
    }
}
