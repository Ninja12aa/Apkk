package Ac;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.text.Charsets;
import p174kotlin.text.n;
import p282rc.b;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    @Nullable
    public static final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrEncode = Base64.encode(bytes, 3);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(toByteArray(), Ba…RAP or Base64.NO_PADDING)");
        return new String(bArrEncode, charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(@NotNull Context context, @NotNull String action, @NotNull Pair<String, ? extends Object>... data) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intent = new Intent(action);
        int length = data.length;
        int i10 = 0;
        while (i10 < length) {
            Pair<String, ? extends Object> pair = data[i10];
            i10++;
            String key = pair.f31174a;
            Intrinsics.checkNotNullParameter(intent, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            B value = pair.f31175b;
            Intrinsics.checkNotNullParameter(value, "value");
            if (value instanceof Integer) {
                intent.putExtra(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                intent.putExtra(key, ((Number) value).longValue());
            } else if (value instanceof Float) {
                intent.putExtra(key, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                intent.putExtra(key, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                intent.putExtra(key, (String) value);
            } else if (value instanceof Parcelable) {
                intent.putExtra(key, (Parcelable) value);
            } else if (value instanceof Serializable) {
                intent.putExtra(key, (Serializable) value);
            } else {
                new IllegalArgumentException("Cannot handle type ".concat(value.getClass().getSimpleName()));
            }
        }
        p112h1.a.a(context).c(intent);
    }

    public static final void c(@NotNull b bVar, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.e(J.f31221a.b(bVar.getClass()).p(), msg);
    }

    @NotNull
    public static final String d(@NotNull String str) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strEncode = URLEncoder.encode(str, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(this, \"UTF-8\")");
        return n.o(strEncode, "+", "%20");
    }
}
