package p136i9;

import J9.a;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Li9/j;", "Li9/g;", "TModel", "Li9/i;", "Lkotlin/Function0;", "_create", "", Constants.NAME, "LJ9/a;", "_prefs", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class j<TModel extends g> extends i<TModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function0<TModel> f28833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(@NotNull Function0<? extends TModel> _create, @Nullable String str, @Nullable a aVar) {
        super(str, aVar);
        Intrinsics.checkNotNullParameter(_create, "_create");
        this.f28833f = _create;
        v();
    }

    public /* synthetic */ j(Function0 function0, String str, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : aVar);
    }

    @Override // p136i9.b
    @NotNull
    public final TModel s(@Nullable JSONObject jSONObject) {
        TModel tmodelInvoke = this.f28833f.invoke();
        if (jSONObject != null) {
            tmodelInvoke.Q(jSONObject);
        }
        return tmodelInvoke;
    }
}
