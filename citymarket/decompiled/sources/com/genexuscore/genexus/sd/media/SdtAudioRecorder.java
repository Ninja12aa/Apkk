package com.genexuscore.genexus.sd.media;

import a2.a;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtAudioRecorder extends c {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f8299a = new HashMap();

    public SdtAudioRecorder() {
        this(new u0(SdtAudioRecorder.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8299a.get(str);
    }

    public boolean getgxTv_SdtAudioRecorder_Isrecording() {
        return ((Boolean) a.c("GeneXus.SD.Media.AudioRecorder", "com.genexus.android.media.audio.AudioRecorder", "isRecording", null)).booleanValue();
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        return (short) 1;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
    }

    public SdtAudioRecorder(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAudioRecorder");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAudioRecorder(u0 u0Var) {
        super(u0Var, "SdtAudioRecorder");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
    }
}
