package com.usdk.android;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import org.emvco.threeds.core.Warning;

/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26122a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f26123b = new HashMap();

    public X(Context context, List<Attribute> list) {
        for (Attribute attribute : list) {
            boolean zStartsWith = attribute.f26017a.startsWith("SW");
            String str = attribute.f26017a;
            if (zStartsWith) {
                Attribute.Value value = attribute.f26020d;
                String str2 = value.f26021a;
                if (str2 != null || value.f26022b != null) {
                    if (str2.equals("true")) {
                        HashMap map = this.f26123b;
                        Warnings warningsValueOf = Warnings.valueOf(str);
                        String id2 = warningsValueOf.getId();
                        int messageId = warningsValueOf.getMessageId();
                        map.put(str, new Warning(id2, context.getString(messageId), warningsValueOf.getSeverity()));
                    }
                }
            } else {
                this.f26122a.put(str, attribute);
            }
        }
    }
}
