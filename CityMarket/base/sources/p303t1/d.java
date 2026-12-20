package p303t1;

import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.h;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelperFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lt1/d;", "Ls1/h$c;", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d implements h.c {
    @Override // s1.h.c
    @NotNull
    public final h a(@NotNull h.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new FrameworkSQLiteOpenHelper(configuration.f35743a, configuration.f35744b, configuration.f35745c, configuration.f35746d, configuration.f35747e);
    }
}
