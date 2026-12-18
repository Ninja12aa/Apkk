package androidx.work.impl.model;

import android.annotation.SuppressLint;
import androidx.room.Dao;
import androidx.work.o;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Dao
@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public interface WorkSpecDao {
    void a(String str);

    int b(o oVar, String... strArr);

    int c(String str, long j6);

    List d(String str);

    List e(long j6);

    List f(int i6);

    void g(k kVar);

    List h();

    void i(String str, androidx.work.d dVar);

    List j();

    boolean k();

    List l(String str);

    o m(String str);

    k n(String str);

    int o(String str);

    List p(String str);

    List q(String str);

    int r(String str);

    void s(String str, long j6);

    List t(int i6);

    int u();
}
