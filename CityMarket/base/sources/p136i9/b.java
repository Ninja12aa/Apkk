package p136i9;

import E9.e;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p104g9.d;
import p136i9.g;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b<TModel extends g> extends d<c<TModel>> {

    /* JADX INFO: compiled from: IModelStore.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static void a(F9.a aVar, e model) {
            Object next;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter("NORMAL", "tag");
            synchronized (aVar.f28823d) {
                try {
                    Iterator it = aVar.f28823d.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.a(((g) next).getId(), model.getId()));
                    g gVar = (g) next;
                    if (gVar != null) {
                        aVar.H(gVar, "NORMAL");
                    }
                    aVar.f(model, "NORMAL", 0);
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void F(@NotNull TModel tmodel, @NotNull String str);

    @Nullable
    TModel s(@Nullable JSONObject jSONObject);

    void x(@NotNull String str, @NotNull String str2);
}
