package S0;

import P0.InterfaceC0987g;
import P0.InterfaceC0992l;
import android.content.Context;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p316te.G;

/* JADX INFO: compiled from: PreferenceDataStoreDelegate.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LS0/c;", "Lpd/c;", "Landroid/content/Context;", "LP0/l;", "LT0/f;", "", Constants.NAME, "LQ0/b;", "corruptionHandler", "Lkotlin/Function1;", "", "LP0/g;", "produceMigrations", "Lte/G;", "scope", "<init>", "(Ljava/lang/String;LQ0/b;Lkotlin/jvm/functions/Function1;Lte/G;)V", "datastore-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements p251pd.c<Context, InterfaceC0992l<T0.f>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Q0.b<T0.f> f6722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<Context, List<InterfaceC0987g<T0.f>>> f6723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final G f6724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f6725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile T0.c f6726f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull String name, @Nullable Q0.b<T0.f> bVar, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC0987g<T0.f>>> produceMigrations, @NotNull G scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f6721a = name;
        this.f6722b = bVar;
        this.f6723c = produceMigrations;
        this.f6724d = scope;
        this.f6725e = new Object();
    }

    @Override // p251pd.c
    public final InterfaceC0992l<T0.f> a(Context context, j property) {
        T0.c cVar;
        Context thisRef = context;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T0.c cVar2 = this.f6726f;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this.f6725e) {
            try {
                if (this.f6726f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    T0.e eVar = T0.e.f7914a;
                    Q0.b<T0.f> bVar = this.f6722b;
                    Function1<Context, List<InterfaceC0987g<T0.f>>> function1 = this.f6723c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    List<InterfaceC0987g<T0.f>> listInvoke = function1.invoke(applicationContext);
                    G g10 = this.f6724d;
                    b bVar2 = new b(applicationContext, this);
                    eVar.getClass();
                    this.f6726f = T0.e.a(bVar, listInvoke, g10, bVar2);
                }
                cVar = this.f6726f;
                Intrinsics.c(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
