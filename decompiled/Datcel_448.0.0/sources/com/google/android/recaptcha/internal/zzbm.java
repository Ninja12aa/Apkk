package com.google.android.recaptcha.internal;

import M7.b;
import M7.c;
import P7.p;
import android.content.Context;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import y7.g;
import y7.i;

/* loaded from: classes.dex */
public final class zzbm implements zzaq {
    private final Context zza;
    private final String zzb = "rce_";

    public zzbm(Context context) {
        this.zza = context;
        new zzcd(context);
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final String zza(String str) {
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str)));
        if (file.exists()) {
            return new String(zzcd.zza(file), StandardCharsets.UTF_8);
        }
        return null;
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzb() {
        try {
            File[] listFiles = this.zza.getCacheDir().listFiles();
            if (listFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    if (p.D(file.getName(), this.zzb)) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzc(String str, String str2) {
        c cVar = new c('A', 'z');
        ArrayList arrayList = new ArrayList(i.L(cVar));
        Iterator it = cVar.iterator();
        while (((b) it).f4409c) {
            b bVar = (b) it;
            int i9 = bVar.f4410d;
            if (i9 != bVar.f4408b) {
                bVar.f4410d = bVar.f4407a + i9;
            } else {
                if (!bVar.f4409c) {
                    throw new NoSuchElementException();
                }
                bVar.f4409c = false;
            }
            arrayList.add(Character.valueOf((char) i9));
        }
        List f02 = g.f0(arrayList);
        Collections.shuffle(f02);
        String T2 = g.T(((ArrayList) f02).subList(0, 8), StringUtils.EMPTY, null, null, null, 62);
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(T2)));
        zzcd.zzb(file, String.valueOf(str2).getBytes(StandardCharsets.UTF_8));
        file.renameTo(new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str))));
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final boolean zzd(String str) {
        File file;
        try {
            File[] listFiles = this.zza.getCacheDir().listFiles();
            file = null;
            if (listFiles != null) {
                int length = listFiles.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    File file2 = listFiles[i9];
                    if (k.a(file2.getName(), this.zzb + str)) {
                        file = file2;
                        break;
                    }
                    i9++;
                }
            }
        } catch (Exception unused) {
        }
        return file != null;
    }
}
