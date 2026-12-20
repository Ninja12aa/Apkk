package com.onesignal;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOT_INITIALIZED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: OneSignalError.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/onesignal/ErrorCode;", "", "source", "Lcom/onesignal/ErrorSource;", "(Ljava/lang/String;ILcom/onesignal/ErrorSource;)V", "getSource", "()Lcom/onesignal/ErrorSource;", "NOT_INITIALIZED", "STORAGE_LOCKED", "INVALID_ARGUMENT", "BACKEND_ERROR", GrsBaseInfo.CountryCodeSource.UNKNOWN, "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorCode {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode BACKEND_ERROR;
    public static final ErrorCode INVALID_ARGUMENT;
    public static final ErrorCode NOT_INITIALIZED;
    public static final ErrorCode STORAGE_LOCKED;
    public static final ErrorCode UNKNOWN;

    @NotNull
    private final ErrorSource source;

    private static final /* synthetic */ ErrorCode[] $values() {
        return new ErrorCode[]{NOT_INITIALIZED, STORAGE_LOCKED, INVALID_ARGUMENT, BACKEND_ERROR, UNKNOWN};
    }

    static {
        ErrorSource errorSource = ErrorSource.CLIENT;
        NOT_INITIALIZED = new ErrorCode("NOT_INITIALIZED", 0, errorSource);
        STORAGE_LOCKED = new ErrorCode("STORAGE_LOCKED", 1, errorSource);
        INVALID_ARGUMENT = new ErrorCode("INVALID_ARGUMENT", 2, errorSource);
        BACKEND_ERROR = new ErrorCode("BACKEND_ERROR", 3, ErrorSource.BACKEND);
        UNKNOWN = new ErrorCode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4, errorSource);
        ErrorCode[] errorCodeArr$values = $values();
        $VALUES = errorCodeArr$values;
        $ENTRIES = b.a(errorCodeArr$values);
    }

    private ErrorCode(String str, int i10, ErrorSource errorSource) {
        super(str, i10);
        this.source = errorSource;
    }

    @NotNull
    public static a<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    @NotNull
    public final ErrorSource getSource() {
        return this.source;
    }
}
