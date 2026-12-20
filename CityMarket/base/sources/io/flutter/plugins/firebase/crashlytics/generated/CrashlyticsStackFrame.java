package io.flutter.plugins.firebase.crashlytics.generated;

import B.l;
import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAndroidFirebaseCrashlytics.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/generated/CrashlyticsStackFrame;", "", "className", "", Constants.METHOD, Constants.FILE, Constants.LINE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClassName", "()Ljava/lang/String;", "getMethod", "getFile", "getLine", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CrashlyticsStackFrame {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String className;

    @NotNull
    private final String file;

    @NotNull
    private final String line;

    @NotNull
    private final String method;

    /* JADX INFO: compiled from: GeneratedAndroidFirebaseCrashlytics.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/generated/CrashlyticsStackFrame$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/firebase/crashlytics/generated/CrashlyticsStackFrame;", "pigeonVar_list", "", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CrashlyticsStackFrame fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            String str = (String) pigeonVar_list.get(0);
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            return new CrashlyticsStackFrame(str, (String) obj, (String) obj2, (String) obj3);
        }
    }

    public CrashlyticsStackFrame(@Nullable String str, @NotNull String method, @NotNull String file, @NotNull String line) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(line, "line");
        this.className = str;
        this.method = method;
        this.file = file;
        this.line = line;
    }

    public /* synthetic */ CrashlyticsStackFrame(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, str2, str3, str4);
    }

    public static /* synthetic */ CrashlyticsStackFrame copy$default(CrashlyticsStackFrame crashlyticsStackFrame, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = crashlyticsStackFrame.className;
        }
        if ((i10 & 2) != 0) {
            str2 = crashlyticsStackFrame.method;
        }
        if ((i10 & 4) != 0) {
            str3 = crashlyticsStackFrame.file;
        }
        if ((i10 & 8) != 0) {
            str4 = crashlyticsStackFrame.line;
        }
        return crashlyticsStackFrame.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLine() {
        return this.line;
    }

    @NotNull
    public final CrashlyticsStackFrame copy(@Nullable String className, @NotNull String method, @NotNull String file, @NotNull String line) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(line, "line");
        return new CrashlyticsStackFrame(className, method, file, line);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(CrashlyticsStackFrame.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        CrashlyticsStackFrame crashlyticsStackFrame = (CrashlyticsStackFrame) other;
        GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
        return generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.className, crashlyticsStackFrame.className) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.method, crashlyticsStackFrame.method) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.file, crashlyticsStackFrame.file) && generatedAndroidFirebaseCrashlyticsPigeonUtils.deepEquals(this.line, crashlyticsStackFrame.line);
    }

    @Nullable
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getFile() {
        return this.file;
    }

    @NotNull
    public final String getLine() {
        return this.line;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        int iHashCode = CrashlyticsStackFrame.class.hashCode() * 31;
        GeneratedAndroidFirebaseCrashlyticsPigeonUtils generatedAndroidFirebaseCrashlyticsPigeonUtils = GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.className)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.method)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.file)) * 31) + generatedAndroidFirebaseCrashlyticsPigeonUtils.deepHash(this.line);
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.className, this.method, this.file, this.line);
    }

    @NotNull
    public String toString() {
        String str = this.className;
        String str2 = this.method;
        return C1443e.o(l.m("CrashlyticsStackFrame(className=", str, ", method=", str2, ", file="), this.file, ", line=", this.line, ")");
    }
}
