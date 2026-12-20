package io.constructor.service;

import android.app.IntentService;
import android.content.Intent;
import io.constructor.data.model.common.Result;
import io.constructor.data.model.common.ResultGroup;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.text.StringsKt;
import p282rc.b;

/* JADX INFO: compiled from: OnSelectService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/constructor/service/OnSelectService;", "Landroid/app/IntentService;", "<init>", "()V", "a", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OnSelectService extends IntentService {

    /* JADX INFO: compiled from: OnSelectService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/constructor/service/OnSelectService$a;", "", "<init>", "()V", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public OnSelectService() {
        super("OnSelectService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(@Nullable Intent intent) throws UnsupportedEncodingException {
        Serializable serializableExtra;
        if (intent == null) {
            serializableExtra = null;
        } else {
            p282rc.a.f35674a.getClass();
            serializableExtra = intent.getSerializableExtra(p282rc.a.f35678e);
        }
        if (serializableExtra == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.constructor.data.model.common.Result");
        }
        Result result = (Result) serializableExtra;
        if (StringsKt.G(result.getValue()) || intent == null) {
            return;
        }
        p282rc.a.f35674a.getClass();
        String stringExtra = intent.getStringExtra(p282rc.a.f35676c);
        if (stringExtra == null) {
            return;
        }
        b bVar = b.f35679a;
        String value = result.getValue();
        List<ResultGroup> groups = result.getData().getGroups();
        b.e(bVar, value, stringExtra, "Search Suggestions", groups != null ? groups.get(0) : null);
    }
}
