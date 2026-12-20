package Ke;

import kotlin.Result;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: Ke.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0885d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4470a;

    static {
        Object objA;
        try {
            Result.a aVar = Result.f10350b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objA = property != null ? StringsKt.toIntOrNull(property) : null;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = kotlin.q.a(th);
        }
        Integer num = (Integer) (objA instanceof Result.b ? null : objA);
        f4470a = num != null ? num.intValue() : 2097152;
    }
}
