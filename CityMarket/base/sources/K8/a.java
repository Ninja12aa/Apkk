package K8;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* JADX INFO: compiled from: BaseException.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorEnum f4229a;

    public a(int i10) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(i10);
        this.f4229a = errorEnumFromCode;
        errorEnumFromCode.getExternalCode();
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f4229a.getMessage();
    }
}
