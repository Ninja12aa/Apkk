package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationViewModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/SnackbarMessage;", "", "text", "", "type", "Lcom/grupopakar/zapateriaspakarapp/enums/SnackbarType;", "<init>", "(Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/enums/SnackbarType;)V", "getText", "()Ljava/lang/String;", "getType", "()Lcom/grupopakar/zapateriaspakarapp/enums/SnackbarType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SnackbarMessage {
    public static final int $stable = 0;
    private final String text;
    private final SnackbarType type;

    public static /* synthetic */ SnackbarMessage copy$default(SnackbarMessage snackbarMessage, String str, SnackbarType snackbarType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = snackbarMessage.text;
        }
        if ((i & 2) != 0) {
            snackbarType = snackbarMessage.type;
        }
        return snackbarMessage.copy(str, snackbarType);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final SnackbarType getType() {
        return this.type;
    }

    public final SnackbarMessage copy(String text, SnackbarType type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SnackbarMessage(text, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnackbarMessage)) {
            return false;
        }
        SnackbarMessage snackbarMessage = (SnackbarMessage) other;
        return Intrinsics.areEqual(this.text, snackbarMessage.text) && this.type == snackbarMessage.type;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.type.hashCode();
    }

    public String toString() {
        return "SnackbarMessage(text=" + this.text + ", type=" + this.type + ")";
    }

    public SnackbarMessage(String text, SnackbarType type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        this.text = text;
        this.type = type;
    }

    public final String getText() {
        return this.text;
    }

    public final SnackbarType getType() {
        return this.type;
    }
}
