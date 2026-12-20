package p174kotlin.reflect.jvm.internal.impl.descriptors;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.Nullable;
import p092fd.a;
import p092fd.b;

/* JADX INFO: compiled from: ClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum ClassKind {
    CLASS(Constants.CLASS),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @Nullable
    private final String codeRepresentation;

    ClassKind(String str) {
        this.codeRepresentation = str;
    }

    public final boolean isSingleton() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
