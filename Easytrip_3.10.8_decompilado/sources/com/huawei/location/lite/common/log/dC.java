package com.huawei.location.lite.common.log;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes5.dex */
final class dC {
    private int FB;
    private long LW;
    private String Vw;
    private boolean dC;
    private final StringBuilder yn = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public dC(int i, String str, boolean z) {
        this.Vw = "Location";
        this.LW = 0L;
        this.FB = i;
        if (str != null) {
            this.Vw = str;
        }
        this.LW = System.currentTimeMillis();
        this.dC = z;
    }

    public String Vw() {
        StringBuilder sb = new StringBuilder();
        yn(sb);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        yn(sb);
        sb.append(' ');
        sb.append(this.yn.toString());
        return sb.toString();
    }

    public <T> dC yn(T t) {
        this.yn.append(t);
        return this;
    }

    public String yn() {
        return " " + this.yn.toString();
    }

    private StringBuilder yn(StringBuilder sb) {
        String str;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(simpleDateFormat.format(Long.valueOf(this.LW)));
        sb.append(' ');
        int i = this.FB;
        if (i == 3) {
            str = "D";
        } else if (i == 4) {
            str = "I";
        } else if (i != 5) {
            str = i != 6 ? String.valueOf(i) : ExifInterface.LONGITUDE_EAST;
        } else {
            str = ExifInterface.LONGITUDE_WEST;
        }
        sb.append(str);
        sb.append('/');
        sb.append(this.Vw);
        sb.append(AbstractJsonLexerKt.END_LIST);
        if (!this.dC) {
            sb.append("[m]");
        }
        return sb;
    }

    public dC yn(Throwable th) {
        this.yn.append((Object) '\n');
        this.yn.append((Object) Log.getStackTraceString(th));
        return this;
    }
}
