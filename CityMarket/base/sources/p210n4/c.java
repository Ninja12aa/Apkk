package p210n4;

import java.util.Map;
import p051d3.b;

/* JADX INFO: compiled from: CustomEventCommand.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y3.c f33574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f33576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f33577d;

    public c(Y3.c cVar, String str, Map<String, String> map) {
        this(cVar, str, map, null);
    }

    public c(Y3.c cVar, String str, Map<String, String> map, Long l9) {
        b.b(cVar, "EventServiceInternal must not be null!");
        b.b(str, "EventName must not be null!");
        this.f33574a = cVar;
        this.f33575b = str;
        this.f33576c = map;
        this.f33577d = l9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map<String, String> map = this.f33576c;
        String str = this.f33575b;
        Y3.c cVar = this.f33574a;
        Long l9 = this.f33577d;
        if (l9 != null) {
            cVar.d(str, map, l9);
        } else {
            cVar.b(str, map, null);
        }
    }
}
