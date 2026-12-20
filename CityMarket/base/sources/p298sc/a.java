package p298sc;

import com.huawei.hms.framework.common.ContainerUtils;
import com.squareup.moshi.Moshi;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lsc/a;", "", "Lxc/a;", "constructorApi", "Lcom/squareup/moshi/Moshi;", "moshi", "<init>", "(Lxc/a;Lcom/squareup/moshi/Moshi;)V", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p377xc.a f35955a;

    public a(@NotNull p377xc.a constructorApi, @NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(constructorApi, "constructorApi");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        this.f35955a = constructorApi;
    }

    public static String a(Pair[] pairArr) {
        int length = pairArr.length;
        String str = "";
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Pair pair = pairArr[i10];
            i10++;
            int i12 = i11 + 1;
            String str2 = i11 != 0 ? ContainerUtils.FIELD_DELIMITER : "?";
            str = ((Object) str) + str2 + pair.f31174a + ContainerUtils.KEY_VALUE_DELIMITER + pair.f31175b;
            i11 = i12;
        }
        return str;
    }
}
