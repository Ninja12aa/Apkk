package zc;

import com.squareup.moshi.Moshi;
import io.constructor.data.model.dataadapter.ResultDataAdapter;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkModule_ProvideMoshi$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements dagger.internal.d {

    /* JADX INFO: compiled from: NetworkModule_ProvideMoshi$library_releaseFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f38341a = new j();

        private a() {
        }
    }

    @Override // Yc.a
    public final Object get() {
        h.f38339a.getClass();
        Moshi moshiBuild = new Moshi.Builder().add(new ResultDataAdapter()).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "Builder()\n        .add(R…apter())\n        .build()");
        dagger.internal.c.b(moshiBuild);
        return moshiBuild;
    }
}
