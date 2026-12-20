package p058da;

import Wb.b;
import X9.d;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p136i9.f;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: InAppHydrator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lda/a;", "", "LN9/a;", "_time", "LWb/b;", "_propertiesModelStore", "<init>", "(LN9/a;LWb/b;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N9.a f26577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f26578b;

    /* JADX INFO: renamed from: da.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppHydrator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lda/a$a;", "", "<init>", "()V", "", "LIQUID_TAG_SCRIPT", "Ljava/lang/String;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0313a {
        private C0313a() {
        }

        public /* synthetic */ C0313a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0313a(null);
    }

    public a(@NotNull N9.a _time, @NotNull b _propertiesModelStore) {
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        this.f26577a = _time;
        this.f26578b = _propertiesModelStore;
    }

    @Nullable
    public final d a(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            d dVar = new d(jsonObject);
            String str = dVar.f9648a;
            if (str == null) {
                S9.a.d("displayMessage:OnSuccess: No HTML retrieved from loadMessageContent", null);
                return null;
            }
            dVar.f9648a = b(str);
            return dVar;
        } catch (JSONException e10) {
            S9.a.c("Error attempting to hydrate InAppMessageContent: " + jsonObject, e10);
            return null;
        }
    }

    public final String b(String str) {
        f<String> tags = this.f26578b.f().getTags();
        Intrinsics.d(tags, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        String string = new JSONObject(tags).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
        String str2 = String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb2.append(str2);
        return sb2.toString();
    }
}
