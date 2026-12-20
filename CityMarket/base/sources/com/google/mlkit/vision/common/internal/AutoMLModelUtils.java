package com.google.mlkit.vision.common.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.mlkit.common.internal.model.ModelUtils;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class AutoMLModelUtils {
    private AutoMLModelUtils() {
    }

    @NonNull
    public static String[] getModelAndLabelFilePaths(@NonNull Context context, @NonNull LocalModel localModel, boolean z10) throws IOException {
        String absoluteFilePath;
        String string;
        if (z10) {
            absoluteFilePath = localModel.getAssetFilePath();
            C3247p.h(absoluteFilePath);
        } else {
            absoluteFilePath = localModel.getAbsoluteFilePath();
            C3247p.h(absoluteFilePath);
        }
        if (localModel.isManifestFile()) {
            ModelUtils.AutoMLManifest manifestFile = ModelUtils.parseManifestFile(absoluteFilePath, z10, context);
            if (manifestFile == null) {
                throw new IOException("Failed to parse manifest file.");
            }
            if (!Constants.AUTOML_IMAGE_LABELING_MODEL_TYPE.equals(manifestFile.getModelType())) {
                throw new IllegalStateException("Model type should be: IMAGE_LABELING.");
            }
            absoluteFilePath = new File(new File(absoluteFilePath).getParent(), manifestFile.getModelFile()).toString();
            string = new File(new File(absoluteFilePath).getParent(), manifestFile.getLabelsFile()).toString();
        } else {
            string = "";
        }
        return new String[]{absoluteFilePath, string};
    }

    @NonNull
    public static List<String> readLabelsFile(@NonNull Context context, @NonNull String str, boolean z10) throws IOException {
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamOpen = z10 ? context.getAssets().open(str) : new FileInputStream(new File(str));
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                arrayList.add(line);
            }
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
            }
            throw th;
        }
    }
}
