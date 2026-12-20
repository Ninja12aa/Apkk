package D9;

import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguageContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LD9/a;", "LC9/a;", "LWb/b;", "_propertiesModelStore", "<init>", "(LWb/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements C9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Wb.b f1185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f1186b;

    public a(@NotNull Wb.b _propertiesModelStore) {
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        this.f1185a = _propertiesModelStore;
        this.f1186b = new b(null, 1, null);
    }

    @Override // C9.a
    public final void c(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Wb.a aVarF = this.f1185a.f();
        if (value.length() == 0) {
            value = this.f1186b.a();
        }
        g.e0(aVarF, "language", value, null, 12);
    }

    @Override // C9.a
    @NotNull
    public final String getLanguage() {
        String language = this.f1185a.f().getLanguage();
        return language == null ? this.f1186b.a() : language;
    }
}
