package X2;

import V.C0185a;
import V.C0199o;
import android.media.AudioRecord;
import android.util.Range;
import android.util.Rational;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class P3 {
    public static int a(C0185a c0185a) {
        int i5 = c0185a.f3326c;
        if (i5 == -1) {
            B5.a.b("AudioConfigUtil", "Using default AUDIO source: 5");
            return 5;
        }
        B5.a.b("AudioConfigUtil", "Using provided AUDIO source: " + i5);
        return i5;
    }

    public static int b(C0185a c0185a) {
        int i5 = c0185a.f3325b;
        if (i5 == -1) {
            B5.a.b("AudioConfigUtil", "Using default AUDIO source format: 2");
            return 2;
        }
        B5.a.b("AudioConfigUtil", "Using provided AUDIO source format: " + i5);
        return i5;
    }

    public static int c(int i5, int i6, int i7, int i8, int i9, Range range) {
        int doubleValue = (int) (new Rational(i8, i9).doubleValue() * new Rational(i6, i7).doubleValue() * i5);
        String format = B5.a.e("AudioConfigUtil") ? String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(doubleValue)) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (!C0185a.f3322f.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(doubleValue));
            doubleValue = num.intValue();
            if (B5.a.e("AudioConfigUtil")) {
                format = format.concat(String.format("\nClamped to range %s -> %dbps", range, num));
            }
        }
        B5.a.b("AudioConfigUtil", format);
        return doubleValue;
    }

    public static int d(Range range, int i5, int i6, int i7) {
        ArrayList arrayList = null;
        int i8 = 0;
        int i9 = i7;
        while (true) {
            if (range.contains((Range) Integer.valueOf(i9))) {
                int i10 = Y.h.f4078n;
                if (i9 > 0 && i5 > 0) {
                    if (AudioRecord.getMinBufferSize(i9, i5 == 1 ? 16 : 12, i6) > 0) {
                        return i9;
                    }
                }
                B5.a.b("AudioConfigUtil", "Sample rate " + i9 + "Hz is not supported by audio source with channel count " + i5 + " and source format " + i6);
            } else {
                B5.a.b("AudioConfigUtil", "Sample rate " + i9 + "Hz is not in target range " + range);
            }
            if (arrayList == null) {
                B5.a.b("AudioConfigUtil", "Trying common sample rates in proximity order to target " + i7 + "Hz");
                arrayList = new ArrayList(Y.i.f4090e);
                Collections.sort(arrayList, new C0199o(i7, 1));
            }
            if (i8 >= arrayList.size()) {
                B5.a.b("AudioConfigUtil", "No sample rate found in target range or supported by audio source. Falling back to default sample rate of 44100Hz");
                return 44100;
            }
            i9 = ((Integer) arrayList.get(i8)).intValue();
            i8++;
        }
    }
}
