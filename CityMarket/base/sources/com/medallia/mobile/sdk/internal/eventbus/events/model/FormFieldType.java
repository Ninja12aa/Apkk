package com.medallia.mobile.sdk.internal.eventbus.events.model;

import com.medallia.digital.mobilesdk.FormCommunicator;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FormFieldType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "", "serverName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getServerName", "()Ljava/lang/String;", "TEXT", "IMAGE", "TEXT_AREA", "TEXT_INPUT", "EMAIL", "RADIO_BUTTONS", "CHECKBOXES", "RATING_1_TO_7", "RATING_1_TO_10", "RATING_0_TO_10", "RATING", "NPS", "DROPDOWN", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FormFieldType {
    TEXT("label"),
    IMAGE("image"),
    TEXT_AREA("textArea"),
    TEXT_INPUT("textInput"),
    EMAIL("emailInput"),
    RADIO_BUTTONS("radio"),
    CHECKBOXES("checkbox"),
    RATING_1_TO_7("grading1to7"),
    RATING_1_TO_10("grading1to10"),
    RATING_0_TO_10("grading0to10"),
    RATING("grading"),
    NPS(FormCommunicator.NPS),
    DROPDOWN("select");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String serverName;

    FormFieldType(String str) {
        this.serverName = str;
    }

    @NotNull
    public static a<FormFieldType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getServerName() {
        return this.serverName;
    }
}
