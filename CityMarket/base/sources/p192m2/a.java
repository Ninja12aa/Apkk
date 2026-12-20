package p192m2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p193m3.j;
import p193m3.m;
import p257q3.b;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u001e\u001a\u00020\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010\"\u001a\u00020\u001f2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000b¨\u0006#"}, d2 = {"Lcom/emarsys/config/Config;", "Lcom/emarsys/config/ConfigApi;", "<init>", "()V", "contactFieldId", "", "getContactFieldId", "()Ljava/lang/Integer;", "applicationCode", "", "getApplicationCode", "()Ljava/lang/String;", "merchantId", "getMerchantId", "hardwareId", "getHardwareId$annotations", "getHardwareId", "clientId", "getClientId", "languageCode", "getLanguageCode", "notificationSettings", "Lcom/emarsys/core/api/notification/NotificationSettings;", "getNotificationSettings", "()Lcom/emarsys/core/api/notification/NotificationSettings;", "isAutomaticPushSendingEnabled", "", "()Z", "sdkVersion", "getSdkVersion", "changeApplicationCode", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "changeMerchantId", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements b {
    @Override // p192m2.b
    public final void a(@Nullable String str, @Nullable b bVar) {
        ((j) m.a()).d().a(str, bVar);
    }

    @Override // p192m2.b
    @Nullable
    public final String b() {
        return ((j) m.a()).d().b();
    }

    @Override // p192m2.b
    @Nullable
    public final Integer c() {
        return ((j) m.a()).d().c();
    }

    @Override // p192m2.b
    @NotNull
    public final String d() {
        return ((j) m.a()).d().d();
    }

    @Override // p192m2.b
    @Nullable
    public final String e() {
        return ((j) m.a()).d().e();
    }

    @Override // p192m2.b
    public final void f(@Nullable String str) {
        ((j) m.a()).d().f(str);
    }

    @Override // p192m2.b
    @NotNull
    public final String g() {
        return ((j) m.a()).d().g();
    }

    @Override // p192m2.b
    @NotNull
    public final p288s2.b h() {
        return ((j) m.a()).d().h();
    }

    @Override // p192m2.b
    @NotNull
    public final String i() {
        return ((j) m.a()).d().getLanguage();
    }
}
