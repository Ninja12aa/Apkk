package p174kotlin.reflect.jvm.internal.impl.types.error;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;

/* JADX INFO: compiled from: ErrorEntity.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum ErrorEntity {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String debugText;

    ErrorEntity(String str) {
        this.debugText = str;
    }

    @NotNull
    public final String getDebugText() {
        return this.debugText;
    }
}
