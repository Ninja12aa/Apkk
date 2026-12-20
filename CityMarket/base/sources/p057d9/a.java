package p057d9;

import com.onesignal.common.consistency.enums.IamFetchRywTokenKey;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IamFetchReadyCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ld9/a;", "Lf9/a;", "", Constants.KEY, "<init>", "(Ljava/lang/String;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p088f9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f26574a;

    /* JADX INFO: renamed from: d9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IamFetchReadyCondition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ld9/a$a;", "", "<init>", "()V", "", "ID", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0312a {
        private C0312a() {
        }

        public /* synthetic */ C0312a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0312a(null);
    }

    public a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f26574a = key;
    }

    @Override // p088f9.a
    public final boolean a(@NotNull LinkedHashMap indexedTokens) {
        Intrinsics.checkNotNullParameter(indexedTokens, "indexedTokens");
        Map map = (Map) indexedTokens.get(this.f26574a);
        return (map == null || map.get(IamFetchRywTokenKey.USER) == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p088f9.a
    @Nullable
    public final b b(@NotNull LinkedHashMap indexedTokens) {
        Intrinsics.checkNotNullParameter(indexedTokens, "indexedTokens");
        Map map = (Map) indexedTokens.get(this.f26574a);
        Object next = null;
        if (map == null) {
            return null;
        }
        b[] elements = {map.get(IamFetchRywTokenKey.USER), map.get(IamFetchRywTokenKey.SUBSCRIPTION)};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = C2978n.t(elements).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String str = ((b) next).f26575a;
                if (str == null) {
                    str = "";
                }
                do {
                    Object next2 = it.next();
                    String str2 = ((b) next2).f26575a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (str.compareTo(str2) < 0) {
                        next = next2;
                        str = str2;
                    }
                } while (it.hasNext());
            }
        }
        return (b) next;
    }
}
